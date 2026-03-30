package com.service.impl;

import com.entity.Cart;
import com.entity.Class;
import com.entity.Course;
import com.entity.Order;
import com.entity.OrderItem;
import com.entity.Product;
import com.entity.StudentClass;
import com.entity.StudentCourse;
import com.mapper.CartMapper;
import com.mapper.ClassMapper;
import com.mapper.CourseMapper;
import com.mapper.OrderMapper;
import com.mapper.ProductMapper;
import com.mapper.StudentCourseMapper;
import com.service.OrderService;
import com.util.RedisUtils;
import com.util.Result;
import com.vo.CourseVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private CartMapper cartMapper;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private StudentCourseMapper studentCourseMapper;

    @Autowired
    private ClassMapper classMapper;

    @Autowired
    private RedisUtils redisUtils;

    @Override
    @Transactional
    public Result<?> submitOrder(Map<String, Object> params) {
        Integer studentId = (Integer) params.get("studentId");
        Integer addressId = (Integer) params.get("addressId");
        String paymentMethod = (String) params.get("paymentMethod");
        String remark = (String) params.get("remark");
        List<Map<String, Object>> orderItems = (List<Map<String, Object>>) params.get("orderItems");

        if (orderItems == null || orderItems.isEmpty()) {
            return Result.error("订单商品不能为空");
        }

        double totalAmount = 0;
        for (Map<String, Object> item : orderItems) {
            Integer itemId = (Integer) item.get("itemId");
            Integer quantity = (Integer) item.get("quantity");
            String itemType = (String) item.get("itemType");
            
            if ("product".equals(itemType)) {
                Product product = productMapper.selectProductById(itemId);
                if (product != null) {
                    if (product.getStock() < quantity) {
                        return Result.error("商品库存不足");
                    }
                    totalAmount += product.getPrice() * quantity;
                } else {
                    return Result.error("商品不存在");
                }
            } else if ("course".equals(itemType)) {
                List<CourseVO> courses = courseMapper.selectCourseDetail(itemId);
                if (courses != null && !courses.isEmpty()) {
                    Course course = courses.get(0).getCourse();
                    totalAmount += course.getPrice() * quantity;
                } else {
                    return Result.error("课程不存在");
                }
            } else {
                return Result.error("未知的订单项类型");
            }
        }

        String orderNo = "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + 
                        UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setStudentId(studentId);
        order.setTotalAmount(totalAmount);
        order.setPayStatus(0);
        order.setPayMethod(paymentMethod);
        order.setReceiverName("收货人");
        order.setReceiverPhone("13800138000");
        order.setReceiverAddress("收货地址");

        orderMapper.insertOrder(order);
        if (order.getId() == null || order.getId() <= 0) {
            return Result.error("订单创建失败");
        }

        for (Map<String, Object> item : orderItems) {
            Integer itemId = (Integer) item.get("itemId");
            Integer quantity = (Integer) item.get("quantity");
            String itemType = (String) item.get("itemType");
            
            if ("product".equals(itemType)) {
                Product product = productMapper.selectProductById(itemId);
                if (product != null) {
                    if (product.getStock() < quantity) {
                        return Result.error("商品库存不足");
                    }
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrderId(order.getId());
                    orderItem.setItemType("product");
                    orderItem.setItemId(itemId);
                    orderItem.setPrice(product.getPrice());
                    orderItem.setQuantity(quantity);
                    orderItem.setCreatedAt(LocalDateTime.now());

                    orderMapper.insertOrderItem(orderItem);

                    product.setStock(product.getStock() - quantity);
                    productMapper.updateProduct(product);
                } else {
                    return Result.error("商品不存在");
                }
            } else if ("course".equals(itemType)) {
                List<CourseVO> courses = courseMapper.selectCourseDetail(itemId);
                if (courses != null && !courses.isEmpty()) {
                    Course course = courses.get(0).getCourse();
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrderId(order.getId());
                    orderItem.setItemType("course");
                    orderItem.setItemId(itemId);
                    orderItem.setPrice(course.getPrice());
                    orderItem.setQuantity(quantity);
                    orderItem.setCreatedAt(LocalDateTime.now());

                    orderMapper.insertOrderItem(orderItem);

                    StudentCourse studentCourse = new StudentCourse();
                    studentCourse.setStudentId(studentId);
                    studentCourse.setCourseId(itemId);
                    studentCourseMapper.insert(studentCourse);
                    
                    // 立即增加课程销量，确保课程销量能够被正确记录到Redis中
                    log.info("立即增加课程销量：courseId={}, quantity={}", itemId, quantity);
                    redisUtils.incrementCourseSales(itemId, quantity);
                } else {
                    return Result.error("课程不存在");
                }
            } else {
                return Result.error("未知的订单项类型");
            }
        }

        cartMapper.clearCart(studentId);

        return Result.success(Map.of("orderId", order.getId(), "orderNo", orderNo));
    }

    @Override
    public Result<?> getOrdersByStudentId(Integer studentId) {
        List<Order> orders = orderMapper.getOrdersByStudentId(studentId);
        List<Map<String, Object>> orderInfos = new ArrayList<>();
        
        for (Order order : orders) {
            Map<String, Object> orderInfo = new HashMap<>();
            orderInfo.put("id", order.getId());
            orderInfo.put("orderNo", order.getOrderNo());
            orderInfo.put("totalAmount", order.getTotalAmount());
            orderInfo.put("status", order.getPayStatus());
            orderInfo.put("createTime", order.getCreateAt());
            
            List<OrderItem> orderItems = orderMapper.getOrderItemsByOrderId(order.getId());
            List<Map<String, Object>> items = new ArrayList<>();
            
            for (OrderItem item : orderItems) {
                Map<String, Object> itemDetail = new HashMap<>();
                itemDetail.put("id", item.getId());
                itemDetail.put("name", "");
                itemDetail.put("imageUrl", "");
                itemDetail.put("price", item.getPrice());
                itemDetail.put("quantity", item.getQuantity());
                itemDetail.put("itemType", item.getItemType());
                
                if ("product".equals(item.getItemType())) {
                    Product product = productMapper.selectProductById(item.getItemId());
                    if (product != null) {
                        itemDetail.put("name", product.getName());
                        itemDetail.put("imageUrl", product.getImageUrl());
                    }
                } else if ("course".equals(item.getItemType())) {
                    List<CourseVO> courses = courseMapper.selectCourseDetail(item.getItemId());
                    if (courses != null && !courses.isEmpty()) {
                        Course course = courses.get(0).getCourse();
                        itemDetail.put("name", course.getTitle());
                        itemDetail.put("imageUrl", course.getCoverUrl());
                    }
                }
                
                items.add(itemDetail);
            }
            
            orderInfo.put("items", items);
            orderInfo.put("type", items.size() > 0 && "course".equals(items.get(0).get("itemType")) ? "course" : "product");
            orderInfos.add(orderInfo);
        }
        
        return Result.success(orderInfos);
    }

    @Override
    public Result<?> getOrderDetail(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        List<OrderItem> orderItems = orderMapper.getOrderItemsByOrderId(orderId);
        
        List<Map<String, Object>> orderItemDetails = new ArrayList<>();
        for (OrderItem item : orderItems) {
            Map<String, Object> itemDetail = new HashMap<>();
            itemDetail.put("id", item.getId());
            itemDetail.put("orderId", item.getOrderId());
            itemDetail.put("itemType", item.getItemType());
            itemDetail.put("itemId", item.getItemId());
            itemDetail.put("price", item.getPrice());
            itemDetail.put("quantity", item.getQuantity());
            itemDetail.put("createdAt", item.getCreatedAt());
            
            if ("product".equals(item.getItemType())) {
                Product product = productMapper.selectProductById(item.getItemId());
                if (product != null) {
                    itemDetail.put("name", product.getName());
                    itemDetail.put("imageUrl", product.getImageUrl());
                }
            } else if ("course".equals(item.getItemType())) {
                List<CourseVO> courses = courseMapper.selectCourseDetail(item.getItemId());
                if (courses != null && !courses.isEmpty()) {
                    Course course = courses.get(0).getCourse();
                    itemDetail.put("name", course.getTitle());
                    itemDetail.put("imageUrl", course.getCoverUrl());
                }
            }
            
            orderItemDetails.add(itemDetail);
        }
        
        return Result.success(Map.of("order", order, "orderItems", orderItemDetails));
    }

    @Override
    @Transactional
    public Result<?> payOrder(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        
        // 只有订单状态为待支付时才更新状态
        if (order.getPayStatus() == 0) {
            order.setPayStatus(1); // 支付成功后状态变为待发货
            order.setPayTime(LocalDateTime.now());
            orderMapper.updateOrderStatus(order);
        }
        
        log.info("支付成功，开始处理订单项目：orderId={}", orderId);
        List<OrderItem> orderItems = orderMapper.getOrderItemsByOrderId(orderId);
        log.info("获取到订单项目数量：{}", orderItems.size());
        
        for (OrderItem item : orderItems) {
            log.info("处理订单项目：itemType={}, itemId={}, quantity={}", item.getItemType(), item.getItemId(), item.getQuantity());
            if ("product".equals(item.getItemType())) {
                log.info("增加商品销量：productId={}, quantity={}", item.getItemId(), item.getQuantity());
                redisUtils.incrementProductSales(item.getItemId(), item.getQuantity());
            } else if ("course".equals(item.getItemType())) {
                // 增加课程销量
                log.info("增加课程销量：courseId={}, quantity={}", item.getItemId(), item.getQuantity());
                redisUtils.incrementCourseSales(item.getItemId(), item.getQuantity());
                // 课程支付成功后自动加入班级
                log.info("课程支付成功后自动加入班级：studentId={}, courseId={}", order.getStudentId(), item.getItemId());
                this.addStudentToClass(order.getStudentId(), item.getItemId());
            } else {
                log.info("未知的订单项类型：{}", item.getItemType());
            }
        }
        
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> shipOrder(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (order.getPayStatus() != 1) {
            return Result.error("订单不是待发货状态");
        }
        
        order.setPayStatus(2); // 发货后状态变为已发货
        orderMapper.updateOrderStatus(order);
        
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> confirmReceipt(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (order.getPayStatus() != 2) {
            return Result.error("订单不是已发货状态");
        }
        
        order.setPayStatus(3); // 到货后状态变为待收货
        orderMapper.updateOrderStatus(order);
        
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> studentConfirmReceipt(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (order.getPayStatus() != 3) {
            return Result.error("订单不是待收货状态");
        }
        
        order.setPayStatus(4); // 学生确认收货后状态变为已完成
        orderMapper.updateOrderStatus(order);
        
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> cancelOrder(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }
        if (order.getPayStatus() != 0) {
            return Result.error("只有待支付的订单可以取消");
        }

        order.setPayStatus(5); // 取消订单后状态变为已取消
        orderMapper.updateOrderStatus(order);

        // 恢复商品库存
        List<OrderItem> orderItems = orderMapper.getOrderItemsByOrderId(orderId);
        for (OrderItem item : orderItems) {
            if ("product".equals(item.getItemType())) {
                Product product = productMapper.selectProductById(item.getItemId());
                if (product != null) {
                    product.setStock(product.getStock() + item.getQuantity());
                    productMapper.updateProduct(product);
                }
            }
        }

        return Result.success(order);
    }

    @Override
    public Map<String, Object> getOrderByIdForPay(Integer orderId) {
        Order order = orderMapper.getOrderById(orderId);
        if (order == null) {
            return null;
        }
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        return result;
    }

    @Override
    public void updateOrderStatusByOrderNo(String orderNo, Integer status) {
        orderMapper.updateOrderStatusByOrderNo(orderNo, status);
    }

    @Override
    public void updateByOrderNo(Order order) {
        orderMapper.updateByOrderNo(order);
    }

    @Override
    public Order getOrderByOrderNo(String orderNo) {
        return orderMapper.getOrderByOrderNo(orderNo);
    }
    
    @Override
    public Result<?> getProductOrdersByTeacherId(Integer teacherId) {
        List<Order> orders = orderMapper.getProductOrdersByTeacherId(teacherId);
        List<Map<String, Object>> orderInfos = new ArrayList<>();
        
        for (Order order : orders) {
            Map<String, Object> orderInfo = new HashMap<>();
            orderInfo.put("id", order.getId());
            orderInfo.put("orderNo", order.getOrderNo());
            orderInfo.put("totalAmount", order.getTotalAmount());
            orderInfo.put("status", order.getPayStatus());
            orderInfo.put("createTime", order.getCreateAt());
            
            List<OrderItem> orderItems = orderMapper.getOrderItemsByOrderId(order.getId());
            List<Map<String, Object>> items = new ArrayList<>();
            
            for (OrderItem item : orderItems) {
                Map<String, Object> itemDetail = new HashMap<>();
                itemDetail.put("id", item.getId());
                itemDetail.put("name", "");
                itemDetail.put("imageUrl", "");
                itemDetail.put("price", item.getPrice());
                itemDetail.put("quantity", item.getQuantity());
                itemDetail.put("itemType", item.getItemType());
                
                if ("product".equals(item.getItemType())) {
                    Product product = productMapper.selectProductById(item.getItemId());
                    if (product != null) {
                        itemDetail.put("name", product.getName());
                        itemDetail.put("imageUrl", product.getImageUrl());
                    }
                } else if ("course".equals(item.getItemType())) {
                    List<CourseVO> courses = courseMapper.selectCourseDetail(item.getItemId());
                    if (courses != null && !courses.isEmpty()) {
                        Course course = courses.get(0).getCourse();
                        itemDetail.put("name", course.getTitle());
                        itemDetail.put("imageUrl", course.getCoverUrl());
                    }
                }
                
                items.add(itemDetail);
            }
            
            orderInfo.put("items", items);
            orderInfo.put("type", items.size() > 0 && "course".equals(items.get(0).get("itemType")) ? "course" : "product");
            orderInfos.add(orderInfo);
        }
        
        return Result.success(orderInfos);
    }
    
    /**
     * 为学生添加课程到班级
     * @param studentId 学生ID
     * @param courseId 课程ID
     */
    private void addStudentToClass(Integer studentId, Integer courseId) {
        try {
            // 查找该课程的班级
            List<Class> classes = classMapper.getClassesByCourseId(courseId);
            Class targetClass = null;
            
            if (classes != null && !classes.isEmpty()) {
                // 如果有班级，选择第一个
                targetClass = classes.get(0);
            } else {
                // 如果没有班级，创建一个默认班级
                List<CourseVO> courseVOs = courseMapper.selectCourseDetail(courseId);
                if (courseVOs != null && !courseVOs.isEmpty()) {
                    Course course = courseVOs.get(0).getCourse();
                    if (course != null) {
                        Class newClass = new Class();
                        newClass.setName(course.getTitle() + " - 班级");
                        newClass.setCourseId(courseId);
                        newClass.setTeacherId(course.getTeacherId());
                        newClass.setDescription("课程默认班级");
                        classMapper.insert(newClass);
                        targetClass = newClass;
                    }
                }
            }
            
            // 加入班级
            if (targetClass != null) {
                StudentClass studentClass = new StudentClass();
                studentClass.setStudentId(studentId);
                studentClass.setClassId(targetClass.getId());
                classMapper.addStudentToClass(studentClass);
            }
        } catch (Exception e) {
            // 记录错误但不影响订单支付
            e.printStackTrace();
        }
    }
}

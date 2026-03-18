package com.mapper;

import com.entity.Order;
import com.entity.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Insert("INSERT INTO `order` (order_no, student_id, total_amount, pay_status, pay_method, " +
            "receiver_name, receiver_phone, receiver_address) " +
            "VALUES (#{orderNo}, #{studentId}, #{totalAmount}, #{payStatus}, #{payMethod}, " +
            "#{receiverName}, #{receiverPhone}, #{receiverAddress})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertOrder(Order order);

    @Select("SELECT * FROM `order` WHERE student_id = #{studentId} ORDER BY id DESC")
    List<Order> getOrdersByStudentId(Integer studentId);

    @Select("SELECT * FROM `order` WHERE id = #{id}")
    Order getOrderById(Integer id);

    @Update("UPDATE `order` SET pay_status = #{payStatus}, pay_time = NOW() WHERE id = #{id}")
    int updateOrderStatus(Order order);

    @Insert("INSERT INTO order_item (order_id, item_type, item_id, price, quantity, created_at) " +
            "VALUES (#{orderId}, #{itemType}, #{itemId}, #{price}, #{quantity}, NOW())")
    int insertOrderItem(OrderItem orderItem);

    @Select("SELECT * FROM order_item WHERE order_id = #{orderId}")
    List<OrderItem> getOrderItemsByOrderId(Integer orderId);

    @Update("UPDATE `order` SET pay_status = #{status}, pay_time = NOW() WHERE order_no = #{orderNo}")
    int updateOrderStatusByOrderNo(@Param("orderNo") String orderNo, @Param("status") Integer status);

    @Update("UPDATE `order` SET pay_status = CASE WHEN #{status} = '已付款' THEN 1 WHEN #{status} = '已退款' THEN 6 ELSE pay_status END WHERE order_no = #{orderNo}")
    int updateByOrderNo(Order order);

    @Select("SELECT * FROM `order` WHERE order_no = #{orderNo}")
    Order getOrderByOrderNo(String orderNo);
    
    @Select("SELECT o.* FROM `order` o " +
            "INNER JOIN order_item oi ON o.id = oi.order_id " +
            "INNER JOIN product p ON oi.item_id = p.id " +
            "WHERE p.teacher_id = #{teacherId} AND oi.item_type = 'product' " +
            "GROUP BY o.id ORDER BY o.id DESC")
    List<Order> getProductOrdersByTeacherId(Integer teacherId);
}

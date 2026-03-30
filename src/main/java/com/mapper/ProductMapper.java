package com.mapper;

import com.entity.Product;
import com.vo.ProductVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {
    /**
     * 按分类查询商品列表（上架状态），聚合商品图片列表
     * @param categoryId 分类ID（null则查询全部上架商品）
     * @return 聚合后的商品列表
     */
    List<ProductVO> selectProductList(Integer categoryId);
    /**
     * 查询商品详情（上架状态），聚合所有图片
     */
    ProductVO selectProductDetail(Integer productId);
    
    /**
     * 根据教师ID查询商品列表
     * @param teacherId 教师ID
     * @return 商品列表
     */
    List<Product> selectProductsByTeacherId(Integer teacherId);
    
    /**
     * 根据课程ID查询商品
     * @param courseId 课程ID
     * @return 商品列表
     */
    List<Product> selectProductsByCourseId(Integer courseId);
    
    /**
     * 根据ID查询商品
     * @param id 商品ID
     * @return 商品
     */
    Product selectProductById(Integer id);
    
    /**
     * 添加商品
     * @param product 商品信息
     * @return 影响行数
     */
    int insertProduct(Product product);
    
    /**
     * 更新商品
     * @param product 商品信息
     * @return 影响行数
     */
    int updateProduct(Product product);
    
    /**
     * 删除商品
     * @param id 商品ID
     * @return 影响行数
     */
    int deleteProduct(Integer id);
    
    /**
     * 更新商品状态
     * @param id 商品ID
     * @param status 状态
     * @return 影响行数
     */
    int updateProductStatus(Integer id, Integer status);
    
    /**
     * 搜索商品
     * @param keyword 搜索关键词
     * @return 商品列表
     */
    List<Product> searchProducts(String keyword);

    /**
     * 获取所有商品列表（支持搜索和筛选）
     */
    @Select("<script>" +
            "SELECT * FROM product " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR description LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='status != null'>" +
            "AND status = #{status} " +
            "</if>" +
            "</where>" +
            "ORDER BY created_at DESC " +
            "LIMIT #{offset}, #{pageSize}" +
            "</script>")
    List<Product> getAllProducts(@Param("keyword") String keyword, @Param("status") Integer status,
                              @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    /**
     * 统计商品数量（支持搜索和筛选）
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM product " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR description LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='status != null'>" +
            "AND status = #{status} " +
            "</if>" +
            "</where>" +
            "</script>")
    Integer countAllProducts(@Param("keyword") String keyword, @Param("status") Integer status);
}

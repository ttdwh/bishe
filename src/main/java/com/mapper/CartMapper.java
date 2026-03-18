package com.mapper;

import com.entity.Cart;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CartMapper {

    @Select("SELECT * FROM cart WHERE student_id = #{studentId}")
    List<Cart> getCartByStudentId(Integer studentId);

    @Select("SELECT * FROM cart WHERE student_id = #{studentId} AND product_id = #{productId}")
    Cart getCartItem(Integer studentId, Integer productId);

    @Insert("INSERT INTO cart (student_id, product_id, quantity, created_at) VALUES (#{studentId}, #{productId}, #{quantity}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int addToCart(Cart cart);

    @Update("UPDATE cart SET quantity = #{quantity} WHERE id = #{id}")
    int updateQuantity(Cart cart);

    @Delete("DELETE FROM cart WHERE id = #{id}")
    int deleteCartItem(Integer id);

    @Delete("DELETE FROM cart WHERE student_id = #{studentId}")
    int clearCart(Integer studentId);
}

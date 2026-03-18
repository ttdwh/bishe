package com.mapper;

import com.entity.address;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AddressMapper {

    @Select("SELECT * FROM address WHERE student_id = #{studentId} AND is_default = 1")
    address getDefaultAddress(Integer studentId);

    @Select("SELECT * FROM address WHERE student_id = #{studentId}")
    List<address> getAddressList(Integer studentId);

    @Insert("INSERT INTO address (student_id, receiver_name, receiver_phone, receiver_address, is_default) VALUES (#{studentId}, #{receiverName}, #{receiverPhone}, #{receiverAddress}, #{isDefault})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void addAddress(address address);

    @Update("UPDATE address SET receiver_name = #{receiverName}, receiver_phone = #{receiverPhone}, receiver_address = #{receiverAddress}, is_default = #{isDefault} WHERE id = #{id}")
    void updateAddress(address address);

    @Delete("DELETE FROM address WHERE id = #{id}")
    void deleteAddress(Integer id);

    @Update("UPDATE address SET is_default = 0 WHERE student_id = #{studentId}")
    void setDefaultAddress(Integer studentId);

    @Update("UPDATE address SET is_default = #{isDefault} WHERE id = #{id}")
    void updateAddressDefault(Integer id, Integer isDefault);
}
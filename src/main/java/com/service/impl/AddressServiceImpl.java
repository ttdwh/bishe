package com.service.impl;

import com.entity.address;
import com.mapper.AddressMapper;
import com.service.AddressService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressMapper addressMapper;

    @Override
    public Result<?> getDefaultAddress() {
        // 这里应该从会话中获取学生ID，暂时使用硬编码
        Integer studentId = 1;
        address address = addressMapper.getDefaultAddress(studentId);
        if (address != null) {
            Map<String, ? extends Serializable> addressMap = Map.of(
                "id", address.getId(),
                "receiverName", address.getReceiverName(),
                "receiverPhone", address.getReceiverPhone(),
                "receiverAddress", address.getReceiverAddress(),
                "isDefault", address.getIsDefault() == 1
            );
            return Result.success(addressMap);
        } else {
            return Result.success(null);
        }
    }

    @Override
    public Result<?> getAddressList() {
        // 这里应该从会话中获取学生ID，暂时使用硬编码
        Integer studentId = 1;
        List<address> addressList = addressMapper.getAddressList(studentId);
        List<Map<String, ? extends Serializable>> addressMapList = addressList.stream().map(address -> Map.of(
            "id", address.getId(),
            "receiverName", address.getReceiverName(),
            "receiverPhone", address.getReceiverPhone(),
            "receiverAddress", address.getReceiverAddress(),
            "isDefault", address.getIsDefault() == 1
        )).collect(Collectors.toList());
        return Result.success(addressMapList);
    }

    @Override
    public Result<?> addAddress(Map<String, Object> params) {
        // 这里应该从会话中获取学生ID，暂时使用硬编码
        Integer studentId = 1;
        address address = new address();
        address.setStudentId(studentId);
        address.setReceiverName((String) params.get("receiverName"));
        address.setReceiverPhone((String) params.get("receiverPhone"));
        address.setReceiverAddress((String) params.get("receiverAddress"));
        address.setIsDefault(((Boolean) params.get("isDefault")) ? 1 : 0);

        // 如果设置为默认地址，先将其他地址设为非默认
        if (address.getIsDefault() == 1) {
            addressMapper.setDefaultAddress(studentId);
        }

        addressMapper.addAddress(address);
        return Result.success(address);
    }

    @Override
    public Result<?> updateAddress(Map<String, Object> params) {
        // 这里应该从会话中获取学生ID，暂时使用硬编码
        Integer studentId = 1;
        address address = new address();
        address.setId((Integer) params.get("id"));
        address.setReceiverName((String) params.get("receiverName"));
        address.setReceiverPhone((String) params.get("receiverPhone"));
        address.setReceiverAddress((String) params.get("receiverAddress"));
        address.setIsDefault(((Boolean) params.get("isDefault")) ? 1 : 0);

        // 如果设置为默认地址，先将其他地址设为非默认
        if (address.getIsDefault() == 1) {
            addressMapper.setDefaultAddress(studentId);
        }

        addressMapper.updateAddress(address);
        return Result.success(address);
    }

    @Override
    public Result<?> deleteAddress(Map<String, Object> params) {
        Integer id = (Integer) params.get("id");
        addressMapper.deleteAddress(id);
        return Result.success();
    }

    @Override
    public Result<?> setDefaultAddress(Map<String, Object> params) {
        // 这里应该从会话中获取学生ID，暂时使用硬编码
        Integer studentId = 1;
        Integer id = (Integer) params.get("id");

        // 先将所有地址设为非默认
        addressMapper.setDefaultAddress(studentId);
        // 再将指定地址设为默认
        addressMapper.updateAddressDefault(id, 1);

        return Result.success();
    }
}
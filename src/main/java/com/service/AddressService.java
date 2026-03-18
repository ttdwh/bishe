package com.service;

import com.util.Result;

import java.util.Map;

public interface AddressService {

    Result<?> getDefaultAddress();

    Result<?> getAddressList();

    Result<?> addAddress(Map<String, Object> params);

    Result<?> updateAddress(Map<String, Object> params);

    Result<?> deleteAddress(Map<String, Object> params);

    Result<?> setDefaultAddress(Map<String, Object> params);
}
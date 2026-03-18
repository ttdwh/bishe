package com.controller;

import com.service.AddressService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("getDefaultAddress")
    public Result<?> getDefaultAddress() {
        return addressService.getDefaultAddress();
    }

    @GetMapping("getAddressList")
    public Result<?> getAddressList() {
        return addressService.getAddressList();
    }

    @PostMapping("addAddress")
    public Result<?> addAddress(@RequestBody Map<String, Object> params) {
        return addressService.addAddress(params);
    }

    @PostMapping("updateAddress")
    public Result<?> updateAddress(@RequestBody Map<String, Object> params) {
        return addressService.updateAddress(params);
    }

    @PostMapping("deleteAddress")
    public Result<?> deleteAddress(@RequestBody Map<String, Object> params) {
        return addressService.deleteAddress(params);
    }

    @PostMapping("setDefaultAddress")
    public Result<?> setDefaultAddress(@RequestBody Map<String, Object> params) {
        return addressService.setDefaultAddress(params);
    }
}
package com.example.b1ss8.controller;

import com.example.b1ss8.model.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/address")
public class UserController
{
    @GetMapping("/form")
    public String showForm()
    {
        return "index";
    }

    @PostMapping("/update")
    @ResponseBody
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto)
    {
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}
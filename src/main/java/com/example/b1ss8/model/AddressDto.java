package com.example.b1ss8.model;

import jakarta.validation.constraints.NotBlank;

public class AddressDto
{
    @NotBlank(message = "Tên người nhận không được để trống")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống")
    private String detailedAddress;

    public AddressDto()
    {
    }

    public String getReceiverName()
    {
        return receiverName;
    }

    public void setReceiverName(String receiverName)
    {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress()
    {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress)
    {
        this.detailedAddress = detailedAddress;
    }
}
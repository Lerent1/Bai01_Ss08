package org.example.bai01_ss08.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddressDto {

    @NotBlank(message = "Ten nguoi nhan khong duoc de trong")
    @Size(max = 100, message = "Ten nguoi nhan toi da 100 ky tu")
    private String receiverName;

    @NotBlank(message = "Dia chi khong duoc de trong")
    @Size(max = 255, message = "Dia chi toi da 255 ky tu")
    private String detailedAddress;

    public AddressDto() {}

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }
}
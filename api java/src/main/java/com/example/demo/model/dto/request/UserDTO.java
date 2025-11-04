package com.example.demo.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
    @NotBlank(message = "Tên xe không được để trống")
    @Size(max = 100, message = "Tên xe không được vượt quá 100 ký tự")
    private String busName;
    @NotBlank(message = "Số đăng ký không được để trống")
    @Size(max = 30, message = "Số đăng ký không được vượt quá 30 ký tự")
    private String registrationNumber;
    @NotNull(message = "Số ghế không được để trống")
    @Min(value = 1, message = "Số ghế phải lớn hơn 0")
    private int totalSeats;
    private String imageBus;
}
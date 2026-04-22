package com.re.ss13btth.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, message = "Tên phải >= 5 ký tự")
    private String patientName;

    @NotBlank(message = "SĐT không được để trống")
    @Pattern(regexp = "^(0)[0-9]{9}$", message = "SĐT không hợp lệ")
    private String phoneNumber;

    @NotNull(message = "Chọn giờ khám")
    private LocalTime appointmentTime;

    @NotBlank(message = "Nhập lý do khám")
    private String reason;

    private int status = 0;
}

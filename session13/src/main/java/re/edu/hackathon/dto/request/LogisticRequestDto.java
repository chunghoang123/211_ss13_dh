package re.edu.hackathon.dto.request;

import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import re.edu.hackathon.entity.LogisticStatus;


@Getter
@Setter
@Builder

public class LogisticRequestDto {
    private Long ma;
    @NotBlank(message = "Tên không được để trống")
    private String ten;
    @NotBlank(message = "SKU không được để trống")
    private String sku;
    @NotBlank(message = "Nhà cung cấp không được để trống")
    private String nhaCungCap;
    @NotBlank(message = "Loại không được để trống")
    private String loai;
    @NotBlank(message = "Chi tiết không được để trống")
    private String chiTiet;
    @Min(value = 0, message = "Số lượng không được âm")
    private int soLuong;
    @NotNull(message = "Giá không được để trống")
    @Min(value = 0, message = "Giá không được âm")
    private double gia;
    @NotNull(message = "Trạng thái không được để trống")
    private LogisticStatus trangThai;

    private boolean isDeleted;
}

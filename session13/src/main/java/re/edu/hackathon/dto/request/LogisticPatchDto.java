package re.edu.hackathon.dto.request;

import lombok.Getter;
import lombok.Setter;
import re.edu.hackathon.entity.LogisticStatus;

@Getter
@Setter


public class LogisticPatchDto {
    private Long ma;
    private String ten;
    private String sku;
    private String nhaCungCap;
    private String loai;
    private String chiTiet;
    private int soLuong;
    private double gia;
    private LogisticStatus trangThai;
    private boolean isDeleted;

}

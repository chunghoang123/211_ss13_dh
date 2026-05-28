package re.edu.hackathon.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "logistics")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Logistic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ma;
    private String ten;
    private String sku;
    private String nhaCungCap;
    private String loai;
    private String chiTiet;
    private int soLuong;
    private double gia;
    private LogisticStatus trangThai;
    private boolean isDeleted= false;

}

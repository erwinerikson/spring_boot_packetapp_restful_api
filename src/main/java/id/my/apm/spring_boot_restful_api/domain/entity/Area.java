package id.my.apm.spring_boot_restful_api.domain.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "areas")
public class Area {
    @Id
    @Column(name = "area_code")
    private String areaCode;

    private String region;

    @Column(name = "is_active")
    private Integer isActive;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

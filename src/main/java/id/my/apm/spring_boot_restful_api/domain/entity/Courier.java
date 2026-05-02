package id.my.apm.spring_boot_restful_api.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "couriers")
public class Courier {
    
    @Id
    private String initial;

    private String username;

    private String password;

    private String name;

    private String address;

    private String phone;

    @Column(name = "courier_area_code")
    private String courierAreaCode;

    @Column(name = "registered_date")
    private LocalDateTime registeredDate;

    @Column(name = "is_active")
    private Integer isActive;

    private String token;

    @Column(name = "token_expired_at")
    private Long tokenExpiredAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "courier")
    private List<Packet> packets;

    public void setRegisteredDate(LocalDateTime registeredDate) {
        this.registeredDate = registeredDate;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

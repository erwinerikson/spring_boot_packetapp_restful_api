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
@Table(name = "sellers")
public class Seller {
    
    @Id
    private String id;

    @Column(name = "init_courier")
    private String initCourier;

    private String username;

    private String password;

    private String name;

    private String address;

    private String phone;

    @Column(name = "bank_name")
    private String bankName;

    @Column(name = "bank_account")
    private String bankAccount;

    @Column(name = "account_holder_name")
    private String accountHolderName;

    @Column(name = "seller_area_code")
    private String sellerAreaCode;

    @Column(name = "registered_date")
    private LocalDateTime registeredDate;

    @Column(name = "is_active")
    private Integer isActive;

    private String token;

    @Column(name = "token_expired_at")
    private Long tokenExpiredAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public void setRegisteredDate(LocalDateTime registeredDate) {
        this.registeredDate = registeredDate;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

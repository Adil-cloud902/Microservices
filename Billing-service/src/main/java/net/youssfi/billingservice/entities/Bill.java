package net.youssfi.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.youssfi.billingservice.model.Customer;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Date;
import java.util.List;
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private long id;
    private Date billingDate;
    private long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItems;
    @Transient
    private Customer customer;
}

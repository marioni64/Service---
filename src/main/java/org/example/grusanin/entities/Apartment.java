package org.example.grusanin.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "apartments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Apartment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Адрес не должен быть пустым")
    private String address;

    @Column(nullable = false, unique = true, name = "account_number")
    @NotBlank(message = "Лицевой счет не должен быть пустым")
    private String accountNumber;

    @Column(nullable = false)
    private BigDecimal debt = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"apartments", "password"})
    private User user;

    @OneToMany(mappedBy = "apartment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("apartment")
    private List<Bill> bills = new ArrayList<>();

}

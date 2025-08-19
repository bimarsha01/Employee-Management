package org.example.employee_management.Models;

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
@Table(name = "AddressTable")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "add_id")
    private Long add_id;
    @Column(name = "street" , nullable = false , length = 100)
    private String street;
    @Column(name = "city" , nullable = false , length = 100)
    private String city;
    @Column(name = "state" , nullable = false , length = 100)
    private String state;
    @Column(name = "postal" , nullable = false , length = 100)
    private Long postal;

}

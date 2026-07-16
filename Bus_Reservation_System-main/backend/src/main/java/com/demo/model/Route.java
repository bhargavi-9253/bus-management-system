package com.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
@Table(name = "route")   // avoid reserved keywords
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeid;

    @NotBlank(message = "From address is required")
    private String routefrom;

    @NotBlank(message = "To address is required")
    private String routeto;

    @NotNull(message = "distance is required")
    @Positive(message = "distance must be greater than zero")
    private Long distance;
    
    @OneToMany(mappedBy = "route",cascade = CascadeType.ALL, orphanRemoval = true)
//    @JsonBackReference("route-bus")
    @JsonIgnore
    private List<Bus> buses;

}

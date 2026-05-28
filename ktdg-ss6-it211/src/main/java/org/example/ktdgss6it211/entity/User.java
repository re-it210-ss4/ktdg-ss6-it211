package org.example.ktdgss6it211.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Column(nullable = false)
    private String fullName;

    @NotBlank(message = "Tên email không được để trống")
    @Column(nullable = false)
    private String email;

    @Positive(message = "Gpa phải lớn hơn 0")
    @Column(nullable = false)
    private double gpa;
}
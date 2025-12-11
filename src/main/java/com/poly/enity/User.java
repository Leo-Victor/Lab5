package com.poly.enity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Users") // Khớp với tên bảng trong DB
public class User implements Serializable {
    @Id
    String id;
    String password;
    String fullname;
    String email;
    Boolean admin;


}
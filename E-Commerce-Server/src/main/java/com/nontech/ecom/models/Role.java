/**
 * Created By Arun Singh
 * Date:26-08-2025
 * Time:13:20
 * Project Name:Embark-X
 */

package com.nontech.ecom.models;

import com.nontech.ecom.enums.AppRole;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roleId;

    @ToString.Exclude
    @Enumerated(EnumType.STRING)
    @Column(length = 20, name = "role_name")
    private AppRole roleName;
}

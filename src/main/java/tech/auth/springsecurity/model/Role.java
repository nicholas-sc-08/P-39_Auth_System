package tech.auth.springsecurity.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "tb_role")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Role {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "role_id")
    private Integer roleId;

    @Column(name = "name")
    private String name;

    public enum Values {
        ADMIN(1),
        BASIC(2);

        int roleId;

        Values(int roleId) {
            this.roleId = roleId;
        }
    }
}

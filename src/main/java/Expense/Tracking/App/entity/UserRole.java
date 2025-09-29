package Expense.Tracking.App.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "roles")
public class UserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String roleId;

    private String roleName;

    @ManyToMany(mappedBy = "roles")
    private Set<UserInfo> users = new HashSet<>();
}

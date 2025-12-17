package com.sybanh.task_management_api.demo_task_management_api.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username cannot be empty")
    @Size(max = 50, message = "Username must be less than 50 character")
    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @NotBlank(message = "Email cannot be empty")
    @Size(max = 100, message = "Email must be less than 100 character")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotNull(message = "Password cannot be null")
    @Size(min = 8, message = "Password must be over than 8 character")
    private String password;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Category> categories;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Task> tasks;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Schedules> schedules;

    @OneToMany(mappedBy = "recipient", cascade = CascadeType.ALL)
    private List<Notifications> notifications;
}

package io.srproperties.portfolio.security.model;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.Generated;
import lombok.NonNull;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@NoArgsConstructor(force = true)
@AllArgsConstructor(access = AccessLevel.PACKAGE)
@EqualsAndHashCode
@Getter
@Setter
@Builder(toBuilder = true)
@ToString
@Generated
public class User  implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_name")
    @Size(max = 50)
    @NonNull
    private String  userName;

    @Column(name = "password")
    @Size(max = 30)
    @NonNull
    private String  userPassword;

    @Column(name = "first_name")
    @Size(max = 50)
    @NonNull
    private String  userFirstName;

    @Column(name = "last_name")
    @Size(max = 50)
    @NonNull
    private String  userLastName;

    @Column(name = "dob")
    @NonNull
    private LocalDateTime userBirthDate;

    @Column(name = "enabled")
    @NonNull
    private Boolean  userEnabled;

    @Column(name = "last_login_ts")
    private LocalDateTime lastLoginDate;

    @Column(name = "created_by")
    @Size(max = 100)
    @NonNull
    private String  createdBy;

    @Column(name = "updated_by")
    @Size(max = 100)
    private String  updatedBy;

    @Column(name = "created_ts")
    @NonNull
    private LocalDateTime createdDate;

    @Column(name = "updated_ts")
    private LocalDateTime  updatedDate;
}

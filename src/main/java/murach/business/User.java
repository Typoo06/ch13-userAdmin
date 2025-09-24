package murach.business;

import java.io.Serializable;
import javax.persistence.*;

@Entity                 // KHÔNG đặt name="Users" để tránh nhầm với tên bảng
@Table(name = "Users", schema = "dbo") // đặt tên bảng rõ ràng
@Access(AccessType.FIELD)              // ép JPA đọc annotation trên field
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USERID")
    private Long userId;

    @Column(name = "EMAIL", nullable = false, length = 255)
    private String email;

    @Column(name = "FIRSTNAME", length = 100)
    private String firstName;

    @Column(name = "LASTNAME", length = 100)
    private String lastName;

    public User() {}

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}
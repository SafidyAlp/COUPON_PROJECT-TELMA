package mg.telma.coupon.security;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "UserList")
@Data
public class User {

	@Id
	@GeneratedValue
	private Long id;

	private String number;

	private String userName;

	private String email;

	private String password;

	private boolean status;

	private String roles;

}

package vn.clotheH.ClotheShop_prjwebjava.Dto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import vn.clotheH.ClotheShop_prjwebjava.Model.Role;

public class UserDto {
	@NotBlank(message="tài khoản k dc để trống")
	@Pattern(regexp="^[a-zA-Z0-9]+$",message="tài khoản chỉ được chứa chữ cái và số")
	private String username;
	
	
	private String password;

	private String firstname;

	private String lastname;

	private String email;

	private String mobile;

	private String address;

	private String avatar;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate createDate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate updateDate;
	
	private Boolean status = Boolean.TRUE;

	private String description;
	
	private Set<Role> roles = new HashSet<Role>();
	
	private Integer createById;
	
	private Integer updateById;

	public UserDto(
			@NotBlank(message = "tài khoản k dc để trống") @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "tài khoản chỉ được chứa chữ cái và số") String username,
			String password, String firstname, String lastname, String email, String mobile, String address,
			String avatar, LocalDate createDate, LocalDate updateDate, Boolean status, String description,
			Set<Role> roles, Integer createById, Integer updateById) {
		super();
		this.username = username;
		this.password = password;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
		this.avatar = avatar;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.status = status;
		this.description = description;
		this.roles = roles;
		this.createById = createById;
		this.updateById = updateById;
	}

	public UserDto() {
		super();
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public LocalDate getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}

	public LocalDate getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDate updateDate) {
		this.updateDate = updateDate;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

	public Integer getCreateById() {
		return createById;
	}

	public void setCreateById(Integer createById) {
		this.createById = createById;
	}

	public Integer getUpdateById() {
		return updateById;
	}

	public void setUpdateById(Integer updateById) {
		this.updateById = updateById;
	}

	
}

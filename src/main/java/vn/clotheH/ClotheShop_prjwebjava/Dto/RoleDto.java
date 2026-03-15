package vn.clotheH.ClotheShop_prjwebjava.Dto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;


public class RoleDto {
	private String name;

	private String description;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate createDate;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate updateDate;

	private Boolean status = Boolean.TRUE;
	
	private Set<UserDto> users = new HashSet<UserDto>();
	
    private Integer createById;
	
	private Integer updateById;

	public RoleDto(String name, String description, LocalDate createDate, LocalDate updateDate, Boolean status,
			Set<UserDto> users, Integer createById, Integer updateById) {
		super();
		this.name = name;
		this.description = description;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.status = status;
		this.users = users;
		this.createById = createById;
		this.updateById = updateById;
	}

	public RoleDto() {
		super();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public Set<UserDto> getUsers() {
		return users;
	}

	public void setUsers(Set<UserDto> users) {
		this.users = users;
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

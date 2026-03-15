package vn.clotheH.ClotheShop_prjwebjava.Model;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="tbl_contacts")
public class Contacts {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
    private Integer id;

    // Họ tên
	@Column(name = "name")
    private String name;

    // Email
	@Column(name = "email")
    private String email;

    // Tiêu đề
	@Column(name = "subject")
    private String subject;

    // Nội dung
	@Column(name = "message")
    private String message;

    // Thời gian gửi
    @Column(name = "create_date")
    private LocalDateTime createDate;

	public Contacts(Integer id, String name, String email, String subject, String message, LocalDateTime createDate) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.subject = subject;
		this.message = message;
		this.createDate = createDate;
	}

	public Contacts() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	
    
}

package ro.victor.training.jpa2.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ErrorLog {
 
	@Id
	@GeneratedValue
	private Long id;
	
	private String message;

	public ErrorLog() {
	}
	
	public ErrorLog(String message) {
		this.message = message;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	
	
}

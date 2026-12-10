package ro.victor.training.jpa2.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class TeacherDetails {
	
	@Id
	@GeneratedValue
	private Long id;
	@Lob
	private String cv;
	
	public TeacherDetails() {
	}
	

	public TeacherDetails(String cv) {
		this.cv = cv;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCv() {
		return cv;
	}

	public TeacherDetails setCv(String cv) {
		this.cv = cv;
		return this;
	}
	

	
}

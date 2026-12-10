package ro.victor.training.jpa2.domain.entity;

import static java.util.Collections.unmodifiableSet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.OrderColumn;

@Entity
public class Teacher {

	public enum Grade {
		LECTURER, PROFESSOR, CONF, ASSISTENT
	}
	
	@Id
	@GeneratedValue
	private Long id;
	
	private String name;
	
	@Enumerated(EnumType.STRING)
	private Grade grade;
	@OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
	private TeacherDetails details;
	
	@ElementCollection
//	@OrderColumn
	@OrderBy("value ASC, type ASC")
	private List<ContactChannel> channels = new ArrayList<>();

	@OneToMany(mappedBy = "holderTeacher", cascade=CascadeType.PERSIST)
	private Set<Subject> heldSubjects = new HashSet<>() ;
	
	@ManyToMany(mappedBy = "teachers")
	private Set<TeachingActivity> activities = new HashSet<>();
	
	@Embedded
	@AttributeOverrides({
	     @AttributeOverride(name="startHour", column=@Column(name="COUNSELING_START_HOUR"))
	})
	private TimeSlot counselingTimeSlot = new TimeSlot();
	
	public Teacher() {
		
	}
	
	
	public String toString() {
		return "Teacher [id=" + id + ", name=" + name + "]";
	}


	public Teacher(String name) {
		this.name = name;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public TeacherDetails getDetails() {
		return details;
	}

	public void setDetails(TeacherDetails details) {
		this.details = details;
	}

	public Grade getGrade() {
		return grade;
	}

	public void setGrade(Grade grade) {
		this.grade = grade;
	}

	public Set<TeachingActivity> getActivities() {
		return activities;
	}

	public void setActivities(Set<TeachingActivity> activities) {
		this.activities = activities;
	}

	

	public TimeSlot getCounselingTimeSlot() {
		return counselingTimeSlot;
	}

	public void setCounselingTimeSlot(TimeSlot counselingTimeSlot) {
		this.counselingTimeSlot = counselingTimeSlot;
	}

	public List<ContactChannel> getChannels() {
		return channels;
	}

	public void setChannels(List<ContactChannel> channel) {
		this.channels = channel;
	}

	public Set<Subject> getHeldSubjects() {
//		return unmodifiableSet(heldSubjects);
		return heldSubjects;
	}

	public void addSubject(Subject subject) {
		heldSubjects.add(subject);
		subject.setHolderTeacher(this);
	}
	public void removeSubject(Subject subject) {
		 heldSubjects.remove(subject);
		 subject.setHolderTeacher(null);
	}
	
	public void setHeldSubjects(Set<Subject> heldSubjects) {
		new HashSet<>(this.heldSubjects).forEach(this::removeSubject);
		heldSubjects.forEach(this::addSubject);
	}

}

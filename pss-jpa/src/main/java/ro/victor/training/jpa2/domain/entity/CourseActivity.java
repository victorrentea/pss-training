package ro.victor.training.jpa2.domain.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
@DiscriminatorValue("COURSE")
public class CourseActivity extends TeachingActivity {
	@ManyToOne
	private StudentsYear year;

	public StudentsYear getYear() {
		return year;
	}

	public void setYear(StudentsYear year) {
		this.year = year;
	}
	
	
}

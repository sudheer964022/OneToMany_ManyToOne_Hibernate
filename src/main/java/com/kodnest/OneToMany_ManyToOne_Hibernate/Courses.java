package com.kodnest.OneToMany_ManyToOne_Hibernate;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table
public class Courses {

	public Courses() {
		super();
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;

	@Column
	String course_name;

	@ManyToOne
	@JoinColumn(name = "student_id", referencedColumnName = "id")
	Student student_id;

	public Courses(int id, String course_name, Student student_id) {
		super();
		this.id = id;
		this.course_name = course_name;
		this.student_id = student_id;
	}

	public Courses(String course_name, Student student_id) {
		super();
		this.course_name = course_name;
		this.student_id = student_id;
	}

	public Courses(String course_name) {
		super();
		this.course_name = course_name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCourse_name() {
		return course_name;
	}

	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}

	public Student getStudent_id() {
		return student_id;
	}

	public void setStudent_id(Student student_id) {
		this.student_id = student_id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(course_name, id, student_id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Courses other = (Courses) obj;
		return Objects.equals(course_name, other.course_name) && id == other.id
				&& Objects.equals(student_id, other.student_id);
	}

	@Override
	public String toString() {
		return "Courses [id=" + id + ", course_name=" + course_name + ", student_id=" + student_id + "]";
	}

}

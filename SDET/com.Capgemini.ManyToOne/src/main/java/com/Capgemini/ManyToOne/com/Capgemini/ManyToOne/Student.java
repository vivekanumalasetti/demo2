package com.Capgemini.ManyToOne.com.Capgemini.ManyToOne;
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
		
	@Column(name = "name")
	private String name;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "department_id") //Foreign Key
	
	// Default constructor
	public Student() {
		
	}
}


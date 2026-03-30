package com.Capgemini.ManyToOne.com.Capgemini.ManyToOne;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "department")
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "name")
	private String name;
	@OneToMany(mappedBy = "department")
	private List<Student>student;
	
	//Default constructor
	public Department() {
		
	}
}

package com.app.entity;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name="emptab")
public class Employee {
	
	@Id
	@Column(name="eid")
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@GeneratedValue(generator = "testgen")
	@GenericGenerator(name="testgen", strategy = "com.app.generator.MyCustomGen")
	private String empId;
	
	@Column(name="ename")
	private String empName;
	
	@Column(name="esal")
	private Double empSal;
	
	@Column(name="edept")
	private String empDept;
	
	

}

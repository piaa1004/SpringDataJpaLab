package com.ysy.demo.entity;


import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert // ???
//@DynamicUpdate
@Entity
public class Person extends BaseEntity{
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	// nullable is true
	private String name;
	
	@Column(
		length = 20,
		columnDefinition = "varchar(20) default 'UnKnown'"
	)
	private String mobile;

}

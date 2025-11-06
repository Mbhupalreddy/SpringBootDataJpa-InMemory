package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Entity

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
@Table(name="JPA_JOBSEEKER")
public class JobSeeker {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Id")
	//@NonNull
	private Integer id;
	@NonNull
	@Column(name="Name")
	private String name;
	@NonNull
	@Column(name="qualif")
	private String qualif;
	@NonNull
	@Column(name="percentage")
	private Double percentage;
	@NonNull
	//@Transient
	@Column(name="mobile")
	private Long mobileno;
	@NonNull
	@Column(name="addrs")
	private String addrs;
	
	
	
	

}

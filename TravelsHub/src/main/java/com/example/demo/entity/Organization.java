package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Organization {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String orgName;          
    private String ownerName;         
    private String email;
    private int no_buses=0;
    private String contactNumber;     
    private String address;           

    private String gstNumber;         
    private String logoUrl;

}

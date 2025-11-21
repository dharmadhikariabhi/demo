package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Bus {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String busName;         
	    private String busNumber;       

	    private String busType;         
	    private int totalSeats;      

	    private String routeFrom;
	    private String routeTo;

	    private String departureTime;   
	    private String arrivalTime;     

	    private Double Ticket_price;            

	    @ManyToOne
	    @JoinColumn(name = "organization_id")
	    private Organization organization;
	}



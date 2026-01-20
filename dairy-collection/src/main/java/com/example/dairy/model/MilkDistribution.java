package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Supplier")  
public class MilkDistribution
{
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "nav")
	    private String nav;

	    @Column(name = "patta")
	    private String patta;

	    @Column(name = "supplierNo")
	    private String supplierNo;
	    
	    @Column(name = "liter")
	    private Double liter;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNav() {
			return nav;
		}

		public void setNav(String nav) {
			this.nav = nav;
		}

		public String getPatta() {
			return patta;
		}

		public void setPatta(String patta) {
			this.patta = patta;
		}

		public String getSupplierNo() {
			return supplierNo;
		}

		public void setSupplierNo(String supplierNo) {
			this.supplierNo = supplierNo;
		}

		public Double getLiter() {
			return liter;
		}

		public void setLiter(Double liter) {
			this.liter = liter;
		}
	    
	    

}

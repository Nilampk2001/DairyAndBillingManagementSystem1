package com.example.dairy.model;


import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
public class Supplier {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


// सामान्य माहिती
private LocalDate dinak; // दिनांक
private String vibhag; // विभाग
private String supplierCode; // Supplier कोड नं
private String supplierPrakar; // Supplier प्रकार


// वैयक्तिक माहिती
private String nav; // नाव
private String englishNav; // इंग्रजी नाव
private String patta; // पत्ता
private String supplierNo; // Supplier नं
private Double liter; // लिटर
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public LocalDate getDinak() {
	return dinak;
}
public void setDinak(LocalDate dinak) {
	this.dinak = dinak;
}
public String getVibhag() {
	return vibhag;
}
public void setVibhag(String vibhag) {
	this.vibhag = vibhag;
}
public String getSupplierCode() {
	return supplierCode;
}
public void setSupplierCode(String supplierCode) {
	this.supplierCode = supplierCode;
}
public String getSupplierPrakar() {
	return supplierPrakar;
}
public void setSupplierPrakar(String supplierPrakar) {
	this.supplierPrakar = supplierPrakar;
}
public String getNav() {
	return nav;
}
public void setNav(String nav) {
	this.nav = nav;
}
public String getEnglishNav() {
	return englishNav;
}
public void setEnglishNav(String englishNav) {
	this.englishNav = englishNav;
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


// getters & setters

}
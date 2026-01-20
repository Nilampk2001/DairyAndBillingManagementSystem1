package com.example.dairy.model;

import jakarta.persistence.*;

@Entity
public class RateChart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vibhag;   // विभाग निवडा
    private String prakar;   // गाय / म्हैस
    private Double fatFrom;  // फॅट पासून
    private Double fatTo;    // फॅट पर्यंत
    private Double fatRate;  // फॅट रुपये

    private Double snfFrom;  // एस.एन.एफ पासून
    private Double snfTo;    // एस.एन.एफ पर्यंत
    private Double snfRate;  // एस.एन.एफ रुपये

    private Double milkRate; // दूध दर
    private Double fatDiff;
    private Double snfDiff;

    public Double getFatDiff() {
        return fatDiff;
    }
    public void setFatDiff(Double fatDiff) {
        this.fatDiff = fatDiff;
    }

    public Double getSnfDiff() {
        return snfDiff;
    }
    public void setSnfDiff(Double snfDiff) {
        this.snfDiff = snfDiff;
    }


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getVibhag() {
		return vibhag;
	}

	public void setVibhag(String vibhag) {
		this.vibhag = vibhag;
	}

	public String getPrakar() {
		return prakar;
	}

	public void setPrakar(String prakar) {
		this.prakar = prakar;
	}

	public Double getFatFrom() {
		return fatFrom;
	}

	public void setFatFrom(Double fatFrom) {
		this.fatFrom = fatFrom;
	}

	public Double getFatTo() {
		return fatTo;
	}

	public void setFatTo(Double fatTo) {
		this.fatTo = fatTo;
	}

	public Double getFatRate() {
		return fatRate;
	}

	public void setFatRate(Double fatRate) {
		this.fatRate = fatRate;
	}

	public Double getSnfFrom() {
		return snfFrom;
	}

	public void setSnfFrom(Double snfFrom) {
		this.snfFrom = snfFrom;
	}

	public Double getSnfTo() {
		return snfTo;
	}

	public void setSnfTo(Double snfTo) {
		this.snfTo = snfTo;
	}

	public Double getSnfRate() {
		return snfRate;
	}

	public void setSnfRate(Double snfRate) {
		this.snfRate = snfRate;
	}

	public Double getMilkRate() {
		return milkRate;
	}

	public void setMilkRate(Double milkRate) {
		this.milkRate = milkRate;
	}
	

    // Getters & Setters
}

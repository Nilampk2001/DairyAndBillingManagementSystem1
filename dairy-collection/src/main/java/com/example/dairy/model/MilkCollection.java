package com.example.dairy.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "milk_collection") // डेटाबेसमध्ये या नावाने टेबल तयार होईल
public class MilkCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDate collectionDate; 

    @Column(name = "grahakCode")
    private String grahakCode; // उत्पादक कोड (utpadak table शी संबंधित)

    @Column(name = "dudhPrakar")
    private String dudhPrakar; // 

    private Double liter;   // लिटर
    private Double fat;     // फॅट
    private Double degree;  // डिग्री
    private Double snf;     // एस.एन.एफ.
    private Double rate;    // दर
    private Double amount;  // एकूण रक्कम

    @Column(name = "milk_type")
    private String milkType; // गाय किंवा म्हैस

    // १. Default Constructor (गरजेचा आहे)
    public MilkCollection() {
    }
 // नवीन फील्ड: एंट्री कुठून आली (MACHINE / MANUAL)
    private String entrySource; 

   

    // जुने Getters/Setters तसेच ठेवा आणि हे नवीन ॲड करा:
    public String getEntrySource() { return entrySource; }
    public void setEntrySource(String entrySource) { this.entrySource = entrySource; }
    // २. Getters and Setters (डेटा वाचण्यासाठी आणि लिहिण्यासाठी)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    

    

    public LocalDate getCollectionDate() {
		return collectionDate;
	}

	public void setCollectionDate(LocalDate collectionDate) {
		this.collectionDate = collectionDate;
	}

	public String getGrahakCode() {
		return grahakCode;
	}

	public void setGrahakCode(String grahakCode) {
		this.grahakCode = grahakCode;
	}

	public String getDudhPrakar() {
		return dudhPrakar;
	}

	public void setDudhPrakar(String dudhPrakar) {
		this.dudhPrakar = dudhPrakar;
	}

	public Double getLiter() {
        return liter;
    }

    public void setLiter(Double liter) {
        this.liter = liter;
    }

    public Double getFat() {
        return fat;
    }

    public void setFat(Double fat) {
        this.fat = fat;
    }

    public Double getDegree() {
        return degree;
    }

    public void setDegree(Double degree) {
        this.degree = degree;
    }

    public Double getSnf() {
        return snf;
    }

    public void setSnf(Double snf) {
        this.snf = snf;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMilkType() {
        return milkType;
    }

    public void setMilkType(String milkType) {
        this.milkType = milkType;
    }
}

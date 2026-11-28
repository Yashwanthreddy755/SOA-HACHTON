package com.waste.bin.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "waste_bins")
public class Bin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String binCode;
    private String location;
    private double latitude;
    private double longitude;
    private double fillPercentage;
    private String status;

    public Bin() {
    }

    public Long getId() {
        return id;
    }

    public String getBinCode() {
        return binCode;
    }

    public void setBinCode(String binCode) {
        this.binCode = binCode;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getFillPercentage() {
        return fillPercentage;
    }

    public void setFillPercentage(double fillPercentage) {
        this.fillPercentage = fillPercentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

	public Object getFillLevel() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setFillLevel(Object fillLevel) {
		// TODO Auto-generated method stub
		
	}

	public void setId(Object object) {
		// TODO Auto-generated method stub
		
	}
}
package com.demshin.medpro.entities;

import javax.persistence.*;
import java.io.Serializable;

/**
 * This entity is only used to fetch short search results. It's not intended to store or save anything.
 */
@Entity
@Table(name = "clinicsearchresultshort")
public class ClinicSearchResultShort implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "clinic_id")
    private Long clinic_id;

    @Column(name = "commercial_name")
    private String commercial_name;

    @Column(name = "address")
    private String address;

    @Column(name = "image")
    private String image;

    @Column(name = "rating", columnDefinition = "INT(2) default '0'")
    private Integer rating;

    @Column(name = "reviewsnumber", columnDefinition = "INT(12) default '0'")
    private Integer reviewsNumber;

    @Column(name = "network")
    private Boolean network;

    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "schedule")
    private String schedule;

    @Column(name = "phone")
    private String phone;

    public ClinicSearchResultShort() {
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getClinic_id() {
        return clinic_id;
    }

    public void setClinic_id(Long clinic_id) {
        this.clinic_id = clinic_id;
    }

    public String getCommercial_name() {
        return commercial_name;
    }

    public void setCommercial_name(String commercial_name) {
        this.commercial_name = commercial_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Integer getReviewsNumber() {
        return reviewsNumber;
    }

    public void setReviewsNumber(Integer reviewsNumber) {
        this.reviewsNumber = reviewsNumber;
    }

    public Boolean isNetwork() {
        return network;
    }

    public void setNetwork(Boolean network) {
        this.network = network;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

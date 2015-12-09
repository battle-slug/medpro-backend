package com.demshin.medpro.entities;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "districts")
public class District {

	@Id
	@Column(name = "district_id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long district_id;

	@Column(name = "distname", length = 50, nullable = false)
	private String distName;
//
//	@OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
//	@JoinTable( name="district_region", 
//    joinColumns=@JoinColumn(name="district_id"), 
//    inverseJoinColumns=@JoinColumn(name="region_id"))
//	private List<Region> regions;
//	
	@OneToMany(fetch=FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval=true)
	@JoinColumn(name="district_id")
	private List<Region> regions;

	public District(String distName) {
		this.distName=distName;
	}

	public District() {
		super();
		// TODO Auto-generated constructor stub
	}

	public District(String distName, long l) {
		this.distName=distName;
		district_id = l;
	}

	public String getDistName() {
		return distName;
	}

	public void setDistName(String distName) {
		this.distName = distName;
	}

	public List<Region> getRegions() {
		return regions;
	}

	public void setRegions(List<Region> regions) {
		this.regions = regions;
	}

	public Long getDistrict_id() {
		return district_id;
	}

	public void setDistrict_id(Long district_id) {
		this.district_id = district_id;
	}

}

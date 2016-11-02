package com.demshin.medpro.entities;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.demshin.medpro.util.DateDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@Entity
@Table(name = "appointment")
public class Appointment {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name = "created", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", insertable = false, updatable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date created;
	@Column(name = "starttime", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date startTime;
	@Column(name = "endtime", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date endTime;

	@Column(name = "firstconsultation", columnDefinition = "boolean default true")
	private Boolean firstConsultation;
	@Column(name = "comments")
	private String comments;
	@Column(name = "processed", columnDefinition = "boolean default false")
	private Boolean processed;
	@Column(name = "confirmed", columnDefinition = "boolean default false")
	private Boolean confirmed;
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "canceltime", nullable = true)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date cancelTime;
	@Column(name = "cancelledbypatient", nullable = true)
	private Boolean cancelledByPatient;

	@Column(name = "occuredbyclinic", columnDefinition = "boolean default false")
	private Boolean occuredByClinic;

	@Column(name = "occuredbypatient", nullable = true)
	private Boolean occuredByPatient;
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "doctorprofile_id")
	private DoctorProfile doctorProfile;
	@JsonIgnore
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "insurancecompany_id")
	private InsuranceCompany insuranceCompany;

	@JsonSerialize
	@JsonDeserialize
	@Transient
	private List<Day> currentCalendar;

	@JsonSerialize
	@JsonDeserialize
	@Transient
	private Long clinicId;

	@JsonSerialize
	@JsonDeserialize
	@Transient
	private Long doctorId;

	@Column(name = "doctorname", insertable = false, updatable = false)
	private String doctorName;

	@Column(name = "insurancecompany_id", insertable = false, updatable = false)
	private Long insuranceCompanyId;

	@Column(name = "doctorprofile_id", insertable = false, updatable = false)
	private Long doctorProfileId;

	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinColumn(name = "patient_id")
	private Patient patient;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "state_id")
	private State state = new State();

	@OneToOne
	@JoinColumn(name = "clinicreviewid")
	private Review clinicReview;

	@OneToOne
	@JoinColumn(name = "doctorreviewid")
	private Review doctorReview;

	@Column(name = "linkValidity", nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	@JsonDeserialize(using = DateDeserializer.class)
	private Date linkValidity;

	@Column(name = "token")
	private String token;

	public Appointment() {
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Boolean getFirstConsultation() {
		return firstConsultation;
	}

	public void setFirstConsultation(Boolean firstConsultation) {
		this.firstConsultation = firstConsultation;
	}

	public Boolean getProcessed() {
		return processed;
	}

	public void setProcessed(Boolean processed) {
		this.processed = processed;
	}

	public Boolean getConfirmed() {
		return confirmed;
	}

	public void setConfirmed(Boolean confirmed) {
		this.confirmed = confirmed;
	}

	public Date getCancelTime() {
		return cancelTime;
	}

	public void setCancelTime(Date cancelTime) {
		this.cancelTime = cancelTime;
	}

	public Boolean getCancelledByPatient() {
		return cancelledByPatient;
	}

	public void setCancelledByPatient(Boolean cancelledByPatient) {
		this.cancelledByPatient = cancelledByPatient;
	}

	public Boolean getOccuredByClinic() {
		return occuredByClinic;
	}

	public void setOccuredByClinic(Boolean occuredByClinic) {
		this.occuredByClinic = occuredByClinic;
	}

	public Boolean getOccuredByPatient() {
		return occuredByPatient;
	}

	public void setOccuredByPatient(Boolean occuredByPatient) {
		this.occuredByPatient = occuredByPatient;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public DoctorProfile getDoctorProfile() {
		return doctorProfile;
	}

	public void setDoctorProfile(DoctorProfile doctorProfile) {
		this.doctorProfile = doctorProfile;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public InsuranceCompany getInsuranceCompany() {
		return insuranceCompany;
	}

	public void setInsuranceCompany(InsuranceCompany insuranceCompany) {
		this.insuranceCompany = insuranceCompany;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getInsuranceCompanyId() {
		return insuranceCompanyId;
	}

	public void setInsuranceCompanyId(Long insuranceCompanyId) {
		this.insuranceCompanyId = insuranceCompanyId;
	}

	public Long getDoctorProfileId() {
		return doctorProfileId;
	}

	public void setDoctorProfileId(Long doctorProfileId) {
		this.doctorProfileId = doctorProfileId;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((doctorProfileId == null) ? 0 : doctorProfileId.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((startTime == null) ? 0 : startTime.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Appointment other = (Appointment) obj;
		if (doctorProfileId == null) {
			if (other.doctorProfileId != null)
				return false;
		} else if (!doctorProfileId.equals(other.doctorProfileId))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (startTime == null) {
			if (other.startTime != null)
				return false;
		} else if (!startTime.equals(other.startTime))
			return false;
		return true;
	}

	public List<Day> getCurrentCalendar() {
		return currentCalendar;
	}

	public void setCurrentCalendar(List<Day> currentCalendar) {
		this.currentCalendar = currentCalendar;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	public Long getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Long doctorId) {
		this.doctorId = doctorId;
	}

	public Long getClinicId() {
		return clinicId;
	}

	public void setClinicId(Long clinicId) {
		this.clinicId = clinicId;
	}

	@Override
	public String toString() {
		return "Appointment [id=" + id + ", created=" + created + ", startTime=" + startTime
		    + ", endTime=" + endTime + ", firstConsultation=" + firstConsultation + ", comments="
		    + comments + ", processed=" + processed + ", confirmed=" + confirmed + ", cancelTime="
		    + cancelTime + ", cancelledByPatient=" + cancelledByPatient + ", occuredByClinic="
		    + occuredByClinic + ", occuredByPatient=" + occuredByPatient + ", doctorProfile="
		    + doctorProfile + ", insuranceCompany=" + insuranceCompany + ", currentCalendar="
		    + currentCalendar + ", clinicId=" + clinicId + ", doctorId=" + doctorId
		    + ", doctorName=" + doctorName + ", insuranceCompanyId=" + insuranceCompanyId
		    + ", doctorProfileId=" + doctorProfileId + ", patient=" + patient + ", state=" + state
		    + "]";
	}

	public Review getClinicReview() {
		return clinicReview;
	}

	public void setClinicReview(Review clinicReview) {
		this.clinicReview = clinicReview;
	}

	public Review getDoctorReview() {
		return doctorReview;
	}

	public void setDoctorReview(Review doctorReview) {
		this.doctorReview = doctorReview;
	}

	public Date getLinkValidity() {
		return linkValidity;
	}

	public void setLinkValidity(Date linkValidity) {
		this.linkValidity = linkValidity;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

}

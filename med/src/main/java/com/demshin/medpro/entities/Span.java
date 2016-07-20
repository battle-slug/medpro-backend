package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@Entity
@Table(name = "span")
public class Span implements Comparable<Span> {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "span_id")
	private Long span_id;
	@Column(name = "text")
	private String text;
	@Column(name = "start")
	private String start;
	@Column(name = "end")
	private String end;
	
	@Transient
	@JsonSerialize
	@JsonDeserialize
	private boolean busy;

	public Span() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getSpan_id() {
		return span_id;
	}

	public void setSpan_id(Long span_id) {
		this.span_id = span_id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	public Span(String text, String start, String end) {
		super();
		this.text = text;
		this.start = start;
		this.end = end;
	}

	public boolean isBusy() {
		return busy;
	}

	public void setBusy(boolean busy) {
		this.busy = busy;
	}

	@Override
	public int compareTo(Span o) {
		return this.start.compareTo(o.start);
	}

	@Override
	public String toString() {
		return "Span [span_id=" + span_id + ", text=" + text + ", start=" + start + ", end=" + end + ", busy=" + busy
				+ "]";
	}
}

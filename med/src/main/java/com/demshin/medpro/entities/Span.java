package com.demshin.medpro.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "span")
public class Span {
	@Id
	@Column(name = "span_id")
	private Long span_id;
	@Column(name = "text")
	private String text;
	@Column(name = "start")
	private String start;
	@Column(name = "end")
	private String end;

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
}

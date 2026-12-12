package com.ziad.models;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "History")
public class History implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long id_history;

	@Column(name = "history")
	private String history;

	@Column(name = "date")
	private Date date;

	public History() {

	}
	
	public History(Long id_history, String history, Date date) {
		super();
		this.id_history = id_history;
		this.history = history;
		this.date = date;
	}

	public History(String history, Date date) {
		super();
		this.history = history;
		this.date = date;
	}

	public Long getId_history() {
		return id_history;
	}

	public void setId_history(Long id_history) {
		this.id_history = id_history;
	}

	public String getHistory() {
		return history;
	}

	public void setHistory(String history) {
		this.history = history;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

}

package com.ziad.service.deliberation;

import javax.persistence.Embeddable;

import com.ziad.models.AcademicYear;

@Embeddable
public class ComposedKey {
	private AcademicYear year;
	private Long idElement;

	public ComposedKey(AcademicYear year, Long idElement) {
		super();
		this.year = year;
		this.idElement = idElement;
	}

	public AcademicYear getYear() {
		return year;
	}

	public void setYear(AcademicYear year) {
		this.year = year;
	}

	public Long getIdElement() {
		return idElement;
	}

	public void setIdElement(Long idElement) {
		this.idElement = idElement;
	}

}

package com.ziad.models;

public interface GradeNorm {

	public Long getIdStudent();
	
	public Double getGrade();

	public void setGrade(Double grade);

	public boolean isValid();

	public void setValid(boolean isValid);

	public String getState();

	public void setState(String state);
	
	public void calculateState();
	
	public Student getStudent();
	
	public ElementNorm getElement();
	
	public Double getValidation();

}

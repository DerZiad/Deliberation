package com.ziad.utilities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ziad.models.AcademicYear;
import com.ziad.repositories.AcademicYearRepository;
@Service
public class Algorithms {
	
	@Autowired
	private AcademicYearRepository academicYearRepository;
	
	@SuppressWarnings("deprecation")
	public AcademicYear grabCurrentAcademicYear() {
	    Date date = new Date();
	    Integer year = java.time.LocalDate.now().getYear();
	    if(date.getMonth() <= 7){
	    	year = year - 1;
	    }
		return academicYearRepository.getAcademicYear(year);
	}
	
	public List<AcademicYear> getNextFiveYear(){
		AcademicYear year = grabCurrentAcademicYear();
		ArrayList<AcademicYear> years = new ArrayList<AcademicYear>();
		years.add(year);
		int i = year.getAcademic_year() + 1;
		int end = i + 5;
		for(int j = i;j<=end;j++) {
			AcademicYear yearTemp = academicYearRepository.getAcademicYear(j);
			years.add(yearTemp);
		}
		return years;
	}
	
	public static String convertStringUppercase(String string) {
		String ch1 = "";
		String ch2 = "";
		int number = 0;
		for(int i =0;i<string.length();i++) {
			if(number == 0) {
				ch1 = (string.charAt(i)+"").toUpperCase();
			}else {
				ch2 = ch2 + string.charAt(i);
			}
			number++;
		}
		return ch1 + ch2.toLowerCase();
	}
	
}

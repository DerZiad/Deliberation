package com.ziad.utilities;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.ziad.enums.GradeType;
import com.ziad.models.Student;

public class ExcelExport {

	private XSSFWorkbook workbook;
	private XSSFSheet sheet;
	private List<Student> students;

	public ExcelExport(List<Student> students) {
		super();
		this.students = students;
		workbook = new XSSFWorkbook();
		sheet = workbook.createSheet("Students");
	}

	public void export(HttpServletResponse response, GradeType grade) throws IOException {
		writeHeaderRow(grade);
		fillStudent();
		ServletOutputStream outputStream = response.getOutputStream();
		workbook.write(outputStream);
		outputStream.close();
	}

	private void writeHeaderRow(GradeType grade) {

		Row row = sheet.createRow(0);

		Cell cell = row.createCell(0);
		cell.setCellValue("Massar");

		Cell cell1 = row.createCell(1);
		cell1.setCellValue("Name");

		Cell cell2 = row.createCell(2);
		cell2.setCellValue("Firstname");

		if (grade.equals(GradeType.EXAM_REGULAR)) {
			Cell cell3 = row.createCell(3);
			cell3.setCellValue(GradeType.CONTROL.name());

			Cell cell4 = row.createCell(4);
			cell4.setCellValue(GradeType.TP.name());
			Cell cell5 = row.createCell(5);
			cell5.setCellValue(grade.name());
		}else {
			Cell cell5 = row.createCell(3);
			cell5.setCellValue(grade.name());
		}

		

	}

	private void fillStudent() {
		for (int i = 0; i < students.size(); i++) {
			Row row = sheet.createRow(i + 1);

			Cell cell = row.createCell(0);
			cell.setCellValue(students.get(i).getMassar_edu());

			Cell cell1 = row.createCell(1);
			cell1.setCellValue(students.get(i).getFirst_name_fr());

			Cell cell2 = row.createCell(2);
			cell2.setCellValue(students.get(i).getLast_name_fr());

			Cell cell3 = row.createCell(3);
			cell3.setCellValue("");

			Cell cell4 = row.createCell(4);
			cell4.setCellValue("");

			Cell cell5 = row.createCell(5);
			cell5.setCellValue("");
		}
	}

}

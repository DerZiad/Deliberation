package com.ziad.utilities;

import java.awt.Color;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.LevelGrade;
import com.ziad.models.ModuleGrade;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedModuleGrade;
import com.ziad.repositories.ModuleGradesRepository;

public class PDFExport {

	private Document document;

	private final static java.net.URL BACHELOR_LINK_LOGO = PDFExport.class.getResource("/pdf/umi-logo.png");

	public PDFExport(HttpServletResponse response, String filename) throws DocumentException, IOException {
		response.setContentType("application/pdf");
		String headerKey = "Content-Disposition";
		String headerValue = "attachment; filename=" + filename + ".pdf";
		response.setHeader(headerKey, headerValue);

		/*
		 * Initializing document
		 */
		document = new Document(PageSize.A4);
		PdfWriter.getInstance(document, response.getOutputStream());
		document.open();

	}

	public void generatePvLevel(List<LevelGrade> lists, Level level)
			throws DocumentException, MalformedURLException, IOException {

		document.addTitle("Deliberation for " + level.getLevel_label());
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Deliberation report / Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		Paragraph paragModule = new Paragraph();

		Phrase phrase1 = new Phrase("Level :");
		phrase1.setFont(valueText);

		Phrase phrase2 = new Phrase(level.getLevel_label());
		phrase2.setFont(simpleText);

		paragModule.add(phrase1);
		paragModule.add(phrase2);

		Paragraph paragHead = new Paragraph();
		paragHead.setSpacingBefore(14);
		Phrase phrase11 = new Phrase("Program head:");
		phrase11.setFont(valueText);

		Phrase phrase22 = new Phrase(level.getProgram().getProgram_head().getProfessor_name() + " "
				+ level.getProgram().getProgram_head().getProfessor_firstname());
		phrase22.setFont(simpleText);

		paragHead.add(phrase11);
		paragHead.add(phrase22);

		document.add(paragModule);
		document.add(paragHead);

		/**
		 * 
		 * Setting up table
		 * 
		 **/

		PdfPTable table = new PdfPTable(5);
		table.setWidthPercentage(100);
		table.setSpacingBefore(20);

		/**
		 * Making headers
		 */
		PdfPCell massarCell = new PdfPCell();
		Phrase massarPhrase = new Phrase("Massar");
		massarPhrase.setFont(simpleText);
		massarCell.setPhrase(massarPhrase);
		massarCell.setBackgroundColor(Color.YELLOW);
		massarCell.setPadding(5);

		table.addCell(massarCell);

		PdfPCell nameCell = new PdfPCell();
		Phrase namePhrase = new Phrase("Name");
		namePhrase.setFont(simpleText);
		nameCell.setPhrase(namePhrase);
		nameCell.setBackgroundColor(Color.YELLOW);
		nameCell.setPadding(5);

		table.addCell(nameCell);

		PdfPCell firstnameCell = new PdfPCell();
		Phrase firstnamePhrase = new Phrase("First name");
		firstnamePhrase.setFont(simpleText);
		firstnameCell.setPhrase(firstnamePhrase);
		firstnameCell.setBackgroundColor(Color.YELLOW);
		firstnameCell.setPadding(5);

		table.addCell(firstnameCell);

		PdfPCell gradeCell = new PdfPCell();
		Phrase gradePhrase = new Phrase("Grade");
		gradePhrase.setFont(simpleText);
		gradeCell.setPhrase(gradePhrase);
		gradeCell.setBackgroundColor(Color.YELLOW);
		gradeCell.setPadding(5);

		table.addCell(gradeCell);

		PdfPCell stateCell = new PdfPCell();
		Phrase statePhrase = new Phrase("State");
		statePhrase.setFont(simpleText);
		stateCell.setPhrase(statePhrase);
		stateCell.setBackgroundColor(Color.YELLOW);
		stateCell.setPadding(5);

		table.addCell(stateCell);

		/***
		 * Fill the table
		 */
		for (LevelGrade grade : lists) {
			PdfPCell massarCell1 = new PdfPCell();
			Phrase massarPhrase1 = new Phrase(grade.getIdComposed().getStudent().getMassar_edu());
			massarPhrase1.setFont(simpleText);
			massarCell1.setPhrase(massarPhrase1);
			massarCell1.setBackgroundColor(Color.WHITE);
			massarCell1.setPadding(5);

			table.addCell(massarCell1);

			PdfPCell nameCell1 = new PdfPCell();
			Phrase namePhrase1 = new Phrase(grade.getIdComposed().getStudent().getFirst_name_fr());
			namePhrase1.setFont(simpleText);
			nameCell1.setPhrase(namePhrase1);
			nameCell1.setBackgroundColor(Color.WHITE);
			nameCell1.setPadding(5);

			table.addCell(nameCell1);

			PdfPCell firstnameCell1 = new PdfPCell();
			Phrase firstnamePhrase1 = new Phrase(grade.getIdComposed().getStudent().getLast_name_fr());
			firstnamePhrase1.setFont(simpleText);
			firstnameCell1.setPhrase(firstnamePhrase1);
			firstnameCell1.setBackgroundColor(Color.WHITE);
			firstnameCell1.setPadding(5);

			table.addCell(firstnameCell1);

			Color c = null;
			if (grade.isValid())
				c = Color.GREEN;
			else
				c = Color.RED;

			PdfPCell gradeCell1 = new PdfPCell();
			Phrase gradePhrase1 = new Phrase(grade.getGrade() + "");
			gradePhrase1.setFont(simpleText);
			gradeCell1.setPhrase(gradePhrase1);
			gradeCell1.setBackgroundColor(c);
			gradeCell1.setPadding(5);

			table.addCell(gradeCell1);

			PdfPCell stateCell1 = new PdfPCell();
			Phrase statePhrase1 = new Phrase(grade.getState());
			statePhrase1.setFont(simpleText);
			stateCell1.setPhrase(statePhrase1);
			stateCell1.setBackgroundColor(c);
			stateCell1.setPadding(5);

			table.addCell(stateCell1);
		}
		document.add(table);

	}

	public void generatePvModule(List<ModuleGrade> lists, CourseModule module)
			throws DocumentException, MalformedURLException, IOException {

		document.addTitle("Deliberation for " + module.getModule_label());
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Deliberation report / Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		Paragraph paragModule = new Paragraph();

		Phrase phrase1 = new Phrase("Module :");
		phrase1.setFont(valueText);

		Phrase phrase2 = new Phrase(module.getModule_label());
		phrase2.setFont(simpleText);

		paragModule.add(phrase1);
		paragModule.add(phrase2);

		Paragraph paragHead = new Paragraph();
		paragHead.setSpacingBefore(14);
		Phrase phrase11 = new Phrase("Module head:");
		phrase11.setFont(valueText);

		Phrase phrase22 = new Phrase(module.getModule_head().getProfessor_name() + " "
				+ module.getModule_head().getProfessor_firstname());
		phrase22.setFont(simpleText);

		paragHead.add(phrase11);
		paragHead.add(phrase22);

		document.add(paragModule);
		document.add(paragHead);

		/**
		 * 
		 * Setting up table
		 * 
		 **/

		PdfPTable table = new PdfPTable(5);
		table.setWidthPercentage(100);
		table.setSpacingBefore(20);

		/**
		 * Making headers
		 */
		PdfPCell massarCell = new PdfPCell();
		Phrase massarPhrase = new Phrase("Massar");
		massarPhrase.setFont(simpleText);
		massarCell.setPhrase(massarPhrase);
		massarCell.setBackgroundColor(Color.YELLOW);
		massarCell.setPadding(5);

		table.addCell(massarCell);

		PdfPCell nameCell = new PdfPCell();
		Phrase namePhrase = new Phrase("Name");
		namePhrase.setFont(simpleText);
		nameCell.setPhrase(namePhrase);
		nameCell.setBackgroundColor(Color.YELLOW);
		nameCell.setPadding(5);

		table.addCell(nameCell);

		PdfPCell firstnameCell = new PdfPCell();
		Phrase firstnamePhrase = new Phrase("First name");
		firstnamePhrase.setFont(simpleText);
		firstnameCell.setPhrase(firstnamePhrase);
		firstnameCell.setBackgroundColor(Color.YELLOW);
		firstnameCell.setPadding(5);

		table.addCell(firstnameCell);

		PdfPCell gradeCell = new PdfPCell();
		Phrase gradePhrase = new Phrase("Grade");
		gradePhrase.setFont(simpleText);
		gradeCell.setPhrase(gradePhrase);
		gradeCell.setBackgroundColor(Color.YELLOW);
		gradeCell.setPadding(5);

		table.addCell(gradeCell);

		PdfPCell stateCell = new PdfPCell();
		Phrase statePhrase = new Phrase("State");
		statePhrase.setFont(simpleText);
		stateCell.setPhrase(statePhrase);
		stateCell.setBackgroundColor(Color.YELLOW);
		stateCell.setPadding(5);

		table.addCell(stateCell);

		/***
		 * Fill the table
		 */
		for (ModuleGrade grade : lists) {
			PdfPCell massarCell1 = new PdfPCell();
			Phrase massarPhrase1 = new Phrase(grade.getIdComposed().getStudent().getMassar_edu());
			massarPhrase1.setFont(simpleText);
			massarCell1.setPhrase(massarPhrase1);
			massarCell1.setBackgroundColor(Color.WHITE);
			massarCell1.setPadding(5);

			table.addCell(massarCell1);

			PdfPCell nameCell1 = new PdfPCell();
			Phrase namePhrase1 = new Phrase(grade.getIdComposed().getStudent().getFirst_name_fr());
			namePhrase1.setFont(simpleText);
			nameCell1.setPhrase(namePhrase1);
			nameCell1.setBackgroundColor(Color.WHITE);
			nameCell1.setPadding(5);

			table.addCell(nameCell1);

			PdfPCell firstnameCell1 = new PdfPCell();
			Phrase firstnamePhrase1 = new Phrase(grade.getIdComposed().getStudent().getLast_name_fr());
			firstnamePhrase1.setFont(simpleText);
			firstnameCell1.setPhrase(firstnamePhrase1);
			firstnameCell1.setBackgroundColor(Color.WHITE);
			firstnameCell1.setPadding(5);

			table.addCell(firstnameCell1);

			Color c = null;
			if (grade.isValid())
				c = Color.GREEN;
			else
				c = Color.RED;

			PdfPCell gradeCell1 = new PdfPCell();
			Phrase gradePhrase1 = new Phrase(grade.getGrade() + "");
			gradePhrase1.setFont(simpleText);
			gradeCell1.setPhrase(gradePhrase1);
			gradeCell1.setBackgroundColor(c);
			gradeCell1.setPadding(5);

			table.addCell(gradeCell1);

			PdfPCell stateCell1 = new PdfPCell();
			Phrase statePhrase1 = new Phrase(grade.getState());
			statePhrase1.setFont(simpleText);
			stateCell1.setPhrase(statePhrase1);
			stateCell1.setBackgroundColor(c);
			stateCell1.setPadding(5);

			table.addCell(stateCell1);
		}
		document.add(table);

	}

	public void generatePvElement(List<ElementGrade> elementGrades, Element element)
			throws DocumentException, MalformedURLException, IOException {
		document.addTitle("Deliberation for " + element.getElement_label());
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Deliberation report / Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		Paragraph paragModule = new Paragraph();

		Phrase phrase1 = new Phrase("Element :");
		phrase1.setFont(valueText);

		Phrase phrase2 = new Phrase(element.getElement_label());
		phrase2.setFont(simpleText);

		paragModule.add(phrase1);
		paragModule.add(phrase2);

		Paragraph paragHead = new Paragraph();
		paragHead.setSpacingBefore(14);
		Phrase phrase11 = new Phrase("Professor :");
		phrase11.setFont(valueText);

		Phrase phrase22 = new Phrase(element.getProfessors().get(0).getProfessor_name() + " "
				+ element.getProfessors().get(0).getProfessor_firstname());
		phrase22.setFont(simpleText);

		paragHead.add(phrase11);
		paragHead.add(phrase22);

		document.add(paragModule);
		document.add(paragHead);

		/**
		 * 
		 * Setting up table
		 * 
		 **/

		PdfPTable table = new PdfPTable(5);
		table.setWidthPercentage(100);
		table.setSpacingBefore(20);

		/**
		 * Making headers
		 */
		PdfPCell massarCell = new PdfPCell();
		Phrase massarPhrase = new Phrase("Massar");
		massarPhrase.setFont(simpleText);
		massarCell.setPhrase(massarPhrase);
		massarCell.setBackgroundColor(Color.YELLOW);
		massarCell.setPadding(5);

		table.addCell(massarCell);

		PdfPCell nameCell = new PdfPCell();
		Phrase namePhrase = new Phrase("Name");
		namePhrase.setFont(simpleText);
		nameCell.setPhrase(namePhrase);
		nameCell.setBackgroundColor(Color.YELLOW);
		nameCell.setPadding(5);

		table.addCell(nameCell);

		PdfPCell firstnameCell = new PdfPCell();
		Phrase firstnamePhrase = new Phrase("First name");
		firstnamePhrase.setFont(simpleText);
		firstnameCell.setPhrase(firstnamePhrase);
		firstnameCell.setBackgroundColor(Color.YELLOW);
		firstnameCell.setPadding(5);

		table.addCell(firstnameCell);

		PdfPCell gradeCell = new PdfPCell();
		Phrase gradePhrase = new Phrase("Grade");
		gradePhrase.setFont(simpleText);
		gradeCell.setPhrase(gradePhrase);
		gradeCell.setBackgroundColor(Color.YELLOW);
		gradeCell.setPadding(5);

		table.addCell(gradeCell);

		PdfPCell stateCell = new PdfPCell();
		Phrase statePhrase = new Phrase("State");
		statePhrase.setFont(simpleText);
		stateCell.setPhrase(statePhrase);
		stateCell.setBackgroundColor(Color.YELLOW);
		stateCell.setPadding(5);

		table.addCell(stateCell);

		/***
		 * Fill the table
		 */
		for (ElementGrade grade : elementGrades) {
			PdfPCell massarCell1 = new PdfPCell();
			Phrase massarPhrase1 = new Phrase(grade.getIdComposed().getStudent().getMassar_edu());
			massarPhrase1.setFont(simpleText);
			massarCell1.setPhrase(massarPhrase1);
			massarCell1.setBackgroundColor(Color.WHITE);
			massarCell1.setPadding(5);

			table.addCell(massarCell1);

			PdfPCell nameCell1 = new PdfPCell();
			Phrase namePhrase1 = new Phrase(grade.getIdComposed().getStudent().getFirst_name_fr());
			namePhrase1.setFont(simpleText);
			nameCell1.setPhrase(namePhrase1);
			nameCell1.setBackgroundColor(Color.WHITE);
			nameCell1.setPadding(5);

			table.addCell(nameCell1);

			PdfPCell firstnameCell1 = new PdfPCell();
			Phrase firstnamePhrase1 = new Phrase(grade.getIdComposed().getStudent().getLast_name_fr());
			firstnamePhrase1.setFont(simpleText);
			firstnameCell1.setPhrase(firstnamePhrase1);
			firstnameCell1.setBackgroundColor(Color.WHITE);
			firstnameCell1.setPadding(5);

			table.addCell(firstnameCell1);

			Color c = null;
			if (grade.isValid())
				c = Color.GREEN;
			else
				c = Color.RED;
			if (!grade.isAbsent()) {
				PdfPCell gradeCell1 = new PdfPCell();
				Phrase gradePhrase1 = new Phrase(grade.getGrade() + "");
				gradePhrase1.setFont(simpleText);
				gradeCell1.setPhrase(gradePhrase1);
				gradeCell1.setBackgroundColor(c);
				gradeCell1.setPadding(5);

				table.addCell(gradeCell1);
			} else {
				PdfPCell gradeCell1 = new PdfPCell();
				Phrase gradePhrase1 = new Phrase("Absent");
				gradePhrase1.setFont(simpleText);
				gradeCell1.setPhrase(gradePhrase1);
				gradeCell1.setBackgroundColor(c);
				gradeCell1.setPadding(5);

				table.addCell(gradeCell1);
			}

			PdfPCell stateCell1 = new PdfPCell();
			Phrase statePhrase1 = new Phrase(grade.getState());
			statePhrase1.setFont(simpleText);
			stateCell1.setPhrase(statePhrase1);
			stateCell1.setBackgroundColor(c);
			stateCell1.setPadding(5);

			table.addCell(stateCell1);
		}
		document.add(table);

	}

	public void generateUltimatePv(Semester semester, ModuleGradesRepository moduleGradeRepository,
			Deliberation deliberation) throws MalformedURLException, IOException, DocumentException {
		document.addTitle("Deliberation for " + semester.getSemester_label());
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Deliberation report / Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		Paragraph paragHeader = new Paragraph();

		Phrase phrase1 = new Phrase("Header");
		phrase1.setFont(valueText);

		Phrase phrase2 = new Phrase(
				"Institution :" + semester.getLevel().getProgram().getInstitution().getInstitution_name()
						+ " Program: " + semester.getLevel().getProgram().getProgram_name());
		phrase2.setFont(simpleText);

		paragHeader.add(phrase1);
		paragHeader.add(phrase2);

		Paragraph parag = new Paragraph("Semester :" + semester.getSemester_label());
		parag.setSpacingBefore(15);
		document.add(parag);

		Paragraph paragProgram = new Paragraph();

		Phrase phrase11 = new Phrase("Program head");
		phrase1.setFont(valueText);

		Professor prof = semester.getLevel().getProgram().getProgram_head();
		Phrase phrase22 = new Phrase("     " + prof.getProfessor_name() + " " + prof.getProfessor_firstname());
		phrase2.setFont(simpleText);

		paragProgram.add(phrase11);
		paragProgram.add(phrase22);
		paragProgram.setSpacingBefore(15);
		document.add(paragProgram);

		/**
		 * 
		 * Setting up table
		 * 
		 **/
		PdfPTable table = new PdfPTable(semester.getModules().size() + 5);
		table.setWidthPercentage(100);
		table.setSpacingBefore(20);

		/**
		 * Making headers
		 */
		PdfPCell massarCell = new PdfPCell();
		Phrase massarPhrase = new Phrase("Massar");
		massarPhrase.setFont(simpleText);
		massarCell.setPhrase(massarPhrase);
		massarCell.setBackgroundColor(Color.YELLOW);
		massarCell.setPadding(5);

		table.addCell(massarCell);

		PdfPCell nameCell = new PdfPCell();
		Phrase namePhrase = new Phrase("Name");
		namePhrase.setFont(simpleText);
		nameCell.setPhrase(namePhrase);
		nameCell.setBackgroundColor(Color.YELLOW);
		nameCell.setPadding(5);

		table.addCell(nameCell);

		PdfPCell firstnameCell = new PdfPCell();
		Phrase firstnamePhrase = new Phrase("First name");
		firstnamePhrase.setFont(simpleText);
		firstnameCell.setPhrase(firstnamePhrase);
		firstnameCell.setBackgroundColor(Color.YELLOW);
		firstnameCell.setPadding(5);

		table.addCell(firstnameCell);

		PdfPCell stateCell = new PdfPCell();
		Phrase statePhrase = new Phrase("State");
		statePhrase.setFont(simpleText);
		stateCell.setPhrase(statePhrase);
		stateCell.setBackgroundColor(Color.YELLOW);
		stateCell.setPadding(5);

		table.addCell(stateCell);

		for (CourseModule module : semester.getModules()) {
			PdfPCell moduleCell = new PdfPCell();
			Phrase modulePhrase = new Phrase(module.getModule_label());
			modulePhrase.setFont(simpleText);
			moduleCell.setPhrase(modulePhrase);
			moduleCell.setPadding(5);

			table.addCell(moduleCell);
		}

		PdfPCell semesterCell = new PdfPCell();
		Phrase semesterPhrase = new Phrase("Grade semester");
		semesterPhrase.setFont(simpleText);
		semesterCell.setPhrase(semesterPhrase);
		semesterCell.setPadding(5);

		table.addCell(semesterCell);

		for (SemesterGrade grade : deliberation.getSemesterGrades()) {
			Student student = grade.getIdComposed().getStudent();
			PdfPCell massarCell1 = new PdfPCell();
			Phrase massarPhrase1 = new Phrase(student.getMassar_edu());
			massarPhrase1.setFont(simpleText);
			massarCell1.setPhrase(massarPhrase1);
			massarCell1.setBackgroundColor(Color.WHITE);
			massarCell1.setPadding(5);

			table.addCell(massarCell1);

			PdfPCell nameCell1 = new PdfPCell();
			Phrase namePhrase1 = new Phrase(student.getFirst_name_fr());
			namePhrase1.setFont(simpleText);
			nameCell1.setPhrase(namePhrase1);
			nameCell1.setBackgroundColor(Color.WHITE);
			nameCell1.setPadding(5);

			table.addCell(nameCell1);

			PdfPCell firstnameCell1 = new PdfPCell();
			Phrase firstnamePhrase1 = new Phrase(student.getLast_name_fr());
			firstnamePhrase1.setFont(simpleText);
			firstnameCell1.setPhrase(firstnamePhrase1);
			firstnameCell1.setBackgroundColor(Color.WHITE);
			firstnameCell1.setPadding(5);

			table.addCell(firstnameCell1);

			PdfPCell stateCell1 = new PdfPCell();
			Phrase statePhrase1 = new Phrase(student.getLast_name_fr());
			statePhrase1.setFont(simpleText);
			stateCell1.setPhrase(statePhrase1);
			stateCell1.setBackgroundColor(Color.WHITE);
			stateCell1.setPadding(5);

			table.addCell(firstnameCell1);

			for (CourseModule module : semester.getModules()) {
				ModuleGrade moduleGrade = moduleGradeRepository.getOne(new ComposedModuleGrade(module, student,deliberation.getAcademicYear()));
				Color c = null;
				if (moduleGrade.isValid())
					c = Color.GREEN;
				else
					c = Color.RED;

				PdfPCell gradeCell1 = new PdfPCell();
				Phrase gradePhrase1 = new Phrase(moduleGrade.getGrade() + "");
				gradePhrase1.setFont(simpleText);
				gradeCell1.setPhrase(gradePhrase1);
				gradeCell1.setBackgroundColor(c);
				gradeCell1.setPadding(5);

				table.addCell(gradeCell1);
			}

			Color c = null;
			if (grade.isValid())
				c = Color.GREEN;
			else
				c = Color.RED;

			PdfPCell gradeCell1 = new PdfPCell();
			Phrase gradePhrase1 = new Phrase(grade.getGrade() + "");
			gradePhrase1.setFont(simpleText);
			gradeCell1.setPhrase(gradePhrase1);
			gradeCell1.setBackgroundColor(c);
			gradeCell1.setPadding(5);

			table.addCell(gradeCell1);
		}
		table.setSpacingAfter(15);
		document.add(table);

		for (CourseModule module : semester.getModules()) {

			Professor professor = module.getModule_head();

			Paragraph paragModuleHead = new Paragraph();

			Phrase ph = new Phrase("Module head - " + module.getModule_label());
			ph.setFont(valueText);

			Phrase ph1 = new Phrase("     " + professor.getProfessor_name() + " " + professor.getProfessor_firstname());

			paragModuleHead.add(ph);
			paragModuleHead.add(ph1);
			paragModuleHead.setSpacingBefore(14);
			document.add(paragModuleHead);
		}

	}

	public void generateStudentTranscript(Semester semester, Student student, ModuleGradesRepository moduleGradeRepository,AcademicYear year)
			throws DocumentException, MalformedURLException, IOException {

		document.addTitle("Grade transcript");
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		/**
		 * 
		 * Setting up table
		 * 
		 **/

		PdfPTable table = new PdfPTable(4);
		table.setWidthPercentage(100);
		table.setSpacingBefore(20);
		/**
		 * Making headers
		 */
		PdfPCell massarCell = new PdfPCell();
		Phrase massarPhrase = new Phrase("Module");
		massarPhrase.setFont(simpleText);
		massarCell.setPhrase(massarPhrase);
		massarCell.setBackgroundColor(Color.YELLOW);
		massarCell.setPadding(5);

		table.addCell(massarCell);

		PdfPCell gradeCell = new PdfPCell();
		Phrase gradePhrase = new Phrase("Grade");
		gradePhrase.setFont(simpleText);
		gradeCell.setPhrase(gradePhrase);
		gradeCell.setBackgroundColor(Color.YELLOW);
		gradeCell.setPadding(5);

		table.addCell(gradeCell);

		PdfPCell stateCell = new PdfPCell();
		Phrase statePhrase = new Phrase("State");
		statePhrase.setFont(simpleText);
		stateCell.setPhrase(statePhrase);
		stateCell.setBackgroundColor(Color.YELLOW);
		stateCell.setPadding(5);

		table.addCell(stateCell);

		PdfPCell nameCell = new PdfPCell();
		Phrase namePhrase = new Phrase("Professor");
		namePhrase.setFont(simpleText);
		nameCell.setPhrase(namePhrase);
		nameCell.setBackgroundColor(Color.YELLOW);
		nameCell.setPadding(5);

		table.addCell(nameCell);

		for (CourseModule module : semester.getModules()) {

			try {
				ModuleGrade grade = moduleGradeRepository.getOne(new ComposedModuleGrade(module, student,year));
				PdfPCell studentModuleCell = new PdfPCell();
				Phrase studentModulePhrase = new Phrase(module.getModule_label());
				studentModulePhrase.setFont(simpleText);
				studentModuleCell.setPhrase(studentModulePhrase);
				studentModuleCell.setPadding(5);

				table.addCell(studentModuleCell);

				Color c = grade.isValid() ? Color.GREEN : Color.RED;

				PdfPCell studentGradeCell = new PdfPCell();
				Phrase studentGradePhrase = new Phrase(grade.getGrade() + "");
				studentGradePhrase.setFont(simpleText);
				studentGradeCell.setPhrase(studentGradePhrase);
				studentGradeCell.setBackgroundColor(c);
				studentGradeCell.setPadding(5);

				table.addCell(studentGradeCell);

				PdfPCell stateStudentCell = new PdfPCell();
				Phrase stateStudentPhrase = new Phrase(grade.getState());
				stateStudentPhrase.setFont(simpleText);
				stateStudentCell.setPhrase(stateStudentPhrase);
				stateStudentCell.setBackgroundColor(c);
				stateStudentCell.setPadding(5);

				table.addCell(stateStudentCell);

				PdfPCell professorNameCell = new PdfPCell();
				Phrase professorNamePhrase = new Phrase(module.getModule_head().getProfessor_name() + " "
						+ module.getModule_head().getProfessor_firstname());
				professorNamePhrase.setFont(simpleText);
				professorNameCell.setPhrase(professorNamePhrase);
				professorNameCell.setPadding(5);

				table.addCell(professorNameCell);
			} catch (Exception e) {
				System.out.println("Exception");
				e.printStackTrace();
				break;
			}
		}
		document.add(table);
	}

	public void generateEnrollmentCertificate(Semester semester, Student student)
			throws DocumentException, MalformedURLException, IOException {
		document.addTitle("Enrollment certificate");
		Image img = Image.getInstance(BACHELOR_LINK_LOGO);
		img.scaleToFit(110, 68);
		document.add(img);
		Font valueText = new Font(Font.COURIER, 18, Font.BOLD);
		valueText.setColor(Color.RED);

		Font simpleText = new Font(Font.COURIER, 18, Font.BOLDITALIC);

		Paragraph paragTitle = new Paragraph();
		Phrase title = new Phrase("Moulay Ismail University");
		title.setFont(valueText);
		paragTitle.add(title);
		document.add(paragTitle);

		Paragraph paragCertificate = new Paragraph();
		Phrase certificate = new Phrase("Enrollment certificate");
		certificate.setFont(valueText);
		paragCertificate.add(certificate);
		document.add(paragCertificate);

		Paragraph paragModule = new Paragraph();

		Phrase phrase1 = new Phrase("Semester :");
		phrase1.setFont(valueText);

		Phrase phrase2 = new Phrase(semester.getSemester_label());
		phrase2.setFont(simpleText);

		paragModule.add(phrase1);
		paragModule.add(phrase2);
		document.add(paragModule);

		Paragraph parag = new Paragraph();
		Professor resp = semester.getLevel().getProgram().getProgram_head();
		Phrase phrase1S = new Phrase("I, " + resp.getProfessor_firstname() + " " + resp.getProfessor_name() + ", head of the program"
				+ ", certify that the student " + student.getFirst_name_fr() + " " + student.getLast_name_fr()
				+ " is enrolled at the faculty and currently studying in " + semester.getSemester_label());
		phrase1S.setFont(valueText);

		Phrase phrase2S = new Phrase(semester.getSemester_label());
		phrase2S.setFont(simpleText);

		parag.add(phrase1S);
		document.add(parag);
	}

	public void closeDocument() {
		document.close();
	}
}

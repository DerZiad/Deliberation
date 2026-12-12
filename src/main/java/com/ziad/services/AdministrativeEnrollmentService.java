package com.ziad.services;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import javax.mail.MessagingException;
import javax.persistence.EntityNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ziad.enums.Gender;
import com.ziad.enums.AppRole;
import com.ziad.enums.EnrollmentType;
import com.ziad.exceptions.CSVReaderOException;
import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.exceptions.FormatReaderException;
import com.ziad.models.AcademicYear;
import com.ziad.models.Country;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.History;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.OnlineRegistration;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.Semester;
import com.ziad.models.User;
import com.ziad.models.compositeid.ComposedAdministrativeEnrollment;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.CountryRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProgramRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.repositories.AdministrativeEnrollmentRepository;
import com.ziad.repositories.OnlineRegistrationRepository;
import com.ziad.repositories.PedagogicalEnrollmentRepository;
import com.ziad.repositories.ModuleRepository;
import com.ziad.repositories.ElementGradeRepository;
import com.ziad.repositories.SemesterRepository;
import com.ziad.services.interfaces.AdministrativeEnrollmentInterface;
import com.ziad.utilities.Algorithms;
import com.ziad.utilities.ExcelReader;
import com.ziad.utilities.JSONConverter;
import com.ziad.utilities.SendEmailService;
import com.ziad.utilities.beans.HtmlMessage;

@Service
@Primary
public class AdministrativeEnrollmentService implements AdministrativeEnrollmentInterface {

	@Autowired
	private AdministrativeEnrollmentRepository administrativeEnrollment;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private ProgramRepository programRepository;
	@Autowired
	private OnlineRegistrationRepository onlineRegistrationRepository;
	@Autowired
	private PedagogicalEnrollmentRepository pedagogicalEnrollmentRepository;
	@Autowired
	private HistoryRepository historyRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AcademicYearRepository academic_year_repository;
	@Autowired
	private AdministrativeEnrollmentRepository administrative_enrollment_repository;
	@Autowired
	private ExcelReader excel_service;
	@Autowired
	private ElementGradeRepository elementGradeRepository;
	@Autowired
	private JSONConverter converter;
	@Autowired
	private ModuleRepository moduleRepository;

	@Autowired
	private CountryRepository countryRepository;

	@Autowired
	private SemesterRepository semesterRepository;

	@Autowired
	private SendEmailService mailer;
	
	@Autowired
	private Algorithms algorithmRepo;

	@Override
	public ArrayList<Object> prepareEnrollmentDatas() throws DataNotFoundExceptions {
		List<OnlineRegistration> students = onlineRegistrationRepository.getAllOnlineRegistrationsAccepted();
		List<Program> programs = programRepository.findAll();
		AcademicYear academic_years = algorithmRepo.grabCurrentAcademicYear();
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(students);
		requirements.add(programs);
		requirements.add(academic_years);
		return requirements;
	}

	@Override
	public void createAdministrativeEnrollment(Long id_academic_year, Long id_online_registration, Long id_program,
			MultipartFile photo, MultipartFile bac, MultipartFile transcript, MultipartFile birth_certificate,
			MultipartFile cin) throws EntityNotFoundException, IOException, MessagingException {
		AdministrativeEnrollment administrative_enrollment = new AdministrativeEnrollment();
		Student student = new Student();
		Program program = programRepository.getOne(id_program);

		ComposedAdministrativeEnrollment id_composed = new ComposedAdministrativeEnrollment(student, program);

		OnlineRegistration onlineRegistration = onlineRegistrationRepository.getOne(id_online_registration);
		student.setAcademy(onlineRegistration.getAcademy());
		student.setBac_place(onlineRegistration.getBac_place());
		student.setBac_type(onlineRegistration.getBac_type());
		student.setBac_year(onlineRegistration.getBac_year());
		student.setBirth_date(onlineRegistration.getBirth_date());
		student.setBirth_place(onlineRegistration.getBirth_place());
		student.setCity(onlineRegistration.getCity());
		student.setCne(onlineRegistration.getCne());
		student.setFirst_name_ar(onlineRegistration.getFirst_name_ar());
		student.setFirst_name_fr(onlineRegistration.getFirst_name_fr());
		student.setGender(onlineRegistration.getGender());
		student.setHigh_school(onlineRegistration.getHigh_school());
		student.setLast_name_ar(onlineRegistration.getLast_name_ar());
		student.setLast_name_fr(onlineRegistration.getLast_name_fr());
		student.setMassar_edu(onlineRegistration.getMassar_edu());
		student.setMention(onlineRegistration.getMention());
		student.setNationality(onlineRegistration.getNationality());
		student.setProvince(onlineRegistration.getProvince());
		student.setRegistration_date(onlineRegistration.getRegistration_date());
		student.setEmail(onlineRegistration.getEmail());
		/**
		 * Create the user account
		 */
		User user = new User();
		user.setUsername(student.getEmail());
		// The initial password is the first name; the student changes it later
		user.setPassword(passwordEncoder.encode(onlineRegistration.getLast_name_fr().toLowerCase()));
		user.setActive(1);
		user.addRole(AppRole.ROLE_STUDENT);
		student.setUser(user);
		studentRepository.save(student);

		// --------------------partie creation d enrollment
		// administrative----------------------------//

		AcademicYear academic_year = academic_year_repository.getOne(id_academic_year);
		administrative_enrollment.setAcademic_year(academic_year);
		administrative_enrollment.setDate_pre_enrollment(onlineRegistration.getRegistration_date());
		
		LocalDate ld = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		java.util.Date date = Date.from(ld.atStartOfDay(defaultZoneId).toInstant());
		administrative_enrollment.setDate_valid_enrollment(date);
		
		if (!bac.isEmpty()) {
			administrative_enrollment.setBac(bac.getBytes());
		}
		if (!birth_certificate.isEmpty()) {
			administrative_enrollment.setBirth_certificate(birth_certificate.getBytes());
		}
		if (!transcript.isEmpty()) {
			administrative_enrollment.setTranscript(transcript.getBytes());
		}
		if (!cin.isEmpty()) {
			administrative_enrollment.setCin(cin.getBytes());
		}
		if (!photo.isEmpty()) {
			administrative_enrollment.setPhoto(photo.getBytes());
		}
		
		administrative_enrollment.setComposite_association_id(id_composed);
		administrative_enrollment.encodeAll();

		administrativeEnrollment.save(administrative_enrollment);

		onlineRegistrationRepository.delete(onlineRegistration);

		String body = "Your administrative enrollment is complete. Your Deliberation account:\n Username: "
				+ administrative_enrollment.getStudent().getUser().getUsername() + "\n Password :"
				+ administrative_enrollment.getStudent().getLast_name_fr().toLowerCase();

		HtmlMessage htmlmessage = new HtmlMessage(administrative_enrollment.getStudent().getEmail(), body,
				"Your administrative enrollment is complete", administrative_enrollment.getStudent().getLast_name_fr() + " "
						+ administrative_enrollment.getStudent().getFirst_name_fr());
		mailer.sendEmail(htmlmessage);

		/*
		 * Pedagogical enrollment automatique
		 */
		List<Level> levels = program.getLevels();
		Level firststep = levels.get(0);

		for (Semester semester : firststep.getSemesters()) {
			for (CourseModule module : semester.getModules()) {
				for (Element element : module.getElements()) {
					ComposedPedagogicalEnrollment composedId = new ComposedPedagogicalEnrollment(student, element,academic_year);
					PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(composedId,
							academic_year, false, EnrollmentType.SEMESTER);
					this.pedagogicalEnrollmentRepository.save(pedagogical_enrollment);
					ElementGrade grade = new ElementGrade(composedId, -1d,
							administrative_enrollment.getAcademic_year());
					elementGradeRepository.save(grade);
				}
			}
		}

	}

	@Override
	public void deleteAdministrativeEnrollment(Long id_student, Long id_program) throws EntityNotFoundException {

		Student student = studentRepository.getOne(id_student);
		Program program = programRepository.getOne(id_program);

		ComposedAdministrativeEnrollment administrative_enrollment = new ComposedAdministrativeEnrollment(student,
				program);
		administrative_enrollment_repository.deleteById(administrative_enrollment);
	}

	@Override
	public ArrayList<Object> listAdministrativeEnrollments() throws DataNotFoundExceptions {
		List<Program> programs = programRepository.findAll();
		ArrayList<Object> list = new ArrayList<Object>();
		list.add(academic_year_repository.findAll());
		list.add(programs);
		list.add(converter.convertSemester(semesterRepository.findAll()));
		list.add(converter.convertCourseModule(moduleRepository.findAll()));
		list.add(administrative_enrollment_repository.findAll());

		return list;
	}

	@Override
	public ArrayList<Object> getAdministrativeEnrollment(Long id_program, Long id_student)
			throws EntityNotFoundException, UnsupportedEncodingException {
		Program program = programRepository.getOne(id_program);
		Student student = studentRepository.getOne(id_student);

		ComposedAdministrativeEnrollment administrative_enrollment_id = new ComposedAdministrativeEnrollment(
				student, program);
		AdministrativeEnrollment administrative_enrollment = administrative_enrollment_repository
				.getOne(administrative_enrollment_id);
		administrative_enrollment.encodeAll();
		ArrayList<Object> requirements = new ArrayList<Object>();
		requirements.add(administrative_enrollment);
		requirements.add(onlineRegistrationRepository.findAll());
		requirements.add(programRepository.findAll());
		requirements.add(academic_year_repository.findAll());
		requirements.add(countryRepository.findAll());

		return requirements;
	}

	@Override
	public List<String> uploadAdministrativeEnrollment(MultipartFile file)
			throws CSVReaderOException, IOException, FormatReaderException {
		List<String> errors = new ArrayList<String>();
		Iterator<Row> rows = excel_service.readAdministrativeEnrollment(file);
		rows.next();
		int line = 1;
		while (rows.hasNext()) {
			line++;
			try {
				Row row = rows.next();
				String academic_year_string = row.getCell(0).getStringCellValue();
				String massar = row.getCell(1).getStringCellValue();
				String name = row.getCell(2).getStringCellValue();
				String firstname = row.getCell(3).getStringCellValue();
				String program = row.getCell(4).getStringCellValue();
				Double scholarship = row.getCell(5).getNumericCellValue();

				/***
				 * Look up the program without a join, because the user may
				 * type the program name in lowercase
				 */
				List<Program> programs = programRepository.findAll();
				List<Program> programs_filtered = programs.stream()
						.filter(programI -> programI.getProgram_name().toLowerCase().equals(program.toLowerCase()))
						.collect(Collectors.toList());
				if (programs_filtered.isEmpty()) {
					errors.add("Row " + line + ": the program \"" + program + "\" does not exist");
					continue;
				}
				Program programObject = programs_filtered.get(0);

				/**
				 * Same for the online registration and academic year
				 */
				List<OnlineRegistration> online_registrations = onlineRegistrationRepository.findAll();
				List<OnlineRegistration> online_registrations_filtered = online_registrations.stream()
						.filter(enrollment -> enrollment.getFirst_name_fr().toLowerCase().equals(name.toLowerCase())
								&& enrollment.getLast_name_fr().toLowerCase().equals(firstname.toLowerCase())
								&& enrollment.getMassar_edu().toLowerCase().equals(massar.toLowerCase()))
						.collect(Collectors.toList());

				if (online_registrations_filtered.isEmpty()) {
					errors.add("Row " + line + ": no online registration matches " + massar + " " + name + " "
							+ firstname);
					continue;
				}
				boolean alreadyEnrolled = studentRepository.findAll().stream()
						.anyMatch(existing -> massar.equalsIgnoreCase(existing.getMassar_edu()));
				if (alreadyEnrolled) {
					errors.add("Row " + line + ": " + name + " " + firstname + " (" + massar + ") is already enrolled");
					continue;
				}
				OnlineRegistration enrollmentEnLigneObject = online_registrations_filtered.get(0);
				Integer year = convertYear(academic_year_string);
				List<AcademicYear> academic_years = academic_year_repository.findAll();
				List<AcademicYear> academic_years_filtered = academic_years.stream()
						.filter(academic_year -> academic_year.getAcademic_year() == year)
						.collect(Collectors.toList());
				AcademicYear academic_year = null;
				if (academic_years_filtered.size() != 0) {
					academic_year = academic_years_filtered.get(0);
				} else {
					academic_year = new AcademicYear(year);
					academic_year_repository.save(academic_year);
				}

				AdministrativeEnrollment administrative_enrollment = new AdministrativeEnrollment();
				Student student = new Student();

				ComposedAdministrativeEnrollment id_composed = new ComposedAdministrativeEnrollment(student,
						programObject);

				student.setAcademy(enrollmentEnLigneObject.getAcademy());
				student.setBac_place(enrollmentEnLigneObject.getBac_place());
				student.setBac_type(enrollmentEnLigneObject.getBac_type());
				student.setBac_year(enrollmentEnLigneObject.getBac_year());
				student.setBirth_date(enrollmentEnLigneObject.getBirth_date());
				student.setBirth_place(enrollmentEnLigneObject.getBirth_place());
				student.setCity(enrollmentEnLigneObject.getCity());
				student.setCne(enrollmentEnLigneObject.getCne());
				student.setFirst_name_ar(enrollmentEnLigneObject.getFirst_name_ar());
				student.setFirst_name_fr(enrollmentEnLigneObject.getFirst_name_fr());
				student.setGender(enrollmentEnLigneObject.getGender());
				student.setHigh_school(enrollmentEnLigneObject.getHigh_school());
				student.setLast_name_ar(enrollmentEnLigneObject.getLast_name_ar());
				student.setLast_name_fr(enrollmentEnLigneObject.getLast_name_fr());
				student.setMassar_edu(enrollmentEnLigneObject.getMassar_edu());
				student.setMention(enrollmentEnLigneObject.getMention());
				student.setNationality(enrollmentEnLigneObject.getNationality());
				student.setProvince(enrollmentEnLigneObject.getProvince());
				student.setRegistration_date(enrollmentEnLigneObject.getRegistration_date());
				student.setEmail(enrollmentEnLigneObject.getEmail());
				/**
				 * Create the user account
				 */
				User user = new User();
				user.setUsername(student.getEmail());
				// The initial password is the first name; the student changes it later
				user.setPassword(passwordEncoder.encode(enrollmentEnLigneObject.getLast_name_fr().toLowerCase()));
				user.setActive(1);
				user.addRole(AppRole.ROLE_STUDENT);
				student.setUser(user);
				studentRepository.save(student);
				onlineRegistrationRepository.save(enrollmentEnLigneObject);

				// --------------------partie creation d enrollment
				// administrative----------------------------//

				administrative_enrollment.setAcademic_year(academic_year);
				administrative_enrollment.setDate_pre_enrollment(enrollmentEnLigneObject.getRegistration_date());
				LocalDate ld = LocalDate.now();
				ZoneId defaultZoneId = ZoneId.systemDefault();
				java.util.Date date = Date.from(ld.atStartOfDay(defaultZoneId).toInstant());
				administrative_enrollment.setDate_valid_enrollment(date);
				administrative_enrollment.setScholarship(scholarship == 1);
				administrative_enrollment.setComposite_association_id(id_composed);
				administrativeEnrollment.save(administrative_enrollment);

				/*
				 * Pedagogical enrollment automatique
				 */
				List<Level> levels = programObject.getLevels();
				Level firststep = levels.get(0);

				for (Semester semester : firststep.getSemesters()) {
					for (CourseModule module : semester.getModules()) {
						for (Element element : module.getElements()) {
							ComposedPedagogicalEnrollment composedId = new ComposedPedagogicalEnrollment(student,
									element,academic_year);
							PedagogicalEnrollment pedagogical_enrollment = new PedagogicalEnrollment(composedId,
									academic_year, false, EnrollmentType.SEMESTER);
							this.pedagogicalEnrollmentRepository.save(pedagogical_enrollment);
							ElementGrade grade = new ElementGrade(composedId, 0d,
									administrative_enrollment.getAcademic_year());
							elementGradeRepository.save(grade);
						}
					}
				}

			} catch (IndexOutOfBoundsException | IllegalStateException | NullPointerException e) {
				errors.add("Row " + line + ": the row does not follow the expected column format");
			} catch (FormatReaderException e1) {
				errors.add(e1.getMessage());
			} catch (NumberFormatException e2) {
				errors.add("Scholarship must be 1 or 0");
			}
		}
		return errors;
	}

	private Integer convertYear(String year) throws FormatReaderException {
		Integer indexofslash = year.indexOf("/");
		if (indexofslash == -1)
			throw new FormatReaderException("The academic year format is yyyy/yyyy");
		Integer first_part = null;
		try {
			first_part = Integer.parseInt(year.substring(0, indexofslash));
		} catch (NumberFormatException e) {
			throw new FormatReaderException("The year must be a whole number");
		}
		return first_part;
	}

	@Override
	public List<AdministrativeEnrollment> listAdministrativeEnrollmentByFilter(Long idProgram, Long idAcademicYear,
			Long idSemester, Long idModule) throws DataNotFoundExceptions, EntityNotFoundException {
		List<AdministrativeEnrollment> listsEnrollment = new ArrayList<AdministrativeEnrollment>();
		
		if (idModule != null) {
			CourseModule module = moduleRepository.getOne(idModule);
			listsEnrollment = administrative_enrollment_repository.listAdministrativeEnrollmentsByModule(module);
			System.out.println(listsEnrollment.size());
		} else if (idSemester != null) {
			Semester semester = semesterRepository.getOne(idSemester);
			listsEnrollment = administrative_enrollment_repository
					.listAdministrativeEnrollmentsBySemester(semester);
		} else if (idProgram != null) {
			Program program = programRepository.getOne(idProgram);
			listsEnrollment = administrative_enrollment_repository.listAdministrativeEnrollmentsByProgram(program);
		}

		if (idAcademicYear != null) {
			listsEnrollment = listsEnrollment.stream()
					.filter(enrollment -> enrollment.getAcademic_year().getId_academic_year() == idAcademicYear)
					.collect(Collectors.toList());
		}

		return listsEnrollment;
	}

	@Override
	public void modifyAdministrativeEnrollment(String last_name_fr, String last_name_ar, String first_name_fr,
			String first_name_ar, String massar_edu, String cne, String nationality, Gender gender, String birth_date,
			String birth_place, String city, String province, Integer bac_year, String bac_type, String mention,
			String high_school, String bac_place, String academy, String date_pre_enrollment,
			String date_valid_enrollment, Long id_student, Long id_program, MultipartFile photo, MultipartFile bac,
			MultipartFile transcript_grade, MultipartFile birth_certificate_document, MultipartFile cin, Long id_academic_year)
			throws IOException {
		Student student = studentRepository.getOne(id_student);
		Program program = programRepository.getOne(id_program);

		ComposedAdministrativeEnrollment composed_id = new ComposedAdministrativeEnrollment(student, program);
		AdministrativeEnrollment administrative_enrollment = administrative_enrollment_repository.getOne(composed_id);
		AcademicYear academic_year = academic_year_repository.getOne(id_academic_year);

		administrative_enrollment.setAcademic_year(academic_year);
		administrative_enrollment.setDate_pre_enrollment(convertDate(date_pre_enrollment));
		administrative_enrollment.setDate_valid_enrollment(convertDate(date_valid_enrollment));

		if (!bac.isEmpty()) {
			administrative_enrollment.setBac(bac.getBytes());
		}
		if (!birth_certificate_document.isEmpty()) {
			administrative_enrollment.setBirth_certificate(birth_certificate_document.getBytes());
		}
		if (!transcript_grade.isEmpty()) {
			administrative_enrollment.setTranscript(transcript_grade.getBytes());
		}
		if (!cin.isEmpty()) {
			administrative_enrollment.setCin(cin.getBytes());
		}
		if (!photo.isEmpty()) {
			administrative_enrollment.setPhoto(photo.getBytes());
		}

		administrative_enrollment.getStudent();

		administrative_enrollment.getStudent().setLast_name_fr(last_name_fr);
		administrative_enrollment.getStudent().setLast_name_ar(last_name_ar);
		administrative_enrollment.getStudent().setFirst_name_fr(first_name_fr);
		administrative_enrollment.getStudent().setFirst_name_ar(first_name_ar);
		administrative_enrollment.getStudent().setMassar_edu(massar_edu);
		administrative_enrollment.getStudent().setCne(cne);

		/**
		 * Grabbing country
		 */
		Country country = countryRepository.getOne(nationality);

		administrative_enrollment.getStudent().setNationality(country);
		administrative_enrollment.getStudent().setGender(gender);
		administrative_enrollment.getStudent().setBirth_date(convertDate(birth_date));
		administrative_enrollment.getStudent().setBirth_place(birth_place);
		administrative_enrollment.getStudent().setCity(city);
		administrative_enrollment.getStudent().setProvince(province);
		administrative_enrollment.getStudent().setBac_year(bac_year);
		administrative_enrollment.getStudent().setBac_type(bac_type);
		administrative_enrollment.getStudent().setMention(mention);
		administrative_enrollment.getStudent().setHigh_school(high_school);
		administrative_enrollment.getStudent().setBac_place(bac_place);
		administrative_enrollment.getStudent().setAcademy(academy);		
		
		administrative_enrollment_repository.save(administrative_enrollment);
		historyRepository.save(new History(
				"documents of student " + administrative_enrollment.getStudent().getFirst_name_fr() + " "
						+ administrative_enrollment.getStudent().getLast_name_fr() + " updated by the administration",
				new java.util.Date()));

	}

	@SuppressWarnings({ "deprecation", "unused" })
	private Date convertDate(String dateString) throws EntityNotFoundException {
		try {
			java.time.LocalDate day = java.time.LocalDate.parse(dateString.substring(0, 10));
			return Date.from(day.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
		} catch (Exception e) {
			throw new EntityNotFoundException();
		}
	}

}

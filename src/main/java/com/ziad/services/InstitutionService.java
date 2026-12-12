package com.ziad.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.ziad.exceptions.DataNotFoundExceptions;
import com.ziad.models.Element;
import com.ziad.models.Institution;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.History;
import com.ziad.models.CourseModule;
import com.ziad.models.Professor;
import com.ziad.models.Semester;
import com.ziad.repositories.InstitutionRepository;
import com.ziad.repositories.HistoryRepository;
import com.ziad.services.interfaces.InstitutionInterface;

@Primary
@Configuration
@EnableAutoConfiguration
@ComponentScan({ "com.ziad.repositories", "com.ziad.models" })
@EntityScan(basePackages = { "com.ziad.models" })
@EnableJpaRepositories(basePackages = { "com.ziad.repositories" })
@EnableTransactionManagement
@Service
public class InstitutionService implements InstitutionInterface {
	@Autowired
	private InstitutionRepository institutionRepository;
	@Autowired
	private HistoryRepository historyRepository;

	public void createInstitution(String name) {
		Institution institution = new Institution(name);
		institutionRepository.save(institution);

		/**
		 * On sauvegarde l'history à chaque fois
		 * 
		 **/
		historyRepository.save(new History("établissement " + name + " créé", new Date()));
	}

	public List<Institution> getInstitutions() throws DataNotFoundExceptions {
		List<Institution> institutions_lists = institutionRepository.findAll();
		if (institutions_lists.size() == 0)
			throw new DataNotFoundExceptions();
		return institutions_lists;
	}

	public Institution getInstitutionById(Long id) throws EntityNotFoundException {
		Institution institution = institutionRepository.getOne(id);
		return institution;
	}

	public void deleteInstitution(Long id) throws EntityNotFoundException {
		Institution institution = institutionRepository.getOne(id);
		String name = institution.getInstitution_name();
		historyRepository.save(new History("institution " + name + " supprimé", new Date()));
		institutionRepository.deleteById(id);
	}

	public List<Program> getProgramsListByInstitution(Long id)
			throws EntityNotFoundException, DataNotFoundExceptions {
		Institution institution = institutionRepository.getOne(id);

		List<Program> lists_de_programs = institution.getPrograms();
		if (lists_de_programs.size() == 0)
			/**
			 * 
			 * *Si la list des programs récuperer est empty je retourne une exception
			 * 
			 **/
			throw new DataNotFoundExceptions();
		return lists_de_programs;
	}

	public List<Professor> getProfessorsListByInstitution(Long id)
			throws EntityNotFoundException, DataNotFoundExceptions {
		Institution institution = institutionRepository.getOne(id);
		/**
		 * On récupere la list des programs , si il n'ya pas de program , pas la peine
		 * de continuer throw new DataNotFoundException
		 */
		List<Program> lists_de_programs = institution.getPrograms();
		if (lists_de_programs.size() == 0)
			throw new DataNotFoundExceptions();

		/**
		 * Pour récuperer tous les profs on doit récuperer les elements de chaque
		 * programs, ce n'est pas bien de la parcourir comme ca mais c'est la seule
		 * solution pour éviter les relations cyclique
		 */
		List<Professor> lists_de_professors = new ArrayList<Professor>();
		for (Program program : lists_de_programs) {
			List<Level> levels = program.getLevels();
			for (Level level : levels) {
				List<Semester> semesters = level.getSemesters();
				listSemester(lists_de_professors, semesters);
			}
		}
		if (lists_de_professors.size() == 0)
			throw new DataNotFoundExceptions();
		return lists_de_professors;
	}

	private void listSemester(List<Professor> lists_de_professors, List<Semester> semesters) {
		for (Semester semester : semesters) {
			List<CourseModule> modules = semester.getModules();
			for (CourseModule module : modules) {
				List<Element> elements = module.getElements();
				for (Element element : elements) {
					lists_de_professors.addAll(element.getProfessors());
				}
			}
		}
	}

	@Override
	public void modifyInstitutionById(Long id, String name) throws EntityNotFoundException {
		Institution institution = institutionRepository.getOne(id);
		historyRepository.save(new History(
				"institution " + institution.getInstitution_name() + " modifié en " + name, new Date()));
		institution.setInstitution_name(name);
		institutionRepository.save(institution);// La modification n'est pas necessaire dans ce champs
	}

}

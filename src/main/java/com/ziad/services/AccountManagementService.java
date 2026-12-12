package com.ziad.services;

import javax.mail.MessagingException;

import com.ziad.exceptions.InvalidCredentialsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ziad.models.Confirmator;
import com.ziad.models.Student;
import com.ziad.models.Professor;
import com.ziad.models.User;
import com.ziad.repositories.ConfirmatorRepository;
import com.ziad.repositories.StudentRepository;
import com.ziad.repositories.ProfessorRepository;
import com.ziad.repositories.UserRepository;
import com.ziad.services.interfaces.AccountManagementInterface;
import com.ziad.utilities.SendEmailService;
import com.ziad.utilities.beans.ContinueMessage;

@Service
@Primary
public class AccountManagementService implements AccountManagementInterface{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private ProfessorRepository professorRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private SendEmailService emailSend;
	
	@Autowired
	private ConfirmatorRepository confirmatorRepository;
	
	@Override
	public User getAccount() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String username = auth.getName();
		User user = userRepository.getUserByUsername(username);
		return user;
	}

	@Override
	public void changePassword(String password, String cfpassword) throws InvalidCredentialsException{
		User user = getAccount();
		if(password.equals(cfpassword)) {
			user.setPassword(encoder.encode(password));
			userRepository.save(user);
		}else {
			throw new InvalidCredentialsException("Le mot de passe est different de la confirmation");
		}
	}

	@Override
	public void changeEmail(String email) throws MessagingException {
		String name = "";
		User user = getAccount();
		if(user.isProfessor()) {
			Professor prof= professorRepository.getProfessorByUser(user);
			name = prof.getProfessor_name() + " " + prof.getProfessor_firstname();
		}else if(user.isStudent()) {
			Student student = studentRepository.getStudentByUser(user);
			name = student.getLast_name_fr() + " " +  student.getFirst_name_fr();
		}
		Confirmator confirmator = new Confirmator();
		confirmator.setUser(user);
		confirmator.setCode(Confirmator.generateRandomCode());
		confirmator.setEmail(email);
		confirmatorRepository.save(confirmator);
		
		ContinueMessage message = new ContinueMessage(email, "Veuillez confirm votre email afin de le modify", "", name, "/account/confirm?id="+confirmator.getIdConfirmator()+"&code="+confirmator.getCode());
		emailSend.sendEmail(message);
	}

	@Override
	public void confirmEmail(Long idConfirmation, String code) throws InvalidCredentialsException{
		Confirmator confirmation = confirmatorRepository.getOne(idConfirmation);
		if(code.equals(confirmation.getCode())) {
			User user = getAccount();
			if(user.isProfessor()) {
				Professor prof= professorRepository.getProfessorByUser(user);
				prof.setEmail_professor(confirmation.getEmail());
				professorRepository.save(prof);
			}else if(user.isStudent()) {
				Student student = studentRepository.getStudentByUser(user);
				student.setEmail(confirmation.getEmail());
				student.getUser().setUsername(confirmation.getEmail());
				studentRepository.save(student);
			}
		}else {
			throw new InvalidCredentialsException("La confirmation est incorrecte");
		}
		
	}
}

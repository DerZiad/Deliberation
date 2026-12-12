package com.ziad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ziad.enums.AppRole;
import com.ziad.models.AcademicYear;
import com.ziad.models.User;
import com.ziad.repositories.AcademicYearRepository;
import com.ziad.repositories.UserRepository;

@SpringBootApplication
public class DeliberationNewVersionApplication implements CommandLineRunner {

	@Autowired
	private ServerConfiguration server;

	public static String SERVER_LINK;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CountryInitializer countryInitializer;
	
	@Autowired
	private  AcademicYearRepository academicYearRepository;

	public static void main(String[] args) {
		SpringApplication.run(DeliberationNewVersionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if(academicYearRepository.findAll().size() == 0) {
			for (int i = 2010; i < 2050; i++) {
				academicYearRepository.save(new AcademicYear(i));
			}
		}
		
		
		if (userRepository.findAll().size() == 0) {
			User user = new User(server.getAdminUsername(), passwordEncoder.encode(server.getAdminPassword()), "");
			user.addRole(AppRole.ROLE_ADMIN);
			userRepository.save(user);
		}
		SERVER_LINK = server.getApiUrl();

		if (countryInitializer.isEmpty())
			countryInitializer.fillDatabase();
		System.out.println("Application URL: " + SERVER_LINK);
	}

}

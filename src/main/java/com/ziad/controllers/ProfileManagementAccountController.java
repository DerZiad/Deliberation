package com.ziad.controllers;

import javax.persistence.EntityNotFoundException;
import com.ziad.exceptions.InvalidCredentialsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.models.User;
import com.ziad.services.AccountManagementService;

@Controller
@RequestMapping("/account")
public class ProfileManagementAccountController {

	private final static String PAGE_PROFILE = "accountProfile/ManagementProfile";

	private final static String ATTRIBUTE_USER = "user";

	private final static String ATTRIBUTE_ERROR = "error";
	private final static String ATTRIBUTE_MESSAGE = "message";

	@Autowired
	private AccountManagementService accountService;

	@GetMapping("")
	public ModelAndView getProfileManagement() {
		ModelAndView model = new ModelAndView(PAGE_PROFILE);
		User user = accountService.getAccount();
		String ex = "";
		if (user.isAdministrator()) {
			ex = "../layout.jsp";
			model.addObject("extension", "");
		} else if (user.isProfessor()) {
			ex = "../professor_space/layout-prof.jsp";
		} else {
			ex = "../student/layout.jsp";
		}
		model.addObject("baseLayout", ex);
		model.addObject(ATTRIBUTE_USER, accountService.getAccount());
		return model;
	}

	@PostMapping("")
	public ModelAndView changePassword(@RequestParam("action") String action,
			@RequestParam(name = "email", required = false) String email,
			@RequestParam(name = "password", required = false) String password,
			@RequestParam(name = "cfpassword", required = false) String cfpassword) throws EntityNotFoundException {
		ModelAndView model = null;
		if (action.equals("changeemail")) {
			model = new ModelAndView(PAGE_PROFILE);
			model.addObject(ATTRIBUTE_USER, accountService.getAccount());
			User user = accountService.getAccount();
			String ex = "";
			if (user.isAdministrator()) {
				ex = "../layout.jsp";
				model.addObject("extension", "");
			} else if (user.isProfessor()) {
				ex = "../professor_space/layout-prof.jsp";
			} else {
				ex = "../student/layout.jsp";
			}
			model.addObject("baseLayout", ex);
			try {
				accountService.changePassword(password, cfpassword);
			} catch (InvalidCredentialsException e) {
				model.addObject(ATTRIBUTE_ERROR, e.getMessage());
			}
		} else if (action.equals("changepassword")) {
			model = new ModelAndView(PAGE_PROFILE);
			model.addObject(ATTRIBUTE_USER, accountService.getAccount());
			User user = accountService.getAccount();
			String ex = "";
			if (user.isAdministrator()) {
				ex = "../layout.jsp";
				model.addObject("extension", "");
			} else if (user.isProfessor()) {
				ex = "../professor_space/layout-prof.jsp";
			} else {
				ex = "../studentSpace/layout.jsp";
			}
			model.addObject("baseLayout", ex);
			try {
				accountService.changePassword(password, cfpassword);
				model.addObject(ATTRIBUTE_MESSAGE, "Your password has been changed.");
			} catch (InvalidCredentialsException e) {
				model.addObject(ATTRIBUTE_ERROR, e.getMessage());
			}
		} else {
			throw new EntityNotFoundException();
		}
		return model;

	}

	@GetMapping("/confirm")
	public ModelAndView confirmEmail(@RequestParam("code") String code, @RequestParam("id") Long id)
			throws EntityNotFoundException {
		ModelAndView model = new ModelAndView(PAGE_PROFILE);
		try {
			accountService.confirmEmail(id, code);
		} catch (InvalidCredentialsException e) {
			model.addObject(ATTRIBUTE_ERROR, e.getMessage());
		}
		return model;
	}

}

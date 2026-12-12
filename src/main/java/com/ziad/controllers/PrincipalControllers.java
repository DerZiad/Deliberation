package com.ziad.controllers;

import java.util.Collection;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ziad.enums.AppRole;
import com.ziad.exceptions.AnonymousException;

@Controller
public class PrincipalControllers {
	public static final String URL_LOGIN = "";
	
	
	
	@RequestMapping("/")
	public ModelAndView filterspaces(HttpServletRequest request) {
		ModelAndView model = null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			AnonymousException.isAnonymous(authentication);
			Collection<? extends GrantedAuthority> autorities = authentication.getAuthorities();
			for (AppRole role : AppRole.values()) {
				if (autorities.contains(new SimpleGrantedAuthority("ROLE_" + role.getRole()))) {
					model = new ModelAndView("redirect:" + role.getSpace());
				}
			}
		} catch (AnonymousException e) {
			model = new ModelAndView("home");
		}
		return model;
	}

	@GetMapping("/login")
	public ModelAndView getLoginPage(HttpServletRequest request) {
		ModelAndView model = null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			AnonymousException.isAnonymous(authentication);
			model = new ModelAndView("redirect:/");
		} catch (AnonymousException e) {
			model = new ModelAndView("login");
			String err = request.getParameter("error");
			if (err != null && err.equals("true")) {
				model.addObject("err", "The username or password is incorrect.");
			}
		}
		return model;
	}
	
	@GetMapping("/user/forgotpwd")
	public ModelAndView forgotPwd(HttpServletRequest request) {
		ModelAndView model = null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			AnonymousException.isAnonymous(authentication);
			model = new ModelAndView("redirect:/");
		} catch (AnonymousException e) {
			model = new ModelAndView("forgotpwd");
		}
		return model;
	}
	
	@PostMapping("/user/forgotpwd")
	public ModelAndView forgotPwdConfirm(@RequestParam("email")String email) {
		ModelAndView model = null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			AnonymousException.isAnonymous(authentication);
			model = new ModelAndView("redirect:/");
		} catch (AnonymousException e) {
			model = new ModelAndView("forgotpwd");
			model.addObject("info",
					"Request received. Password resets are handled by the faculty office: contact your administrator to receive a new password.");
		}
		return model;
	}
}

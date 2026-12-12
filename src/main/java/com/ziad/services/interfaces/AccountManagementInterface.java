package com.ziad.services.interfaces;

import javax.mail.MessagingException;

import com.ziad.exceptions.InvalidCredentialsException;

import com.ziad.models.User;

public interface AccountManagementInterface {

	public User getAccount();
	
	public void changeEmail(String email) throws MessagingException;
	
	public void confirmEmail(Long idConfirmation,String code) throws InvalidCredentialsException;
	
	public void changePassword(String password, String cfpassword) throws InvalidCredentialsException;

}

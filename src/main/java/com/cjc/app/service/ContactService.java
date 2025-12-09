package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Contact_Info;

public interface ContactService 
{

	Contact_Info addContact(Contact_Info c);

	Contact_Info getcontact(int cid);

	List<Contact_Info> getAllcontact();

	Contact_Info updatecontact(int cid, Contact_Info info);

	String deleteContact(int cid);


}

package com.cjc.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Contact_Info;
import com.cjc.app.repository.ContactRepository;

@Service
public class ContactService_Impl implements ContactService 
{
	@Autowired
	private ContactRepository repository;
	
	@Override
	public Contact_Info addContact(Contact_Info c) 
	{	
		Contact_Info save = repository.save(c);
		return save;
	}
	
	@Override
	public Contact_Info getcontact(int cid) 
	{
		Optional<Contact_Info> getContact = repository.findById(cid);
		Contact_Info contact_Info = getContact.get();
		return contact_Info;
	}
	
	@Override
	public List<Contact_Info> getAllcontact()
	{
		List<Contact_Info> findAll = repository.findAll();
		return findAll;
	}
	
	@Override
	public Contact_Info updatecontact(int cid, Contact_Info info)
	{
		if (repository.existsById(cid))
		{
			info.setCid(cid);
			Contact_Info updateContact = repository.save(info);
						
			return updateContact;
		}
		return null;
	}
	
	@Override
	public String deleteContact(int cid) {
		if (repository.existsById(cid))
				{
					repository.deleteById(cid);
					String msg="Record Deleted By Given CID......" + cid;
					return msg;
				}
		return "Recoed Not Found Given Id        :-    " + cid;
	}
}

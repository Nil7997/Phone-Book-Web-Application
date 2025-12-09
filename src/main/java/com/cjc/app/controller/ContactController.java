package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Contact_Info;
import com.cjc.app.service.ContactService;
import com.sun.org.apache.regexp.internal.recompile;

@RestController
public class ContactController 
{
	@Autowired
	private ContactService con;
	
	@PostMapping(value = "/contacts")
    public ResponseEntity<Contact_Info> addContact(@RequestBody Contact_Info c) 
 	{
		 	Contact_Info addContact = con.addContact(c);
		 	return new ResponseEntity<Contact_Info>(addContact,HttpStatus.CREATED);
    }
	 
	 @GetMapping(value = "/contacts/{cid}")
	 public ResponseEntity<Contact_Info> getcontact(@PathVariable int cid )
	 {
		Contact_Info getcontact = con.getcontact(cid);
		return new ResponseEntity<Contact_Info>(getcontact,HttpStatus.OK);
	 }
	 
	 @GetMapping(value = "/contacts")
	 public ResponseEntity<List<Contact_Info>> getAllcontact()
	 {
		 List<Contact_Info> contactList=con.getAllcontact();
		 return new ResponseEntity<List<Contact_Info>>(contactList,HttpStatus.OK);
	 }
	 
	 @PutMapping(value = "/contacts/{cid}")
	 public ResponseEntity<Contact_Info> updatecontact(@PathVariable int cid,@RequestBody Contact_Info info)
	 {
		 Contact_Info updatecontact = con.updatecontact(cid,info);
		 return new ResponseEntity<Contact_Info>(updatecontact,HttpStatus.ACCEPTED);
	 }
	 
	 @DeleteMapping(value = "/contacts/{cid}")
	 public ResponseEntity<String> deleteContact(@PathVariable int cid)
	 {
		 String msg =con.deleteContact(cid);
		 return new ResponseEntity<String>(msg,HttpStatus.OK);
	 }


}



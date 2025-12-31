package com.example.fileExport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fileExport.serviceInterface.UserServiceInterface;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
public class UserController {

	@Autowired
	private UserServiceInterface service;

	@GetMapping("/api/export/users/pdf")
	public ResponseEntity<byte[]> getExportUser() {
		System.out.println("controller me aa gaya -------------------++++++");
		byte[] pdfData = service.getExportUserPdf();
		
		return ResponseEntity.ok()
				.header("Content-Disposition", "attachment; filename=users.pdf").contentType(MediaType.APPLICATION_PDF)
				.body(pdfData);
	}
}

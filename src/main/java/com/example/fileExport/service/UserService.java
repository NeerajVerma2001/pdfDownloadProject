package com.example.fileExport.service;

import java.io.ByteArrayOutputStream;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fileExport.dto.Users;
import com.example.fileExport.repository.UserRepository;
import com.example.fileExport.serviceInterface.UserServiceInterface;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;

@Service
public class UserService implements UserServiceInterface {

	@Autowired
	private UserRepository repository;

//	@Override
//	public List<Users> getExportUser() {
//		List<Users> users = repository.findAll();
//		System.out.println(users);
//		System.out.println("------------------------ooio----------");
//		
//		return users;
//	}

	@Override
	public byte[] getExportUserPdf() {
		List<Users> users = repository.findAll();
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			PdfWriter writer = new PdfWriter(out);
			PdfDocument pdfDocument = new PdfDocument(writer);
			Document document = new Document(pdfDocument);

			document.add(new Paragraph("User Export Report").setBold().setFontSize(16));

			Table table = new Table(4);
			table.addCell("ID");
			table.addCell("Name");
			table.addCell("Email");
			table.addCell("City");

			for (Users user : users) {
				table.addCell(String.valueOf(user.getId()));
				table.addCell(user.getName());
				table.addCell(user.getEmail());
				table.addCell(user.getCity());
			}
			document.add(table);
			document.close();
			return out.toByteArray();

		} catch (Exception e) {
			throw new RuntimeException("PDF generation failed ", e);
		}
	}

}

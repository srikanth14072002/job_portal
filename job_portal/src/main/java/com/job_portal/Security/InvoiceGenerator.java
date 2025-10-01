package com.job_portal.Security;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

 

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;

import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.job_portal.Entity.PaidSubscription;



public class InvoiceGenerator 
{
	

public static ByteArrayInputStream generateInvoice(PaidSubscription sub, DateTimeFormatter fmt)
{
	Document doc=new Document();
	ByteArrayOutputStream out=new ByteArrayOutputStream();
	try {
		PdfWriter.getInstance(doc, out);
		doc.open();
		
		Font titeFont= FontFactory.getFont(FontFactory.HELVETICA_BOLD,16);
		
		
		Paragraph title=new Paragraph("Subscription Invoice",titeFont);
		title.setAlignment(Element.ALIGN_CENTER);
		doc.add(title);
		doc.add(new Paragraph(" Amount"));
		
		PdfPTable table=new PdfPTable(2);
		table.setWidthPercentage(80);
		table.setSpacingBefore(20);
		table.addCell("Subscription ID");
		table.addCell(sub.getId().toString());
		
		table.addCell("Recruiter Id");
		table.addCell(sub.getRecruiterId().toString());
		
		table.addCell("Employee ID");
		table.addCell(sub.getEmployeeId().toString());
		
		table.addCell("Plan Id");
		table.addCell(sub.getPlanId().toString());
		
		table.addCell("Amount");
		table.addCell(sub.getAmount().toString());
		table.addCell("currency");
		table.addCell(sub.getCurrency().toString());
		
		table.addCell("Payment Status");
		table.addCell(sub.getPaymentStatus().toString());
		
//		DateTimeFormat fmt=DateTimeFormat.ofPattern("dd/mm/yyyy");
		
		table.addCell("Start Date");
		
		table.addCell(sub.getStartDate().format(DateTimeFormatter.ISO_DATE));
		
		
		table.addCell("End Date");
		table.addCell(sub.getEndDate().format(DateTimeFormatter.ISO_DATE));
		
		
		doc.add(table);
		doc.close();
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		
	}
	return  new ByteArrayInputStream(out.toByteArray());
}
}

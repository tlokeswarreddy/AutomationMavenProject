package com.creatio.application.test;

import com.creatio.framework.utilities.PdfUtil;

public class ReadPdf {

	public static void main(String[] args) {
		String pdfText=PdfUtil.getText("sample.pdf");
		
		System.out.println(pdfText);

	}

}

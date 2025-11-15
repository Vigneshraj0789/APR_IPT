package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	private static FileInputStream fileInputstream;
	private static Properties property;
	
	private static void setUpProperty() throws IOException {
	File file = new File("C:\\Users\\Admin\\eclipse-workspace\\APRIPT\\src\\main\\resources\\TestData.properties"); 
	try {
		fileInputstream = new FileInputStream(file);
		property = new Properties();
		property.load(fileInputstream);
		
	} catch (FileNotFoundException e) {
		
		Assert.fail("ERROR : OCCURE DURING FILE LOADING");
	}catch (Exception e) {
		Assert.fail("ERROR : OCCURE DURING FILE READING");	
	}
	}
	public static String getDataProperty(String value) throws IOException {
		setUpProperty();
		String data = property.getProperty(value);
		return data;
	}

	public static void main(String[] args) throws IOException {
		
	System.out.println(getDataProperty("browser"));
	}
}

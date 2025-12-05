package com.Jupiter.ecom.GenericUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public String getProperty(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./ConfigDat/jupiter.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	}
}

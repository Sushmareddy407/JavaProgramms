package com.propertiesfile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;


public class PropertiesfilePractice {
public static void main(String[] args) throws Exception {

	File f = new File("./dbconfig.properties");
	if(!f.exists())
		//f.delete();
	System.out.println(f.createNewFile());
	
	
	Properties prop = new Properties();
//	prop.setProperty("url", "localhost");
//	prop.setProperty("username", "sushmareddy");
//	prop.setProperty("password", "shiv@123");
//	prop.setProperty("name", "lakshitha");
//	
	
	
	
	FileOutputStream fos = new FileOutputStream(f);
	
	prop.store(fos, "");

	
	//data read from properties file
	
//	
FileInputStream fis = new FileInputStream(f);
	
	prop.load(fis);
	//Set<String> keys =prop.stringPropertyNames();
	Set<Object> key = prop.keySet();
	System.out.println(key);
	
	Collection<Object> values=prop.values();
	System.out.println(values);
	
	System.out.println(prop.getProperty("username"));
	System.out.println(prop.getProperty("machinename","lenova"));
	System.out.println(prop.getProperty("url","192.90.88"));
	
	System.out.println(prop);
	
	for(Object c:prop.keySet())
		System.out.println(c +"......."+prop.getProperty((String) c));
	
	Set<Entry<Object,Object>> data=prop.entrySet();
	for(Entry<Object,Object> entry:data)
		System.out.println(entry.getKey()+".."+entry.getValue());
//	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}

package com.filehandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class FilePractice {

	public static void main(String[] args) throws IOException {
//	File file =new File("C:\\Users\\Sushma\\Testfiles\\file.txt");
//	//file.createNewFile();
//	System.out.println(file.createNewFile());
//	System.out.println(file.isHidden());
//	System.out.println(file.canWrite());
//file.setWritable(true);
//System.out.println(file.canWrite());

//File file1 =new File("./resume.txt");
//if(file1.exists())
//	file1.delete();
//	System.out.println(file1.createNewFile());




//File file1 =new File("./Resources/");
//if(file1.exists())
//	file1.delete();
//	System.out.println(file1.mkdir());
		
//	 
//		File file1 =new File("./Resources/folderfile");
//			file1.delete();
//			System.out.println(file1.mkdirs());
		
//		
//		File file1 =new File("./Resources/test");
//		if(file1.exists())
//			file1.delete();
//			System.out.println(file1.mkdir());
			
			
//			File file1 =new File("C:\\Users\\Sushma\\Testfiles");
//			System.out.println(Arrays.toString(file1.list()));
//			System.out.println(Arrays.toString(file1.listFiles()));
		
//		File file =new File("C:\\Users\\Sushma\\Testfiles\\file.txt");
//		System.out.println(file.getName());
//		System.out.println(file.getAbsolutePath());
//		System.out.println(file.getParent());
//		
//		File f=new File(file.getParent() +  "/resume.docx");
//		f.createNewFile();
//		
//		System.out.println(new Date(f.lastModified()));
//		
//		
//		System.out.println(f.isDirectory());
//		System.out.println(f.isFile());
//			
		
//		File f= new File("./Sample.txt");
//		if(!f.exists())
//			System.out.println(f.createNewFile());
		//f.delete();
		
		//Reading
//		1.fileinputstream
//		2.Scanner
//		3.filereader
//		4.bufferedreader
		
//		FileInputStream fis = new FileInputStream(f);
		//System.out.println(fis.read());//gives 72..ascii code of H
		
		//System.out.println((char)(fis.read()));
		
		
//		int asciiCode;
//		while((asciiCode=fis.read()) !=-1) {
//			System.out.print((char)asciiCode);
//		}
//		
		
//		int asciiCode;
//		String text ="";
//		while((asciiCode=fis.read()) !=-1) {
//			text+=String.valueOf((char)asciiCode);
//			System.out.print((char)asciiCode);
//		}
//		System.out.println();
//		System.out.println(text);
//		
//		fis.close();
		
		
		
		
		//Scanner
		
		
//		File f= new File("./Sample.txt");
//		if(!f.exists())
//			System.out.println(f.createNewFile());
//		
//		FileInputStream fis = new FileInputStream(f);
//		
//		Scanner sc=new Scanner(f);
//		//Scanner sc1= new Scanner(fis);
//		
//		String text ="";
//		while(sc.hasNext()) {
//			text+=sc.nextLine()+"\n";
//		//System.out.println(sc.nextLine());
//		}
//		System.out.println(text);
//		
//		sc.close();
		
		
		
		//FileReader
		
//		File f= new File("./Sample.txt");
//		if(!f.exists())
//			System.out.println(f.createNewFile());	
//		
//		FileReader fr = new FileReader(f);
//	//System.out.println(fr.read());
//		int asciiCode;
//		
//		while((asciiCode=fr.read())!=-1) {
//		
//		System.out.print((char)asciiCode);
//		
//		
//		}
		
		
		
//		//BufferedReader
//		File f= new File("./Sample.txt");
//		if(!f.exists())
//			System.out.println(f.createNewFile());	
//		FileReader fr = new FileReader(f);
//		FileInputStream fis=new FileInputStream(f);
//		InputStreamReader isr=new InputStreamReader(fis);
//		BufferedReader br = new BufferedReader(fr);
//		
//		int asciiCode;
//		
//		while((asciiCode=br.read())!=-1) {
//		
//		System.out.print((char)asciiCode);
//		
//		String line ="";
//		String text="";
//		while((line=br.readLine())!=null) {
//			text+=line +"\n";
//		//System.out.println(line);
//		
//		}
//		
//		System.out.println(text);
//		
//		
//		br.close();
//		
//		
//		isr.close();
//		
//		
		
		
		
		
		
		
		
//		writing data into text files
//		----------------------------------
		
		
//		1.FileOutputStream
//		2.FileReader
//		3.BufferedReader

//		
//		File f= new File("./SampleWrite.txt");
//		if(f.exists())
//			f.delete();
//		System.out.println(f.createNewFile());
//		
//		FileOutputStream fos = new FileOutputStream(f);
//		String s= "hello world";
//		for(char ch :s.toCharArray())
//			fos.write(ch);
//		fos.write(72);
//		
//		fos.close();
		
		
		
		//filewriter
		
		
//		File f= new File("./SampleWrite.txt");
//		if(f.exists())
//			f.delete();
//		System.out.println(f.createNewFile());
//		
//		FileWriter fw = new FileWriter(f);
//		String s= "hello world    sushma   ";
////		for(char ch :s.toCharArray())
////			fw.write(ch);
////		fw.write(72);
//		fw.write(s);
//		
//		fw.close();
		
		
		
		
		
		//BufferedWriter
		
//		
//		File f= new File("./SampleWrite.txt");
//		if(f.exists())
//			f.delete();
//		System.out.println(f.createNewFile());
//		BufferedWriter bw=new BufferedWriter(new FileWriter(f));
//		String s= "Sushma";
//		bw.write(s);
//		bw.close();
		
		
		//append data to the existing data
//		
		File f= new File("./SampleWrite.txt");
		if(!f.exists())
			System.out.println(f.createNewFile());
		FileInputStream fis = new FileInputStream(f);
//		

////		fis.read();
////		System.out.println(fis.read());
////		System.out.println((char)fis.read());
//		
		int asciicode;
	String text="";
		

		while((asciicode=fis.read())!=-1) {
			text+=String.valueOf((char)asciicode);
			//System.out.print((char)asciicode);
			
		}
		System.out.println(text );
//		
String text1="sushma....";
	FileOutputStream fos = new FileOutputStream(f,true);
		for(char ch :text1.toCharArray())
			fos.write(ch);
//		
//		
		fis.close();
		fos.close();
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		
//        File f = new File("./SampleWrite.txt");
//
//        // If file doesn't exist, create a new one
//        if (!f.exists()) {
//            System.out.println(f.createNewFile());
//        }
//
//        // Read the existing content from the file (if any)
//        FileInputStream fis = new FileInputStream(f);
//        int asciicode;
//        String text = "";
//
//        // Read the existing content byte by byte
//        while ((asciicode = fis.read()) != -1) {
//            text += (char) asciicode;
//        }
//
//        // Print existing content
//        System.out.println("Existing content:");
//        System.out.println(text);
//
//        // Prepare the new text to append
//        String text1 = "will crack this interview ....";
//
//        // Open the FileOutputStream in append mode (true flag)
//        FileOutputStream fos = new FileOutputStream(f, true);
//
//        // Append the new content to the file
//        for (char ch : text1.toCharArray()) {
//            fos.write(ch);
//        }
//
//        // Close both streams
//        fos.close();
//        fis.close();
//
//        System.out.println("New content appended successfully.");
		}

}

package com.dec5;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			FileReader fr=new FileReader("vartak.txt");
			
			int ch;
			
			try {
				while((ch=fr.read())!=-1) {
					System.out.println((char)ch);
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}

	}

}

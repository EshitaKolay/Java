package com.dec5;

import java.io.File;
import java.io.IOException;

public class FileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			File f= new File("vartak.txt");
			if(f.createNewFile()) {//it is a boolean method -createNewFile
				System.out.println("File is created!");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

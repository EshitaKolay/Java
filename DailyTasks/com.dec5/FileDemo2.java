package com.dec5;

import java.io.FileWriter;

public class FileDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileWriter fw;
		try {
			fw = new FileWriter("vartak.txt");
			fw.write("Hello All");
			fw.write("Good Afternoon");
			fw.close();
			System.out.println("Data written sucessfully");
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}

package Filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) throws IOException {

		FileReader reader=new FileReader("D:\\FLM2ndJuneWS\\examples\\Sri\\srikanth.txt");
		BufferedReader br=new BufferedReader(reader);
		
		while(br.readLine()!=null) {
			 
			System.out.println(br.readLine());
		}
		
	}

}

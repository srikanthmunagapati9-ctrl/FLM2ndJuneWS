package Filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile2 {

	public static void main(String[] args) throws IOException {
		 
		FileWriter write=new FileWriter("D:\\FLM2ndJuneWS\\examples\\sample.txt",true);
		write.write("It is second file writing");
		write.close();
	}

}

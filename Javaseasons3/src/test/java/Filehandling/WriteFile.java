package Filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) throws IOException {
		 
		FileWriter write=new FileWriter("D:\\FLM2ndJuneWS\\examples\\sample.txt");
		write.write("It is file writing");
		write.close();
	}

}

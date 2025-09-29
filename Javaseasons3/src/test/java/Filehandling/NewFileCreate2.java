package Filehandling;

import java.io.File;
import java.io.IOException;

public class NewFileCreate2 {

	public static void main(String[] args) throws IOException {
		
		File file=new File("D:\\FLM2ndJuneWS\\examples\\sample.txt");
		System.out.println(file.createNewFile());
	}

}

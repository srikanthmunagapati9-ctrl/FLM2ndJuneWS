package Filehandling;

import java.io.File;
import java.io.IOException;

public class NewFolderCreate {

	public static void main(String[] args) throws IOException {
		
		File folder=new File("D:\\FLM2ndJuneWS\\examples\\Sri");
		System.out.println(folder.mkdir());
		File file=new File("D:\\FLM2ndJuneWS\\examples\\Sri\\srikanth.txt");
		System.out.println(file.createNewFile());
	}

}

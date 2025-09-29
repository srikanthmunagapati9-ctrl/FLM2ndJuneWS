package Filehandling;

import java.io.File;
import java.io.IOException;

public class NewFileCreate {

	public static void main(String[] args) throws IOException {
		
		File file=new File("sample.txt");
		System.out.println(file.createNewFile());
	}

}

package Filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWrite {

	public static void main(String[] args) throws IOException {

		FileInputStream fis=new FileInputStream("D:\\FLM2ndJuneWS\\examples\\EXCEL EXAMPLE.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet ws=wb.getSheet("Sheet1");
		
		//case-1 modifying the cell
		
		//ws.getRow(1).getCell(1).setCellValue("reyaz");
		
		//case-2 : Creating a cell in existing row
		
		//ws.getRow(1).createCell(3).setCellValue("FLM");
		
		//case-3 : Creating a row and cell in it
		
		ws.createRow(4).createCell(0).setCellValue("Passed");
		
		FileOutputStream fos=new FileOutputStream("D:\\FLM2ndJuneWS\\examples\\EXCEL EXAMPLE.xlsx");
		
		wb.write(fos);
		wb.close();
	}

}

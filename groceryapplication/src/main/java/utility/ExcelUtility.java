package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.Constant;

public class ExcelUtility {

	static FileInputStream f;//file details fetching class 
	static XSSFWorkbook wb; //get details from the workbook 
	static XSSFSheet   sh; // get details from the sheet
	public static String getStringData(int a,int b, String sheet) throws IOException  
	{
		 f=new FileInputStream(Constant.TESTDATA);//Excel sheet's path
// f=new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\groceryapplication\\src\\test\\resources\\loginexceldata.xlsx");//Excel sheet's path
		
		wb= new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);//Add variable name sheet to remove hard coding
		XSSFRow r =sh.getRow(a); // to get details from the row
		XSSFCell c = r.getCell(b); // column details
		return c.getStringCellValue();
	}
	public static String getIntegerData(int a, int b, String sheet) throws IOException 
	{
		f= new FileInputStream(Constant.TESTDATA);  // check constant class
		//f= new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\groceryapplication\\src\\test\\resources\\loginexceldata.xlsx");
		wb= new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);
		XSSFRow r=sh.getRow(a);
		XSSFCell c= r.getCell(b);
		int x=(int) c.getNumericCellValue();// double values converting to int(type casting)
		return String.valueOf(x);
		
	}
	
}

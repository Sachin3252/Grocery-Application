package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constance.Constant;

public class ExelUtility {
	static FileInputStream f;//fileinputstream-to read details from the file.
	static XSSFWorkbook wb;//XSSFWorkbook to read details from the workbook.
	static XSSFSheet sh;//XSSFSheet to read details from the sheet.
	public static String getStringData (int a,int b,String sheet) throws IOException
	{
	 f = new FileInputStream (Constant.TESTDATA);
	 wb = new XSSFWorkbook(f);
	 sh = wb.getSheet(sheet);//get sheet- is a method used to get a details from a sheet.
	 XSSFRow r = sh.getRow(a);//XSSFRow - to get details from the row.
	 XSSFCell c = r.getCell(b);//XSSFCell - to get details from the cell.
	 return c.getStringCellValue();//getStringcellvalue - used to get details from the string
	 
	}
	public static String getIntegerData (int a,int b,String sheet) throws IOException
	{
	 f = new FileInputStream (Constant.TESTDATA);
	 wb = new XSSFWorkbook(f);
	 sh =  wb.getSheet(sheet);
	 XSSFRow r = sh.getRow(a);
	 XSSFCell c = r.getCell(b);
	 int x = (int)c.getNumericCellValue();//used to get the numbers from cell.
	 //int a = (int)c for type casting.
	 return String.valueOf(x);// converting any data type into string.
	}
}

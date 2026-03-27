package DataProviders;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ProgramFromExcel 
{
//	@Test
//	public void readExcel() throws EncryptedDocumentException, IOException
//	{
//		FileInputStream fis = new FileInputStream("F:\\selenium Java\\DataForProgram.xlsx");
//		
//		Workbook wb = WorkbookFactory.create(fis);
//		
//		Sheet sh = wb.getSheet("Sheet1");
//		
//		for (int i = 0; i <= 4 ; i++) 
//		{
//			for (int j = 0; j <= 1 ; j++) 
//			{
//				int num = (int)sh.getRow(i).getCell(j).getNumericCellValue();
//				
//				if (num%2 ==0) 
//					System.out.println("Even: "+num);
//				else
//					System.out.println("odd : "+num);
//			}
//		}
//		
//	}
//}

//@Test
//public void readExcel() throws EncryptedDocumentException, IOException
//{
//	FileInputStream fis = new FileInputStream("F:\\selenium Java\\DataForProgram.xlsx");
//	
//	Workbook wb = WorkbookFactory.create(fis);
//	
//	Sheet sh = wb.getSheet("Sheet1");
//	
//	
//	for (int i = 0; i <= 4 ; i++) 
//	{
//		for (int j = 0; j <= 1 ; j++) 
//		{
//			int num = (int)sh.getRow(i).getCell(j).getNumericCellValue();
//			
//			int count = 0 ;
//
//			for (int k = 1; k <= num; k++) 
//			{
//				if (num%k == 0) 
//					count++;
//			}
//			if (count==2) 
//				System.out.println("Prime : "+num);
//			else
//				System.out.println("Not Prime : "+num);
//		}
//	}
//	
//}
@Test
public void readExcel() throws EncryptedDocumentException, IOException
{
	FileInputStream fis = new FileInputStream("F:\\selenium Java\\DataForProgram.xlsx");
	
	Workbook wb = WorkbookFactory.create(fis);
	
	Sheet sh = wb.getSheet("Sheet1");
	
	
	for (int i = 0; i <= 4 ; i++) 
	{
		for (int j = 0; j <= 1 ; j++) 
		{
			int num = (int)sh.getRow(i).getCell(j).getNumericCellValue();
			
			StringBuilder sb = new StringBuilder(num);
			
			sb.reverse();
			
			System.out.println(sb);
		}
	}
 }	
}
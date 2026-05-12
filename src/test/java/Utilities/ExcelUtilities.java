package Utilities;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {

        //Generic class which is applicable on all excel files:

	public static FileInputStream fi;
    public static FileOutputStream fo;
    public static XSSFWorkbook workbook;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;

    //1.Get row
    public static int row_count(String XlFile,String XlSheet) throws IOException
    {
            fi = new FileInputStream(XlFile);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(XlSheet);
            int rowcount=sheet.getLastRowNum();
            workbook.close();
            fi.close();
            return rowcount;        
    }
 
    //2.Get colomn
    public static int cell_count(String XlFile,String XlSheet, int rownum) throws IOException
    {
            fi = new FileInputStream(XlFile);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(XlSheet);
            row = sheet.getRow(rownum);
            int cellCount = row.getLastCellNum();
            workbook.close();
            fi.close();
            return cellCount;
    }
        
    //3.Read data
    public static String get_cell_data(String XlFile,String XlSheet, int rownum, int cellnum) throws IOException
    {
            fi = new FileInputStream(XlFile);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(XlSheet);
            row = sheet.getRow(rownum);
            cell = row.getCell(cellnum);
            String data;
            try
            {
            data = cell.toString();
            }
            catch(Exception e)
            {
                    data = " ";
            }
            return data;
    }
        
    //4.write data
    public static void set_cell_data(String XlFile,String XlSheet, int rownum, int cellnum, String data) throws IOException
    {
            fi=new FileInputStream(XlFile);
            workbook=new XSSFWorkbook(fi);
            sheet=workbook.getSheet(XlSheet);
            row=sheet.getRow(rownum);
            cell=row.createCell(cellnum);
            cell.setCellValue(data);
            fo=new FileOutputStream(XlFile);
            workbook.write(fo);                
            workbook.close();
            fi.close();
            fo.close();                        
    }
    
}
        
        
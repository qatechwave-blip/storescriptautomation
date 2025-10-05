package utils_Class;

import java.io.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class LogExportUtil {

	 public static boolean convertLogToExcel(String logPath, String excelPath) {
	        File excelFile = new File(excelPath);
	        XSSFWorkbook workbook;
	        XSSFSheet sheet;
	        int rowCount;

	        try {
	            // Load existing Excel or create new
	            if (excelFile.exists()) {
	                FileInputStream fis = new FileInputStream(excelFile);
	                workbook = new XSSFWorkbook(fis);
	                sheet = workbook.getSheet("LogData");
	                if (sheet == null) {
	                    sheet = workbook.createSheet("LogData");
	                }
	                rowCount = sheet.getLastRowNum() + 1;
	                fis.close();
	            } else {
	                workbook = new XSSFWorkbook();
	                sheet = workbook.createSheet("LogData");
	                rowCount = 0;

	                // Header
	                Row header = sheet.createRow(rowCount++);
	                header.createCell(0).setCellValue("Timestamp");
	                header.createCell(1).setCellValue("Level");
	                header.createCell(2).setCellValue("Message");
	            }

	            // Read and parse log
	            BufferedReader br = new BufferedReader(new FileReader(logPath));
	            String line;
	            while ((line = br.readLine()) != null) {
	                line = line.trim();
	                if (line.isEmpty()) continue;

	                // Expected format: TIMESTAMP [LEVEL] MESSAGE
	                int levelStart = line.indexOf("[");
	                int levelEnd = line.indexOf("]");

	                if (levelStart > 0 && levelEnd > levelStart) {
	                    String timestamp = line.substring(0, levelStart).trim();
	                    String level = line.substring(levelStart + 1, levelEnd).trim();
	                    String message = line.substring(levelEnd + 1).trim();

	                    Row row = sheet.createRow(rowCount++);
	                    row.createCell(0).setCellValue(timestamp);
	                    row.createCell(1).setCellValue(level);
	                    row.createCell(2).setCellValue(message);
	                } else {
	                    System.out.println(" Skipped: " + line);
	                }
	            }

	            br.close();

	            FileOutputStream out = new FileOutputStream(excelPath);
	            workbook.write(out);
	            out.close();
	            workbook.close();

	            return true;

	        } catch (IOException e) {
	            System.err.println(" Log export failed: " + e.getMessage());
	            e.printStackTrace();
	            return false;
	        }
	    }
}

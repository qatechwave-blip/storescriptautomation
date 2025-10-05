package utils_Class;

import java.awt.Desktop;
import java.io.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.*;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReportExporterUtil {

	public static void exportTestNGHtmlReportToExcel(String htmlReportPath, String excelOutputPath) {
		try {
			File htmlFile = new File(htmlReportPath);
			if (!htmlFile.exists()) {
				System.err.println("❌ HTML Report file not found: " + htmlReportPath);
				return;
			}

			Document doc = Jsoup.parse(htmlFile, "UTF-8");
			Elements rows = doc.select("table > tbody > tr");

			if (rows.isEmpty()) {
				System.err.println("❌ No data found in HTML report.");
				return;
			}

			int passCount = 0, failCount = 0, skipCount = 0;
			for (Element row : rows) {
				Elements cols = row.select("td, th");
				if (cols.size() > 1) {
					String status = cols.get(1).text().trim().toLowerCase();
					switch (status) {
					case "pass":
						passCount++;
						break;
					case "fail":
						failCount++;
						break;
					case "skipped":
						skipCount++;
						break;
					}
				}
			}
			int totalCount = passCount + failCount + skipCount;

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("TestNG Report");

			CellStyle passStyle = workbook.createCellStyle();
			passStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
			passStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			CellStyle failStyle = workbook.createCellStyle();
			failStyle.setFillForegroundColor(IndexedColors.ROSE.getIndex());
			failStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			Row summary = sheet.createRow(0);
			summary.createCell(0).setCellValue("Total Tests");
			summary.createCell(1).setCellValue(totalCount);
			summary.createCell(2).setCellValue("Passed");
			summary.createCell(3).setCellValue(passCount);
			summary.createCell(4).setCellValue("Failed");
			summary.createCell(5).setCellValue(failCount);
			summary.createCell(6).setCellValue("Skipped");
			summary.createCell(7).setCellValue(skipCount);

			int rowNum = 2;
			for (Element row : rows) {
				Row excelRow = sheet.createRow(rowNum++);
				Elements cols = row.select("td, th");
				int colNum = 0;

				for (Element col : cols) {
					Cell cell = excelRow.createCell(colNum);
					String cellText = col.text();
					cell.setCellValue(cellText);

					if (colNum == 1) {
						if (cellText.equalsIgnoreCase("pass"))
							cell.setCellStyle(passStyle);
						else if (cellText.equalsIgnoreCase("fail"))
							cell.setCellStyle(failStyle);
					}
					colNum++;
				}
			}

			// Embed chart image
			String chartPath = "test-output/test_summary_chart.png";
			File imageFile = new File(chartPath);
			if (imageFile.exists()) {
				FileInputStream inputStream = new FileInputStream(imageFile);
				byte[] bytes = IOUtils.toByteArray(inputStream);
				int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
				inputStream.close();

				XSSFDrawing drawing = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor = new XSSFClientAnchor();
				anchor.setCol1(0);
				anchor.setRow1(rowNum + 2);
				drawing.createPicture(anchor, pictureIdx);
			} else {
				System.err.println("⚠️ Chart image not found: " + chartPath);
			}

			FileOutputStream fos = new FileOutputStream(excelOutputPath);
			workbook.write(fos);
			workbook.close();
			fos.close();

			System.out.println("✅ Excel report generated at: " + excelOutputPath);

			if (Desktop.isDesktopSupported()) {
				Desktop.getDesktop().open(new File(excelOutputPath));
				System.out.println("📂 Excel file opened.");
			}

		} catch (Exception e) {
			System.err.println("❌ Error: " + e.getMessage());
			e.printStackTrace();
		}
	}

}

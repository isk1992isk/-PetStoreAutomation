package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name = "Data")
	public static String[][] getAllData() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "/src/test/java/api/testdata/UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		int cellCount = xlutil.getCellCount("Sheet1", 1);
		
		String[][] data = new String[rowCount][cellCount];
		
		for(int i=1; i<=rowCount; i++) {
			for(int j=0; j<cellCount; j++) {
				data[i-1][j] = xlutil.getCellData("Sheet1", i, j);
			}
		}
		
		return data;
	}
	
	@DataProvider(name = "UserNames")
	public static String[] getUserNames() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 1);
		}
		
		return data;
	}
	
	@DataProvider(name = "UserIds")
	public static int[] getUserIds() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		int[] data = new int[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = Integer.parseInt(xlutil.getCellData("Sheet1", i, 0));
		}
		
		return data;
	}
	@DataProvider(name = "UserEmails")
	public static String[] getUserEmails() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 4);
		}
		
		return data;
	}
	@DataProvider(name = "UserPhones")
	public static String[] getUserPhones() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 6);
		}
		
		return data;
	}
	
	@DataProvider(name = "UserPasswords")
	public static String[] getUserPasswords() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//api/testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 5);
		}
		
		return data;
	}
	@DataProvider(name = "UserFirstNames")
	public static String[] getUserFirstNames() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//api/testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 2);
		}
		
		return data;
	}
	@DataProvider(name = "UserLastNames")
	public static String[] getUserLastNames() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//api/testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		String[] data = new String[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = xlutil.getCellData("Sheet1", i, 3);
		}
		
		return data;
	}
	@DataProvider(name = "UserStatuses")
	public static int[] getUserStatuses() throws IOException {
		XLUtilitiy xlutil = new XLUtilitiy(System.getProperty("user.dir") + "//api/testdata//UserData.xlsx");
		int rowCount = xlutil.getRowCount("Sheet1");
		
		int[] data = new int[rowCount];
		
		for(int i=1; i<=rowCount; i++) {
			data[i-1] = Integer.parseInt(xlutil.getCellData("Sheet1", i, 7));
		}
		
		return data;
	}

}

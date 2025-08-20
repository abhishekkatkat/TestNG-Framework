package TestCases;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class JosnDDTTestCase {

	@DataProvider (name = "json_parsing")
	public String[] jsonreader() throws IOException, ParseException {
		
		JSONParser jsonparser = new JSONParser();
		
		FileReader reader = new FileReader("C:\\Users\\AK\\eclipse-workspace\\TestNG\\src\\TestData\\Testdata.json");
		Object obj  = jsonparser.parse(reader);
		
		JSONObject jsonobject = (JSONObject) obj;
		JSONArray array = (JSONArray) jsonobject.get("userlogins");
		String arr[] = new String [array.size()];
		for (int i = 0; i<array.size(); i++) {
			
			
			JSONObject users  = (JSONObject) array.get(i);
			String username = (String) users.get("username");
			String password = (String) users.get("password");
			
			arr[i] = username +","+password;
			
		}
		return arr;
		}
	
	@Test (dataProvider = "json_parsing")
	public void reader (String data) {
		
		String user [] = data.split(",");
		System.out.println("User name from json file is  = "+user[0]);
		System.out.println("User password from json file is = "+user[1]);
		
		
		
	}
		
}

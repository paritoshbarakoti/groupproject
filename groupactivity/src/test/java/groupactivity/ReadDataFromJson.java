package groupactivity;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import com.google.gson.JsonParser;

public class ReadDataFromJson {
@Test

public void readData() throws FileNotFoundException, IOException, ParseException {
	JSONParser parser= new JSONParser();
	Object obj = parser.parse(new FileReader("C:\\Users\\22nik\\git\\gitPractice\\groupactivity\\configAppData\\CommmonData.json"));
	JSONObject jobj = (JSONObject)obj;
	System.out.println(jobj.get("browser"));
}
}

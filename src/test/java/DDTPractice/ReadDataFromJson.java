package DDTPractice;


	
	

	import java.io.FileReader;

	import org.json.simple.JSONObject;
	import org.json.simple.parser.JSONParser;


	public class ReadDataFromJson {

		public static void main(String[] args) throws Throwable {
			JSONParser parser=new JSONParser();
			Object obj=parser.parse(new FileReader("C:\\Users\\Administrator\\OneDrive\\Documents\\CommonData.json"));
			//Convert Java Object Into Json Object Using Downcasting
			JSONObject map=(JSONObject)obj;
			//get the values from json file key
			System.out.println(map.get("url"));
			System.out.println(map.get("browser"));
			System.out.println(map.get("username"));
			System.out.println(map.get("password"));
			System.out.println(map.get("timeOut").toString());
			
			
		}

	}



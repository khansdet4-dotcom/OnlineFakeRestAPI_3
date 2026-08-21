package utils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataProviders {

	@DataProvider(name ="jsonDataProvider")
	public Object[][] jsonDataProvider() throws StreamReadException, DatabindException, IOException {
		
	String filePath =".\\testdata\\product.json";
	ObjectMapper objectMapper = new ObjectMapper();
	
	List<Map<String,String>> dataList = objectMapper.readValue(new File(filePath),
			new TypeReference<List<Map<String,String>>>(){});
	Object[][]dataArray = new Object[dataList.size()][];
	
	for(int i=0;i<dataList.size();i++) {
		dataArray[i]= new Object[] {dataList.get(i)};
				
		}
	return dataArray;
	}
}

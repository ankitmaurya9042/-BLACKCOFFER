package com.bc.init;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.bc.userinfo.pojo.UserInfoPojo;

@ComponentScan(basePackages = "com.bc.*")
@SpringBootApplication
public class BlackcofferApplication {
	
//	public  void saveCsvDataFromFile() {
//		List<UserInfoPojo> fetchedData = new ArrayList<>();
//		try (InputStream is = getClass().getClassLoader().getResourceAsStream("Data.csv")) {
//			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
//			CSVParser csvParser = CSVFormat.DEFAULT.parse(reader);
//			
//			//System.out.println(csvParser.toString());
//			//fetchedData = parseCsvDataAndSaveToDatabase(csvParser);
//		} catch (IOException e) {
//			e.printStackTrace();
//		
//	}
//
//}

	public static void main(String[] args) {
		SpringApplication.run(BlackcofferApplication.class, args);
		
//		BlackcofferApplication b = new BlackcofferApplication();
//		b.saveCsvDataFromFile();
//		
}
}
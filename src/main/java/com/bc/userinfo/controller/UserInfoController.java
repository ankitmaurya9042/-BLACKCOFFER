package com.bc.userinfo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bc.sidebar.pojo.SidebarPojo;
import com.bc.userinfo.pojo.UserInfoPojo;
import com.bc.userinfo.service.intf.UserInfoIntf;

@RestController
public class UserInfoController {

	@Autowired
	private UserInfoIntf userInfoIntf;

	// Save CSV data in databases
	@CrossOrigin(origins = "*")
	@PostMapping("/saveData")
	public ResponseEntity<List<UserInfoPojo>> saveAllCsvData() {
		List<UserInfoPojo> getAllData = this.userInfoIntf.saveCsvDataFromFile();
		return new ResponseEntity<>(getAllData, HttpStatus.OK);
	}

	// Retrieve CSV data from the database based on sidebar filter data
	@CrossOrigin(origins = "*")
	@PostMapping("/getCsvDataFromDb")
	public ResponseEntity<List<UserInfoPojo>> getAllCsvDataFromDb(@RequestBody SidebarPojo sidebarFilterDataRecive) {
		List<UserInfoPojo> getAllData = this.userInfoIntf.getAllCsvDataFromDb(sidebarFilterDataRecive);
		return new ResponseEntity<>(getAllData, HttpStatus.OK);
	}

	// Retrieve intensity data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getIntensity")
	public ResponseEntity<List<String>> getIntensityData() {
		List<String> getAllDataOfIntensity = new ArrayList<>();
		getAllDataOfIntensity = this.userInfoIntf.getIntensityDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve likelihood data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getLikelihood")
	public ResponseEntity<List<String>> getLikelihoodData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getLikelihoodDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve sector data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getSector")
	public ResponseEntity<List<String>> getSectorData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getSectorDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve source data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getSource")
	public ResponseEntity<List<String>> getSourceData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getSourceDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve relevance data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getRelevance")
	public ResponseEntity<List<String>> getRelevanceData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getRelevanceDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve end_year data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getYear")
	public ResponseEntity<List<String>> getYearData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getYearDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve country data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getCountry")
	public ResponseEntity<List<String>> getCountryData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getCountryDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve SWOT data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getSwot")
	public ResponseEntity<List<String>> getSwotData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getSwotDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve PEST data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getPest")
	public ResponseEntity<List<String>> getPestData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getPestDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve topic data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getTopics")
	public ResponseEntity<List<String>> getTopicsData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getTopicsDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve region data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getRegion")
	public ResponseEntity<List<String>> getRegionData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getRegionDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve city data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getCity")
	public ResponseEntity<List<String>> getCityData() {
		List<String> getAllDataOfIntensity = this.userInfoIntf.getCityDataFromDb();
		return new ResponseEntity<>(getAllDataOfIntensity, HttpStatus.OK);
	}

	// Retrieve count by intensity from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByIntensity")
	public ResponseEntity<Map<String, Integer>> getCountByIntensity() {
		Map<String, Integer> getAllCountByIntensity = this.userInfoIntf.getCountByIntensityFromDb();
		return new ResponseEntity<>(getAllCountByIntensity, HttpStatus.OK);
	}

	// Retrieve count by likelihood from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByLikelihood")
	public ResponseEntity<Map<String, Integer>> getCountByLikelihood() {
		Map<String, Integer> getAllCountByLikelihood = this.userInfoIntf.getCountByLikelihoodFromDb();
		return new ResponseEntity<>(getAllCountByLikelihood, HttpStatus.OK);
	}

	// Retrieve count by sector from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countBySector")
	public ResponseEntity<Map<String, Integer>> getCountBySector() {
		Map<String, Integer> getAllCountBySector = this.userInfoIntf.getCountBySectorFromDb();
		return new ResponseEntity<>(getAllCountBySector, HttpStatus.OK);
	}

	// Retrieve count by source from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countBySource")
	public ResponseEntity<Map<String, Integer>> getCountBySource() {
		Map<String, Integer> getAllCountBySource = this.userInfoIntf.getCountBySourceFromDb();
		return new ResponseEntity<>(getAllCountBySource, HttpStatus.OK);
	}

	// Retrieve count by relevance from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByRelevance")
	public ResponseEntity<Map<String, Integer>> getCountByRelevance() {
		Map<String, Integer> getAllCountByRelevance = this.userInfoIntf.getCountByRelevanceFromDb();
		return new ResponseEntity<>(getAllCountByRelevance, HttpStatus.OK);
	}

	// Retrieve count by end_year from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByEnd_year")
	public ResponseEntity<Map<String, Integer>> getCountByEnd_year() {
		Map<String, Integer> getAllCountByEnd_year = this.userInfoIntf.getCountByEnd_yearFromDb();
		return new ResponseEntity<>(getAllCountByEnd_year, HttpStatus.OK);
	}

	// Retrieve count by country from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByCountry")
	public ResponseEntity<Map<String, Integer>> getCountByCountry() {
		Map<String, Integer> getAllCountByCountry = this.userInfoIntf.getCountByCountryFromDb();
		return new ResponseEntity<>(getAllCountByCountry, HttpStatus.OK);
	}

	// Retrieve count by SWOT from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countBySwot")
	public ResponseEntity<Map<String, Integer>> getCountBySwot() {
		Map<String, Integer> getAllCountBySwot = this.userInfoIntf.getCountBySwotFromDb();
		return new ResponseEntity<>(getAllCountBySwot, HttpStatus.OK);
	}

	// Retrieve count by PEST from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByPestle")
	public ResponseEntity<Map<String, Integer>> getCountByPestle() {
		Map<String, Integer> getAllCountByPestle = this.userInfoIntf.getCountByPestleFromDb();
		return new ResponseEntity<>(getAllCountByPestle, HttpStatus.OK);
	}

	// Retrieve count by topic from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByTopic")
	public ResponseEntity<Map<String, Integer>> getCountByTopic() {
		Map<String, Integer> getAllCountByTopic = this.userInfoIntf.getCountByTopicsFromDb();
		return new ResponseEntity<>(getAllCountByTopic, HttpStatus.OK);
	}

	// Retrieve count by region from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByRegion")
	public ResponseEntity<Map<String, Integer>> getCountByRegion() {
		Map<String, Integer> getAllCounttByRegion = this.userInfoIntf.getCountByRegionFromDb();
		return new ResponseEntity<>(getAllCounttByRegion, HttpStatus.OK);
	}

	// Retrieve count by city from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countByCity")
	public ResponseEntity<Map<String, Integer>> getCountByCity() {
		Map<String, Integer> getAllCountByCity = this.userInfoIntf.getCountByCityFromDb();
		return new ResponseEntity<>(getAllCountByCity, HttpStatus.OK);
	}

	// Retrieve gas-related data from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/getOnlyGas")
	public ResponseEntity<Map<String, Integer>> getAllGas() {
		Map<String, Integer> getAllGas = this.userInfoIntf.getAllGasFromDb();
		return new ResponseEntity<>(getAllGas, HttpStatus.OK);
	}

	// Retrieve countries producing gas from the database
	@CrossOrigin(origins = "*")
	@GetMapping("/countriesProducingGas")
	public ResponseEntity<List<String>> getCountriesProducingGas() {
		List<String> getCountriesProducingGas = this.userInfoIntf.getCountriesProducingGasFromDb();
		return new ResponseEntity<>(getCountriesProducingGas, HttpStatus.OK);
	}
}

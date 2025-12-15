package com.bc.userinfo.service.intf;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestBody;

import com.bc.sidebar.pojo.SidebarPojo;
import com.bc.userinfo.pojo.UserInfoPojo;

public interface UserInfoIntf {

	public List<UserInfoPojo> saveCsvDataFromFile();

	public List<UserInfoPojo> getAllCsvDataFromDb(SidebarPojo sidebarFilterDataRecive);

	public List<String> getIntensityDataFromDb();

	public List<String> getLikelihoodDataFromDb();

	public List<String> getSectorDataFromDb();

	public List<String> getSourceDataFromDb();

	public List<String> getRelevanceDataFromDb();

	public List<String> getYearDataFromDb();

	public List<String> getCountryDataFromDb();

	public List<String> getSwotDataFromDb();

	public List<String> getPestDataFromDb();

	public List<String> getTopicsDataFromDb();

	public List<String> getRegionDataFromDb();

	public List<String> getCityDataFromDb();

// filtering for count
	public Map<String, Integer> getCountByIntensityFromDb();

	public Map<String, Integer> getCountByLikelihoodFromDb();

	public Map<String, Integer> getCountBySectorFromDb();

	public Map<String, Integer> getCountBySourceFromDb();

	public Map<String, Integer> getCountByRelevanceFromDb();

	public Map<String, Integer> getCountByEnd_yearFromDb();

	public Map<String, Integer> getCountByCountryFromDb();

	public Map<String, Integer> getCountBySwotFromDb();

	public Map<String, Integer> getCountByPestleFromDb();

	public Map<String, Integer> getCountByTopicsFromDb();

	public Map<String, Integer> getCountByRegionFromDb();

	public Map<String, Integer> getCountByCityFromDb();

//get only gas
	public Map<String, Integer> getAllGasFromDb();
	
// which country producing gas 
	public List<String> getCountriesProducingGasFromDb();

	

}

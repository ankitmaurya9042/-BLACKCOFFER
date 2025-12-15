package com.bc.userinfo.dao.service.intf;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestBody;

import com.bc.sidebar.pojo.SidebarPojo;
import com.bc.userinfo.dao.model.UserInfoEntity;
import com.bc.userinfo.pojo.UserInfoPojo;

public interface UserInfoDaoIntf {

	// Save CSV data into the database
	boolean saveCsvDataInDb(UserInfoEntity userInfoEntity);

	// Retrieve CSV data from the database based on sidebar filter data
	List<UserInfoEntity> getAllCsvDataFromDao(SidebarPojo sidebarFilterDataRecive);

	// Retrieve a list of distinct intensity values from the database
	List<String> getAllIntensityDataFromDao();

	// Retrieve a list of distinct likelihood values from the database
	List<String> getAllLikelihoodDataFromDao();

	// Retrieve a list of distinct sector values from the database
	List<String> getAllSectorDataFromDao();

	// Retrieve a list of distinct source values from the database
	List<String> getAllSourceDataFromDao();

	// Retrieve a list of distinct relevance values from the database
	List<String> getAllRelevanceDataFromDao();

	// Retrieve a list of distinct end year values from the database
	List<String> getAllYearDataFromDao();

	// Retrieve a list of distinct country values from the database
	List<String> getAllCountryDataFromDao();

	// Retrieve a list of distinct SWOT values from the database
	List<String> getAllSwotDataFromDao();

	// Retrieve a list of distinct PESTLE values from the database
	List<String> getAllPestDataFromDao();

	// Retrieve a list of distinct topic values from the database
	List<String> getAllTopicsDataFromDao();

	// Retrieve a list of distinct region values from the database
	List<String> getAllRegionDataFromDao();

	// Retrieve a list of distinct city values from the database
	List<String> getAllCityDataFromDao();

	// Retrieve a map of intensity counts from the database
	Map<String, Integer> getAllCountByIntensityDataFromDao();

	// Retrieve a map of likelihood counts from the database
	Map<String, Integer> getAllCountByLikelihoodDataFromDao();

	// Retrieve a map of sector counts from the database
	Map<String, Integer> getAllCountBySectorDataFromDao();

	// Retrieve a map of source counts from the database
	Map<String, Integer> getAllCountBySourceDataFromDao();

	// Retrieve a map of relevance counts from the database
	Map<String, Integer> getAllCountByRelevanceDataFromDao();

	// Retrieve a map of end year counts from the database
	Map<String, Integer> getAllCountByEnd_yearDataFromDao();

	// Retrieve a map of country counts from the database
	Map<String, Integer> getAllCountByCountryDataFromDao();

	// Retrieve a map of SWOT counts from the database
	Map<String, Integer> getAllCountBySwotDataFromDao();

	// Retrieve a map of PESTLE counts from the database
	Map<String, Integer> getAllCountByPestleDataFromDao();

	// Retrieve a map of topic counts from the database
	Map<String, Integer> getAllCountByTopicsDataFromDao();

	// Retrieve a map of region counts from the database
	Map<String, Integer> getAllCountByRegionDataFromDao();

	// Retrieve a map of city counts from the database
	Map<String, Integer> getAllCountByCityDataFromDao();

	// Retrieve a map of gas topic counts from the database
	Map<String, Integer> getAllGasDataFromDao();

	// Retrieve a list of countries producing gas from the database
	List<String> getCountriesProducingGasDataFromDao();

}

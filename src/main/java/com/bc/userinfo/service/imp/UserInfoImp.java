package com.bc.userinfo.service.imp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bc.sidebar.pojo.SidebarPojo;
import com.bc.userinfo.dao.model.UserInfoEntity;
import com.bc.userinfo.dao.service.intf.UserInfoDaoIntf;
import com.bc.userinfo.pojo.UserInfoPojo;
import com.bc.userinfo.service.intf.UserInfoIntf;

@Service
public class UserInfoImp implements UserInfoIntf {

	@Autowired
	private UserInfoDaoIntf userInfoDaoIntf;

	@Override
	public List<UserInfoPojo> saveCsvDataFromFile() {
		List<UserInfoPojo> fetchedData = new ArrayList<>();
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("Data.csv")) {
			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			CSVParser csvParser = CSVFormat.DEFAULT.parse(reader);
			fetchedData = parseCsvDataAndSaveToDatabase(csvParser);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return fetchedData;
	}

	// Parses CSV data and saves it to the database
	private List<UserInfoPojo> parseCsvDataAndSaveToDatabase(CSVParser csvParser) {
		List<UserInfoPojo> fetchedData = new ArrayList<>();
		boolean isFirstLine = true;

		for (CSVRecord data : csvParser) {
			if (isFirstLine) {
				// Skip the first line (header line)
				isFirstLine = false;
				continue;
			}
			try {
				UserInfoPojo userInfoPojo = createUserInfoPojo(data);
				fetchedData.add(userInfoPojo);

				UserInfoEntity userInfoEntity = convertToUserInfoEntity(userInfoPojo);
				saveUserInfoEntityToDatabase(userInfoEntity);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return fetchedData;
	}

	// Creates a UserInfoPojo object from CSV data
	private UserInfoPojo createUserInfoPojo(CSVRecord data) {
		UserInfoPojo userInfoPojo = new UserInfoPojo();
		try {
			userInfoPojo.setEnd_year(data.get(0));
			userInfoPojo.setCitylng(data.get(1));
			userInfoPojo.setCitylat(data.get(2));
			userInfoPojo.setIntensity(data.get(3));
			userInfoPojo.setSector(data.get(4));
			userInfoPojo.setTopic(data.get(5));
			userInfoPojo.setInsight(data.get(6));
			userInfoPojo.setSwot(data.get(7));
			userInfoPojo.setUrl(data.get(8));
			userInfoPojo.setRegion(data.get(9));
			userInfoPojo.setStart_year(data.get(10));
			userInfoPojo.setImpact(data.get(11));
			userInfoPojo.setAdded(data.get(12));
			userInfoPojo.setPublished(data.get(13));
			userInfoPojo.setCity(data.get(14));
			userInfoPojo.setCountry(data.get(15));
			userInfoPojo.setRelevance(data.get(16));
			userInfoPojo.setPestle(data.get(17));
			userInfoPojo.setSource(data.get(18));
			userInfoPojo.setTitle(data.get(19));
			userInfoPojo.setLikelihood(data.get(20));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userInfoPojo;
	}

	// Converts UserInfoPojo to UserInfoEntity
	private UserInfoEntity convertToUserInfoEntity(UserInfoPojo userInfoPojo) {
		UserInfoEntity userInfoEntity = new UserInfoEntity();
		try {
			userInfoEntity.setEnd_year(userInfoPojo.getEnd_year());
			userInfoEntity.setCitylng(userInfoPojo.getCitylng());
			userInfoEntity.setCitylat(userInfoPojo.getCitylat());
			userInfoEntity.setIntensity(userInfoPojo.getIntensity());
			userInfoEntity.setSector(userInfoPojo.getSector());
			userInfoEntity.setTopic(userInfoPojo.getTopic());
			userInfoEntity.setInsight(userInfoPojo.getInsight());
			userInfoEntity.setSwot(userInfoPojo.getSwot());
			userInfoEntity.setUrl(userInfoPojo.getUrl());
			userInfoEntity.setRegion(userInfoPojo.getRegion());
			userInfoEntity.setStart_year(userInfoPojo.getStart_year());
			userInfoEntity.setImpact(userInfoPojo.getImpact());
			userInfoEntity.setAdded(userInfoPojo.getAdded());
			userInfoEntity.setPublished(userInfoPojo.getPublished());
			userInfoEntity.setCity(userInfoPojo.getCity());
			userInfoEntity.setCountry(userInfoPojo.getCountry());
			userInfoEntity.setRelevance(userInfoPojo.getRelevance());
			userInfoEntity.setPestle(userInfoPojo.getPestle());
			userInfoEntity.setSource(userInfoPojo.getSource());
			userInfoEntity.setTitle(userInfoPojo.getTitle());
			userInfoEntity.setLikelihood(userInfoPojo.getLikelihood());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return userInfoEntity;

	}

	// Saves UserInfoEntity to the database
	private void saveUserInfoEntityToDatabase(UserInfoEntity userInfoEntity) {
		try {
			userInfoDaoIntf.saveCsvDataInDb(userInfoEntity);
		} catch (Exception e) {

		}
	}

	@Override
	public List<UserInfoPojo> getAllCsvDataFromDb(SidebarPojo sidebarFilterDataRecive) {
		// Create a list to hold UserInfoPojo objects
		final List<UserInfoPojo> userInfoPojoList = new ArrayList<>();

		// Retrieve data from the DAO using the provided sidebar filter data
		final List<UserInfoEntity> userInfoEntityList = this.userInfoDaoIntf
				.getAllCsvDataFromDao(sidebarFilterDataRecive);

		// Iterate over the retrieved UserInfoEntity list and convert to UserInfoPojo
		for (final UserInfoEntity userInfoEntity : userInfoEntityList) {
			// Create a UserInfoPojo object for each UserInfoEntity
			final UserInfoPojo userInfoPojo = new UserInfoPojo();
			userInfoPojo.setId(userInfoEntity.getId());
			userInfoPojo.setEnd_year(userInfoEntity.getEnd_year());
			userInfoPojo.setCitylng(userInfoEntity.getCitylng());
			userInfoPojo.setCitylat(userInfoEntity.getCitylat());
			userInfoPojo.setIntensity(userInfoEntity.getIntensity());
			userInfoPojo.setSector(userInfoEntity.getSector());
			userInfoPojo.setTopic(userInfoEntity.getTopic());
			userInfoPojo.setInsight(userInfoEntity.getInsight());
			userInfoPojo.setSwot(userInfoEntity.getSwot());
			userInfoPojo.setUrl(userInfoEntity.getUrl());
			userInfoPojo.setRegion(userInfoEntity.getRegion());
			userInfoPojo.setStart_year(userInfoEntity.getStart_year());
			userInfoPojo.setImpact(userInfoEntity.getImpact());
			userInfoPojo.setAdded(userInfoEntity.getAdded());
			userInfoPojo.setPublished(userInfoEntity.getPublished());
			userInfoPojo.setCity(userInfoEntity.getCity());
			userInfoPojo.setCountry(userInfoEntity.getCountry());
			userInfoPojo.setRelevance(userInfoEntity.getRelevance());
			userInfoPojo.setPestle(userInfoEntity.getPestle());
			userInfoPojo.setSource(userInfoEntity.getSource());
			userInfoPojo.setTitle(userInfoEntity.getTitle());
			userInfoPojo.setLikelihood(userInfoEntity.getLikelihood());

			// Add the UserInfoPojo to the list
			userInfoPojoList.add(userInfoPojo);
		}

		// Return the list of UserInfoPojo objects
		return userInfoPojoList;
	}

	@Override
	public List<String> getIntensityDataFromDb() {
		// Directly return the intensity data from the DAO
		return this.userInfoDaoIntf.getAllIntensityDataFromDao();
	}

	@Override
	public List<String> getLikelihoodDataFromDb() {
		// Directly return the likelihood data from the DAO
		return this.userInfoDaoIntf.getAllLikelihoodDataFromDao();
	}

	@Override
	public List<String> getSectorDataFromDb() {
		// Directly return the sector data from the DAO
		return this.userInfoDaoIntf.getAllSectorDataFromDao();
	}

	@Override
	public List<String> getSourceDataFromDb() {
		// Directly return the source data from the DAO
		return this.userInfoDaoIntf.getAllSourceDataFromDao();
	}

	@Override
	public List<String> getRelevanceDataFromDb() {
		// Directly return the relevance data from the DAO
		return this.userInfoDaoIntf.getAllRelevanceDataFromDao();
	}

	@Override
	public List<String> getYearDataFromDb() {
		// Directly return the year data from the DAO
		return this.userInfoDaoIntf.getAllYearDataFromDao();
	}

	@Override
	public List<String> getCountryDataFromDb() {
		// Directly return the country data from the DAO
		return this.userInfoDaoIntf.getAllCountryDataFromDao();
	}

	@Override
	public List<String> getSwotDataFromDb() {
		// Directly return the SWOT data from the DAO
		return this.userInfoDaoIntf.getAllSwotDataFromDao();
	}

	@Override
	public List<String> getPestDataFromDb() {
		// Directly return the PEST data from the DAO
		return this.userInfoDaoIntf.getAllPestDataFromDao();
	}

	@Override
	public List<String> getTopicsDataFromDb() {
		// Directly return the topics data from the DAO
		return this.userInfoDaoIntf.getAllTopicsDataFromDao();
	}

	@Override
	public List<String> getRegionDataFromDb() {
		// Directly return the region data from the DAO
		return this.userInfoDaoIntf.getAllRegionDataFromDao();
	}

	@Override
	public List<String> getCityDataFromDb() {
		// Directly return the city data from the DAO
		return this.userInfoDaoIntf.getAllCityDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByIntensityFromDb() {
		// Retrieve count data based on intensity from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByIntensityDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByLikelihoodFromDb() {
		// Retrieve count data based on likelihood from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByLikelihoodDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountBySectorFromDb() {
		// Retrieve count data based on sector from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountBySectorDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountBySourceFromDb() {
		// Retrieve count data based on source from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountBySourceDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByRelevanceFromDb() {
		// Retrieve count data based on relevance from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByRelevanceDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByEnd_yearFromDb() {
		// Retrieve count data based on end year from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByEnd_yearDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByCountryFromDb() {
		// Retrieve count data based on country from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByCountryDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountBySwotFromDb() {
		// Retrieve count data based on SWOT analysis from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountBySwotDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByPestleFromDb() {
		// Retrieve count data based on PESTLE analysis from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByPestleDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByTopicsFromDb() {
		// Retrieve count data based on topics from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByTopicsDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByRegionFromDb() {
		// Retrieve count data based on region from the database using the DAO
		// interface.
		return this.userInfoDaoIntf.getAllCountByRegionDataFromDao();
	}

	@Override
	public Map<String, Integer> getCountByCityFromDb() {
		// Retrieve count data based on city from the database using the DAO interface.
		return this.userInfoDaoIntf.getAllCountByCityDataFromDao();
	}

////get only gas 	
	@Override
	public Map<String, Integer> getAllGasFromDb() {
		// TODO Auto-generated method stub
		return this.userInfoDaoIntf.getAllGasDataFromDao();
	}

// which country producing gas 	
	@Override
	public List<String> getCountriesProducingGasFromDb() {
		// TODO Auto-generated method stub
		return this.userInfoDaoIntf.getCountriesProducingGasDataFromDao();
	}

}

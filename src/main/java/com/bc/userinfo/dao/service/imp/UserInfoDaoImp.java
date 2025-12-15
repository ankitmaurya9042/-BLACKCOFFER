package com.bc.userinfo.dao.service.imp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bc.sidebar.pojo.SidebarPojo;
import com.bc.userinfo.dao.model.UserInfoEntity;
import com.bc.userinfo.dao.service.intf.UserInfoDaoIntf;

@Repository
public class UserInfoDaoImp implements UserInfoDaoIntf {

	// Injecting the Hibernate SessionFactory for database interaction
	@Autowired
	private SessionFactory sessionFactory;

	// Method to save user information into the database
	@Override
	public boolean saveCsvDataInDb(UserInfoEntity userInfoEntity) {
		// Initializing status as false, indicating unsuccessful save
		boolean status = false;
		try (Session session = sessionFactory.openSession()) {
			// Opening a new Hibernate session within a try-with-resources block

			// Saving the provided user information entity into the database
			session.save(userInfoEntity);

			// Flushing changes to the database, ensuring synchronization
			session.flush();

			// Setting status to true, indicating successful save
			status = true;
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		} // End of try-catch block

		// Returning the status of the save operation
		return status;
	}

	@Override
	public List<UserInfoEntity> getAllCsvDataFromDao(SidebarPojo sidebarFilterDataRecive) {
		// Method to retrieve user information based on sidebar filter data

		// Initialize a list to store the retrieved user information entities
		List<UserInfoEntity> userInfoDaoEntityList = new ArrayList();
		try (Session session = this.sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder cb = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type UserInfoEntity
			CriteriaQuery<UserInfoEntity> criteriaQuery = cb.createQuery(UserInfoEntity.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);
			
			// Select the root entity
			//criteriaQuery.select(root);

			// Build the list of predicates based on sidebar filter data
			List<Predicate> predicateList = buildPredicateList(sidebarFilterDataRecive, cb, root);

			// Apply the predicates to the criteria query
			criteriaQuery.where(predicateList.toArray(new Predicate[0]));

			// Create and execute the query
			Query<UserInfoEntity> query = session.createQuery(criteriaQuery);

			// Retrieve the list of user information entities
			userInfoDaoEntityList = query.getResultList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of retrieved user information entities
		return userInfoDaoEntityList;
	}

	private List<Predicate> buildPredicateList(SidebarPojo sidebarFilterDataRecive, CriteriaBuilder cb,
			Root<UserInfoEntity> root) {
		// Method to build a list of predicates based on the sidebar filter data

		// Initialize a list to store the predicates
		List<Predicate> predicateList = new ArrayList<>();

		// Add predicates based on the provided filter data

		if (sidebarFilterDataRecive.getIntensity() != null && !sidebarFilterDataRecive.getIntensity().isEmpty()) {
			// Add a predicate to match the 'intensity' property
			predicateList.add(cb.equal(root.get("intensity"), sidebarFilterDataRecive.getIntensity()));
		}

		if (sidebarFilterDataRecive.getLikelihood() != null && !sidebarFilterDataRecive.getLikelihood().isEmpty()) {
			// Add a predicate to match the 'likelihood' property
			predicateList.add(cb.equal(root.get("likelihood"), sidebarFilterDataRecive.getLikelihood()));
		}

		if (sidebarFilterDataRecive.getSector() != null && !sidebarFilterDataRecive.getSector().isEmpty()) {
			// Add a predicate to match the 'sector' property
			predicateList.add(cb.equal(root.get("sector"), sidebarFilterDataRecive.getSector()));
		}

		if (sidebarFilterDataRecive.getSource() != null && !sidebarFilterDataRecive.getSource().isEmpty()) {
			// Add a predicate to match the 'source' property
			predicateList.add(cb.equal(root.get("source"), sidebarFilterDataRecive.getSource()));
		}

		if (sidebarFilterDataRecive.getRelevance() != null && !sidebarFilterDataRecive.getRelevance().isEmpty()) {
			// Add a predicate to match the 'relevance' property
			predicateList.add(cb.equal(root.get("relevance"), sidebarFilterDataRecive.getRelevance()));
		}

		if (sidebarFilterDataRecive.getEnd_year() != null && !sidebarFilterDataRecive.getEnd_year().isEmpty()) {
			// Add a predicate to match the 'end_year' property
			predicateList.add(cb.equal(root.get("end_year"), sidebarFilterDataRecive.getEnd_year()));
		}

		if (sidebarFilterDataRecive.getCountry() != null && !sidebarFilterDataRecive.getCountry().isEmpty()) {
			// Add a predicate to match the 'country' property
			predicateList.add(cb.equal(root.get("country"), sidebarFilterDataRecive.getCountry()));
		}

		if (sidebarFilterDataRecive.getSwot() != null && !sidebarFilterDataRecive.getSwot().isEmpty()) {
			// Add a predicate to match the 'swot' property
			predicateList.add(cb.equal(root.get("swot"), sidebarFilterDataRecive.getSwot()));
		}

		if (sidebarFilterDataRecive.getPestle() != null && !sidebarFilterDataRecive.getPestle().isEmpty()) {
			// Add a predicate to match the 'pestle' property
			predicateList.add(cb.equal(root.get("pestle"), sidebarFilterDataRecive.getPestle()));
		}

		if (sidebarFilterDataRecive.getTopic() != null && !sidebarFilterDataRecive.getTopic().isEmpty()) {
			// Add a predicate to match the 'topic' property
			predicateList.add(cb.equal(root.get("topic"), sidebarFilterDataRecive.getTopic()));
		}

		if (sidebarFilterDataRecive.getRegion() != null && !sidebarFilterDataRecive.getRegion().isEmpty()) {
			// Add a predicate to match the 'region' property
			predicateList.add(cb.equal(root.get("region"), sidebarFilterDataRecive.getRegion()));
		}

		if (sidebarFilterDataRecive.getCity() != null && !sidebarFilterDataRecive.getCity().isEmpty()) {
			// Add a predicate to match the 'city' property
			predicateList.add(cb.equal(root.get("city"), sidebarFilterDataRecive.getCity()));
		}

		// Return the list of predicates
		return predicateList;
	}

	@Override
	public List<String> getAllIntensityDataFromDao() {
		// Method to retrieve all distinct 'intensity' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'intensity' attribute and apply distinct
			criteriaQuery.select(root.get("intensity")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(o -> o.toString()).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'intensity' values as Strings
		return result;
	}

	@Override
	public List<String> getAllLikelihoodDataFromDao() {
		// Method to retrieve all distinct 'likelihood' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'likelihood' attribute and apply distinct
			criteriaQuery.select(root.get("likelihood")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(o -> o.toString()).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'likelihood' values as Strings
		return result;
	}

	@Override
	public List<String> getAllSectorDataFromDao() {
		// Method to retrieve all distinct 'sector' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'sector' attribute and apply distinct
			criteriaQuery.select(root.get("sector")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(o -> o.toString()).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'sector' values as Strings
		return result;
	}

	@Override
	public List<String> getAllSourceDataFromDao() {
		// Method to retrieve all distinct 'source' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'source' attribute and apply distinct
			criteriaQuery.select(root.get("source")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(o -> o.toString()).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'source' values as Strings
		return result;
	}

	@Override
	public List<String> getAllRelevanceDataFromDao() {
		// Method to retrieve all distinct 'relevance' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'relevance' attribute and apply distinct
			criteriaQuery.select(root.get("relevance")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'relevance' values as Strings
		return result;
	}

	@Override
	public List<String> getAllYearDataFromDao() {
		// Method to retrieve all distinct 'end_year' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'end_year' attribute and apply distinct
			criteriaQuery.select(root.get("end_year")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'end_year' values as Strings
		return result;
	}

	@Override
	public List<String> getAllCountryDataFromDao() {
		// Method to retrieve all distinct 'country' values from the database

		try (Session session = sessionFactory.openSession()) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'country' attribute and apply distinct
			criteriaQuery.select(root.get("country")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			List<String> result = userInfoEntityList.stream().map(Object::toString).toList();

			return result;
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}

		// Return an empty list in case of exception
		return Collections.emptyList();
	}

	@Override
	public List<String> getAllSwotDataFromDao() {
		// Method to retrieve all distinct 'swot' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'swot' attribute and apply distinct
			criteriaQuery.select(root.get("swot")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'swot' values as Strings
		return result;
	}

	@Override
	public List<String> getAllPestDataFromDao() {
		// Method to retrieve all distinct 'pestle' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'pestle' attribute and apply distinct
			criteriaQuery.select(root.get("pestle")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'pestle' values as Strings
		return result;
	}

	@Override
	public List<String> getAllTopicsDataFromDao() {
		// Method to retrieve all distinct 'topic' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'topic' attribute and apply distinct
			criteriaQuery.select(root.get("topic")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'topic' values as Strings
		return result;
	}

	@Override
	public List<String> getAllRegionDataFromDao() {
		// Method to retrieve all distinct 'region' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'region' attribute and apply distinct
			criteriaQuery.select(root.get("region")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'region' values as Strings
		return result;
	}

	@Override
	public List<String> getAllCityDataFromDao() {
		// Method to retrieve all distinct 'city' values from the database

		List<String> result = new ArrayList<>();
		try (Session session = sessionFactory.openSession();) {
			// Open a new Hibernate session within a try-with-resources block

			// Get the CriteriaBuilder for creating criteria queries
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			// Create a CriteriaQuery of type Object (for a single attribute result)
			CriteriaQuery<Object> criteriaQuery = criteriaBuilder.createQuery(Object.class);

			// Define the root entity (UserInfoEntity) for the query
			Root<UserInfoEntity> root = criteriaQuery.from(UserInfoEntity.class);

			// Select the 'city' attribute and apply distinct
			criteriaQuery.select(root.get("city")).distinct(true);

			// Execute the query and retrieve a list of Object results
			List<Object> userInfoEntityList = session.createQuery(criteriaQuery).getResultList();

			// Convert the Object results to a List of Strings
			result = userInfoEntityList.stream().map(Object::toString).toList();

			// Close the session to release resources
			session.close();
		} catch (Exception e) {
			// Catching any exceptions that might occur during database interaction
			e.printStackTrace();
		}
		// Return the list of distinct 'city' values as Strings
		return result;
	}

	@Override
	public Map<String, Integer> getAllCountByIntensityDataFromDao() {
		// Method to retrieve a map of intensity counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold intensity and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'intensity' and its count
		query.multiselect(root.get("intensity"), cb.count(root));

		// Group the results by 'intensity'
		query.groupBy(root.get("intensity"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> intensityCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String intensity = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the intensity and count to the map, if not null or empty
			if (intensity != null && !intensity.isEmpty()) {
				intensityCountMap.put(intensity, count);
			}
		}

		// Check if intensityCountMap is not empty before returning
		if (!intensityCountMap.isEmpty()) {
			return intensityCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountByLikelihoodDataFromDao() {
		// Method to retrieve a map of likelihood counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold likelihood and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'likelihood' and its count
		query.multiselect(root.get("likelihood"), cb.count(root));

		// Group the results by 'likelihood'
		query.groupBy(root.get("likelihood"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> likelihoodCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String likelihood = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the likelihood and count to the map, if not null or empty
			if (likelihood != null && !likelihood.isEmpty()) {
				likelihoodCountMap.put(likelihood, count);
			}
		}

		// Check if likelihoodCountMap is not empty before returning
		if (!likelihoodCountMap.isEmpty()) {
			return likelihoodCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountBySectorDataFromDao() {
		// Method to retrieve a map of sector counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold sector and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'sector' and its count
		query.multiselect(root.get("sector"), cb.count(root));

		// Group the results by 'sector'
		query.groupBy(root.get("sector"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> sectorCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String sector = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the sector and count to the map, if not null or empty
			if (sector != null && !sector.isEmpty()) {
				sectorCountMap.put(sector, count);
			}
		}

		// Check if sectorCountMap is not empty before returning
		if (!sectorCountMap.isEmpty()) {
			return sectorCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountBySourceDataFromDao() {
		// Method to retrieve a map of source counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold source and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'source' and its count
		query.multiselect(root.get("source"), cb.count(root));

		// Group the results by 'source'
		query.groupBy(root.get("source"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> sourceCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String source = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the source and count to the map, if not null or empty
			if (source != null && !source.isEmpty()) {
				sourceCountMap.put(source, count);
			}
		}

		// Check if sourceCountMap is not empty before returning
		if (!sourceCountMap.isEmpty()) {
			return sourceCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountByRelevanceDataFromDao() {
		// Method to retrieve a map of relevance counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold relevance and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'relevance' and its count
		query.multiselect(root.get("relevance"), cb.count(root));

		// Group the results by 'relevance'
		query.groupBy(root.get("relevance"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> relevanceCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String relevance = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the relevance and count to the map, if not null or empty
			if (relevance != null && !relevance.isEmpty()) {
				relevanceCountMap.put(relevance, count);
			}
		}

		// Check if relevanceCountMap is not empty before returning
		if (!relevanceCountMap.isEmpty()) {
			return relevanceCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountByEnd_yearDataFromDao() {
		// Method to retrieve a map of end year counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold end year and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'end_year' and its count
		query.multiselect(root.get("end_year"), cb.count(root));

		// Group the results by 'end_year'
		query.groupBy(root.get("end_year"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> end_yearCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String end_year = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the end year and count to the map, if not null or empty
			if (end_year != null && !end_year.isEmpty()) {
				end_yearCountMap.put(end_year, count);
			}
		}

		// Check if end_yearCountMap is not empty before returning
		if (!end_yearCountMap.isEmpty()) {
			return end_yearCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountByCountryDataFromDao() {
		// Method to retrieve a map of country counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold country and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'country' and its count
		query.multiselect(root.get("country"), cb.count(root));

		// Group the results by 'country'
		query.groupBy(root.get("country"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> resultsData = session.createQuery(query).getResultList();

		final Map<String, Integer> countryCountMap = new HashMap<>();

		for (final Object[] object : resultsData) {
			// Extract data from the Object[] result
			final String country = (String) object[0];
			final int count = Integer.parseInt(object[1].toString());

			// Add the country and count to the map, if not null or empty
			if (country != null && !country.isEmpty()) {
				countryCountMap.put(country, count);
			}
		}

		// Check if countryCountMap is not empty before returning
		if (!countryCountMap.isEmpty()) {
			return countryCountMap;
		} else {
			// Return an empty map or handle the empty case according to your needs
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllCountBySwotDataFromDao() {
		// Open a session to interact with the database
		try (final Session session = this.sessionFactory.openSession()) {

			// Create a CriteriaBuilder for building queries
			final CriteriaBuilder cb = session.getCriteriaBuilder();

			// Construct a CriteriaQuery for the data
			final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
			final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

			// Define the projection and grouping
			query.multiselect(root.get("swot"), cb.count(root));
			query.groupBy(root.get("swot"));

			// Execute the query and store the results
			final List<Object[]> resultsData = session.createQuery(query).getResultList();

			// Process the results and populate the swotCountMap
			final Map<String, Integer> swotCountMap = new HashMap<>();

			for (final Object[] object : resultsData) {
				final String swot = (String) object[0];
				final int count = Integer.parseInt(object[1].toString());
				if (swot != null && !swot.isEmpty()) {
					swotCountMap.put(swot, count);
				}
			}

			// Check if swotCountMap is not empty before returning
			if (!swotCountMap.isEmpty()) {
				return swotCountMap;
			} else {
				// Return an empty map or handle the empty case accordingly
				return new HashMap<>();
			}
		} catch (Exception e) {
			// Handle exceptions or log errors as needed
			e.printStackTrace();
			return new HashMap<>();
		} // The session will be automatically closed when exiting the try-with-resources
			// block
	}

	@Override
	public Map<String, Integer> getAllCountByPestleDataFromDao() {
		// Open a session to interact with the database
		try (final Session session = this.sessionFactory.openSession()) {

			// Create a CriteriaBuilder for building queries
			final CriteriaBuilder cb = session.getCriteriaBuilder();

			// Construct a CriteriaQuery for the data
			final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
			final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

			// Define the projection and grouping
			query.multiselect(root.get("pestle"), cb.count(root));
			query.groupBy(root.get("pestle"));

			// Execute the query and store the results
			final List<Object[]> resultsData = session.createQuery(query).getResultList();

			// Process the results and populate the pestleCountMap
			final Map<String, Integer> pestleCountMap = new HashMap<>();

			for (final Object[] object : resultsData) {
				final String pestle = (String) object[0];
				final int count = Integer.parseInt(object[1].toString());
				if (pestle != null && !pestle.isEmpty()) {
					pestleCountMap.put(pestle, count);
				}
			}

			// Check if pestleCountMap is not empty before returning
			if (!pestleCountMap.isEmpty()) {
				return pestleCountMap;
			} else {
				// Return an empty map or handle the empty case accordingly
				return new HashMap<>();
			}
		} catch (Exception e) {
			// Handle exceptions or log errors as needed
			e.printStackTrace();
			return new HashMap<>();
		}
		// The session will be automatically closed when exiting the try-with-resources
		// block
	}

	@Override
	public Map<String, Integer> getAllCountByTopicsDataFromDao() {
		// Open a session
		try (final Session session = this.sessionFactory.openSession()) {

			// Create a CriteriaBuilder
			final CriteriaBuilder cb = session.getCriteriaBuilder();

			// Construct a CriteriaQuery for the data
			final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
			final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

			// Define the projection and grouping
			query.multiselect(root.get("topic"), cb.count(root));
			query.groupBy(root.get("topic"));

			// Execute the query and store the results
			final List<Object[]> resultsData = session.createQuery(query).getResultList();

			// Process the results and populate the topicCountMap
			final Map<String, Integer> topicCountMap = new HashMap<>();

			for (final Object[] object : resultsData) {
				final String topic = (String) object[0];
				final int count = Integer.parseInt(object[1].toString());
				if (topic != null && !topic.isEmpty()) {
					topicCountMap.put(topic, count);
				}
			}

			// Check if topicCountMap is not empty before returning
			if (!topicCountMap.isEmpty()) {
				return topicCountMap;
			} else {
				// Return an empty map or handle the empty case according
				return new HashMap<>();
			}
		} catch (Exception e) {
			// Handle exceptions or log errors as needed
			e.printStackTrace();
			return new HashMap<>();
		}
		// The session will be automatically closed when exiting the try-with-resources
		// block
	}

	@Override
	public Map<String, Integer> getAllCountByRegionDataFromDao() {
		// Open a session
		try (final Session session = this.sessionFactory.openSession()) {

			// Create a CriteriaBuilder
			final CriteriaBuilder cb = session.getCriteriaBuilder();

			// Construct a CriteriaQuery for the data
			final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
			final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

			// Define the projection and grouping
			query.multiselect(root.get("region"), cb.count(root));
			query.groupBy(root.get("region"));

			// Execute the query and store the results
			final List<Object[]> resultsData = session.createQuery(query).getResultList();

			// Process the results and populate the regionCountMap
			final Map<String, Integer> regionCountMap = new HashMap<>();

			for (final Object[] object : resultsData) {
				final String region = (String) object[0];
				final int count = Integer.parseInt(object[1].toString());
				if (region != null && !region.isEmpty()) {
					regionCountMap.put(region, count);
				}
			}

			// Check if regionCountMap is not empty before returning
			if (!regionCountMap.isEmpty()) {
				return regionCountMap;
			} else {
				// Return an empty map or handle the empty case according
				return new HashMap<>();
			}
		} catch (Exception e) {
			// Handle exceptions or log errors as needed
			e.printStackTrace();
			return new HashMap<>();
		}
		// The session will be automatically closed when exiting the try-with-resources
		// block
	}

	@Override
	public Map<String, Integer> getAllCountByCityDataFromDao() {
		try (final Session session = this.sessionFactory.openSession()) {

			final CriteriaBuilder cb = session.getCriteriaBuilder();
			final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
			final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

			query.multiselect(root.get("city"), cb.count(root));
			query.groupBy(root.get("city"));

			final List<Object[]> resultsData = session.createQuery(query).getResultList();

			final Map<String, Integer> cityCountMap = new HashMap<>();

			for (final Object[] object : resultsData) {
				final String city = (String) object[0];
				final int count = Integer.parseInt(object[1].toString());
				if (city != null && !city.isEmpty()) {
					cityCountMap.put(city, count);
				}
			}

			// Check if cityCountMap is not empty before returning
			if (!cityCountMap.isEmpty()) {
				return cityCountMap;
			} else {
				// Return an empty map or handle the empty case according
				return new HashMap<>();
			}
		} catch (Exception e) {
			// Handle exceptions or log errors as needed
			e.printStackTrace();
			return new HashMap<>();
		}
	}

	@Override
	public Map<String, Integer> getAllGasDataFromDao() {
		// Method to retrieve a map of gas topic counts from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type Object[] to hold topic and count data
		final CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select 'topic' and its count
		query.multiselect(root.get("topic"), cb.count(root));

		// Apply a WHERE condition to select only rows with topic "gas"
		query.where(cb.equal(root.get("topic"), "gas"));

		// Group the results by 'topic'
		query.groupBy(root.get("topic"));

		// Execute the query and retrieve a list of Object[] results
		final List<Object[]> results = session.createQuery(query).getResultList();

		final Map<String, Integer> topicGasCountMap = new HashMap<>();
		for (final Object[] result : results) {
			// Extract data from the Object[] result
			final String topicGas = (String) result[0];
			final Long count = (Long) result[1];

			// Put the topic and its count in the map
			topicGasCountMap.put(topicGas, count.intValue());
		}

		// Close the session
		session.close();

		return topicGasCountMap;
	}

	@Override
	public List<String> getCountriesProducingGasDataFromDao() {
		// Method to retrieve a list of countries producing gas from the database

		final Session session = this.sessionFactory.openSession();
		final CriteriaBuilder cb = session.getCriteriaBuilder();

		// Create a CriteriaQuery of type String to hold country data
		final CriteriaQuery<String> query = cb.createQuery(String.class);
		final Root<UserInfoEntity> root = query.from(UserInfoEntity.class);

		// Select distinct 'country' where 'topic' is "gas"
		query.select(root.get("country")).distinct(true);
		query.where(cb.equal(root.get("topic"), "gas"));

		// Execute the query and retrieve a list of country names
		final List<String> countries = session.createQuery(query).getResultList();

		// Close the session
		session.close();

		// Return the list of countries or an empty list if null
		return countries != null ? countries : new ArrayList<>();
	}

}

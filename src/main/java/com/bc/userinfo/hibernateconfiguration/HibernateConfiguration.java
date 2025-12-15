
package com.bc.userinfo.hibernateconfiguration;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

@Configuration
public class HibernateConfiguration {

	private static final String TRUE = "true";

	// Injecting values from properties file using Spring's Value annotation
	@Value("${db.driverClassName}")
	private String driverClassName;

	@Value("${db.url}")
	private String url;

	@Value("${db.username}")
	private String userName;

	@Value("${db.password}")
	private String password;

	@Value("${db.dialect}")
	private String dialect;

	@Value("${db.showSQL}")
	private String showSQL;

	@Value("${db.ddl-auto}")
	private String ddlAuto;

	// Configure the data source using DriverManagerDataSource
	@Bean
	public DataSource initDataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName(driverClassName);
		dataSource.setUrl(url);
		dataSource.setUsername(userName);
		dataSource.setPassword(password);
		return dataSource;
	}

	// Configure the Hibernate SessionFactory
	@Bean
	public LocalSessionFactoryBean createSessionFactoryBean(DataSource dataSource) {
		LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
		sessionFactory.setDataSource(dataSource);
		sessionFactory.setPackagesToScan("com.bc.**.model");
		sessionFactory.setHibernateProperties(this.hibernateProperties());
		return sessionFactory;
	}

	// Configure Hibernate properties
	private Properties hibernateProperties() {
		Properties properties = new Properties();

		// Allow update outside transaction
		properties.setProperty("hibernate.allow_update_outside_transaction", TRUE);

		// Set dynamic properties from injected values
		properties.setProperty("hibernate.dialect", this.dialect);
		properties.setProperty("hibernate.show_sql", this.showSQL);

		// Configure table creation behavior based on ddl-auto property
		properties.setProperty("hibernate.hbm2ddl.auto", ddlAuto);

		return properties;
	}
}

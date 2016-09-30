package com.demshin.medpro.configuration;

import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.annotation.PersistenceExceptionTranslationPostProcessor;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.google.appengine.api.utils.SystemProperty;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
@EnableTransactionManagement
@ComponentScan("com.demshin.medpro")
public class MySQLconfiguration {

	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory()
	        throws ClassNotFoundException {
	      LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
	      em.setDataSource(dataSource());
	      em.setPackagesToScan(new String[] { "com.demshin.medpro" });
	      
	 em.setPersistenceProviderClass(HibernatePersistenceProvider.class);
	      JpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
	      em.setJpaVendorAdapter(vendorAdapter);
	      em.setJpaProperties(additionalProperties());
	      return em;
	   }
	
	
	@Bean(destroyMethod = "close")
	public DataSource dataSource() throws ClassNotFoundException {
	    HikariConfig hikariConfig = new HikariConfig();

		if (SystemProperty.environment.value() == SystemProperty.Environment.Value.Production) {
			// Load the class that provides the new "jdbc:google:mysql://"
			// prefix.
			hikariConfig.setDriverClassName("com.mysql.jdbc.GoogleDriver");
			hikariConfig.setJdbcUrl(
			        "jdbc:google:mysql://testm-144904:europe-west1:medpro-test:medpro");
			hikariConfig.setUsername("daf1daf45h");
			hikariConfig.setPassword("7q7=nfy!#qyecf");
		} else {
			// Local MySQL instance to use during development.
			hikariConfig.setDriverClassName("com.mysql.jdbc.Driver");
			hikariConfig.setJdbcUrl("jdbc:mysql://192.168.56.101:3306/test");
			hikariConfig.setUsername("medprouser");
			hikariConfig.setPassword("medprouser");
		}


	    hikariConfig.setMaximumPoolSize(5);
	    hikariConfig.setMaxLifetime(30000);
	    hikariConfig.setIdleTimeout(30000);
	    hikariConfig.setConnectionTestQuery("SELECT 1");
	    hikariConfig.setPoolName("springHikariCP");

	    hikariConfig.addDataSourceProperty("dataSource.cachePrepStmts", "true");
	    hikariConfig.addDataSourceProperty("dataSource.prepStmtCacheSize", "250");
	    hikariConfig.addDataSourceProperty("dataSource.prepStmtCacheSqlLimit", "2048");
	    hikariConfig.addDataSourceProperty("dataSource.useServerPrepStmts", "true");
	    HikariDataSource dataSource = new HikariDataSource(hikariConfig);
	    return dataSource;
	}

	 
	 @Bean
	   public PlatformTransactionManager transactionManager(EntityManagerFactory emf){
	      JpaTransactionManager transactionManager = new JpaTransactionManager();
	      transactionManager.setEntityManagerFactory(emf);
	      return transactionManager;
	   }
	 
	 @Bean
	   public PersistenceExceptionTranslationPostProcessor exceptionTranslation(){
	      return new PersistenceExceptionTranslationPostProcessor();
	   }
	 
	   Properties additionalProperties() {
	      Properties properties = new Properties();
	      properties.setProperty("hibernate.hbm2ddl.auto", "update");
		properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL5InnoDBDialect");
	      properties.setProperty("hibernate.archive.autodetection", "class");
	      properties.setProperty("hibernate.show_sql", "true");
	      return properties;
	   }
	
}

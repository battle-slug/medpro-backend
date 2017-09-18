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

		String jdbcString = System.getProperty("JDBC_CONNECTION_STRING");
		String jdbcUser = System.getProperty("JDBC_USER");
		String jdbcPassword = System.getProperty("JDBC_PASSWORD");

		hikariConfig.setDriverClassName("com.mysql.jdbc.Driver");
		hikariConfig.setJdbcUrl(jdbcString);



		hikariConfig.setUsername(jdbcUser);
		hikariConfig.setPassword(jdbcPassword);

	    hikariConfig.setMaximumPoolSize(5);
	    hikariConfig.setMaxLifetime(30000);
	    hikariConfig.setIdleTimeout(30000);
	    hikariConfig.setConnectionTestQuery("SELECT 1");
	    hikariConfig.setPoolName("springHikariCP");

		hikariConfig.addDataSourceProperty("dataSource.characterEncoding", "utf8");
		hikariConfig.addDataSourceProperty("dataSource.useUnicode", "true");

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
//		properties.setProperty("hibernate.hbm2ddl.auto", "update");
		properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL5InnoDBDialect");
	      properties.setProperty("hibernate.archive.autodetection", "class");
	      properties.setProperty("hibernate.show_sql", "false");
	      return properties;
	   }
	
}

package com.nt;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;

import com.mchange.v2.c3p0.ComboPooledDataSource;

@SpringBootApplication

public class BootProj15RealtimeDiRealtimeStrategyDpApplication {
	
	@Autowired
	private Environment env;

	@Bean(name="c3p0Ds")
	@Profile("test")
	
	public DataSource createC3P0Ds() throws Exception
	{
		ComboPooledDataSource c3p0Ds = new ComboPooledDataSource();
		c3p0Ds.setDriverClass(env.getRequiredProperty("spring.datasource.driver-class-name"));
		c3p0Ds.setJdbcUrl(env.getRequiredProperty("spring.datasource.url"));
		c3p0Ds.setUser(env.getRequiredProperty("spring.datasource.username"));
		c3p0Ds.setPassword(env.getRequiredProperty("spring.datasource.password"));
		c3p0Ds.setInitialPoolSize(Integer.parseInt(env.getRequiredProperty("c3p0.min-idle")));
		c3p0Ds.setMinPoolSize(Integer.parseInt(env.getRequiredProperty("c3p0.max-total")));
		
		
		return c3p0Ds;
	}

	public static void main(String[] args) {
		
	SpringApplication.run(BootProj15RealtimeDiRealtimeStrategyDpApplication.class,args);
	
	}

}

package com.postgre.database;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.TimeZone;

@Log
@SpringBootApplication
public class DatabaseApplication implements CommandLineRunner {
	static {
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
	}
	private  DataSource dataSource;
	public DatabaseApplication( DataSource dataSource){
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		SpringApplication.run(DatabaseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		DatabaseApplication.log.info("Datsource " + dataSource.toString());
		JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
		restTemplate.execute("select 1");
	}
}

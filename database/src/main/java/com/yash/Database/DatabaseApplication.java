package com.yash.Database;

//import lombok.CustomLog;
//import lombok.extern.java.Log;
import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
@Log
@SpringBootApplication

public class DatabaseApplication implements CommandLineRunner {

	private final DataSource dataSource;
	public DatabaseApplication(final DataSource dataSource){
		this.dataSource = dataSource;
	}
	public static void main(String[] args) {

		SpringApplication.run(DatabaseApplication.class, args);
		log.info("This is yash ingale");
	}

	@Override
	public void run(String... args) throws Exception {
		DatabaseApplication.log.info("datasource"+dataSource.toString());
		final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
		restTemplate.execute("Select 1");
	}
}

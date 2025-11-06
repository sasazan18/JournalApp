package online.sasazan.journalApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
	}

}



// REST API -> HTTP Verb + URL
// GET 127.1.1.1:8080/api/users
// HTTP_Verb IP:Port/Endpoint

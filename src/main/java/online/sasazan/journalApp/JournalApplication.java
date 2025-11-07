package online.sasazan.journalApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
	}

    @Bean
    public PlatformTransactionManager atomicity (MongoDatabaseFactory dbFactory){
        return new MongoTransactionManager(dbFactory);
    }

}

// PlatformTransactionManager -- it's an interface that does the job of rollback and commit to achieve atomicity
// MongoTransactionManager -- implements the PlatformTransactionManager

// REST API -> HTTP Verb + URL
// GET 127.1.1.1:8080/api/users
// HTTP_Verb IP:Port/Endpoint

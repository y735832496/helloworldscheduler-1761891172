import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@SpringBootApplication
@EnableScheduling
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}

@Component
class ScheduledTasks {

    /**
     * This method is scheduled to run every hour.
     */
    @Scheduled(fixedRate = 3600000)
    public void scheduledTask() {
        System.out.println("Hourly task executed: " + System.currentTimeMillis() / 1000);
    }
}
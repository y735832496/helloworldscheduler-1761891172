import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * ApplicationProperties class to hold application specific properties.
 */
@Component
@ConfigurationProperties(prefix = "application")
public class ApplicationProperties {

    private String message;

    /**
     * Get the message property.
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Set the message property.
     * @param message the message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
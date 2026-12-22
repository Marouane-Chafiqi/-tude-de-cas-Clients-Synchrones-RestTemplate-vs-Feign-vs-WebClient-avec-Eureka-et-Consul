package lab;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
@SpringBootApplication
@RestController
public class VoitureApp {
  public record Car(long id, String marque, String modele, long clientId, String details) {}
  private static final String DETAILS = "x".repeat(3000);
  @Value("${car.delay-ms}") private long delay;
  @GetMapping("/api/cars/byClient/{clientId}")
  public Car byClient(@PathVariable("clientId") long clientId) throws InterruptedException {
    Thread.sleep(delay);
    return new Car(10, "Toyota", "Yaris", clientId, DETAILS);
  }
  public static void main(String[] a) { SpringApplication.run(VoitureApp.class, a); }
}

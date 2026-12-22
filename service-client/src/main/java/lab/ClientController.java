package lab;
import java.time.Duration;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@RestController
@RequestMapping("/api/clients/{id}/car")
public class ClientController {
  private static final String PATH = "/api/cars/byClient/{id}";
  private final RestTemplate rest;
  private final CarFeign feign;
  private final WebClient web;
  ClientController(RestTemplate rest, CarFeign feign, WebClient.Builder builder) {
    this.rest = rest;
    this.feign = feign;
    this.web = builder.baseUrl("http://SERVICE-VOITURE").build();
  }
  @GetMapping("/rest") Car rest(@PathVariable("id") long id) {
    return rest.getForObject("http://SERVICE-VOITURE" + PATH, Car.class, id);
  }
  @GetMapping("/feign") Car feign(@PathVariable("id") long id) { return feign.byClient(id); }
  @GetMapping("/webclient") Car webclient(@PathVariable("id") long id) {
    return web.get().uri(PATH, id).retrieve().bodyToMono(Car.class).block(Duration.ofSeconds(2));
  }
}

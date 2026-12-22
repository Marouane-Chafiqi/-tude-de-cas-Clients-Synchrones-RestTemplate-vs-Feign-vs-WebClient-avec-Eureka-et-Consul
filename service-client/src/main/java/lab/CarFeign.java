package lab;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name = "SERVICE-VOITURE")
public interface CarFeign {
  @GetMapping("/api/cars/byClient/{clientId}")
  Car byClient(@PathVariable("clientId") long clientId);
}

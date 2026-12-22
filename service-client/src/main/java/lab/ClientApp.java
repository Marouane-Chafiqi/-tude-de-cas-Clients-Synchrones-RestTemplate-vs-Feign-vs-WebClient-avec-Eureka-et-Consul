package lab;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@SpringBootApplication
@EnableFeignClients
public class ClientApp {
  @Bean @LoadBalanced RestTemplate restTemplate() {
    var f = new SimpleClientHttpRequestFactory();
    f.setConnectTimeout(1000);
    f.setReadTimeout(2000);
    return new RestTemplate(f);
  }
  @Bean @LoadBalanced WebClient.Builder webClientBuilder() { return WebClient.builder(); }
  public static void main(String[] a) { SpringApplication.run(ClientApp.class, a); }
}

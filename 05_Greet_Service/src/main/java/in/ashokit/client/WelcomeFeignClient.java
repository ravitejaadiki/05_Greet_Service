package in.ashokit.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name= "Welcome-Service") //to represent this as a FiegnClient. 04_WELCOME_SERVICE - For this service, this application is going to act as a FeignClient. The name we can get from Eureka Server's dashboard.
public interface WelcomeFeignClient {

	@GetMapping("/welcome")
	public String getWelcomeMsg(); //No need to implement. Implementation will be provided at runtime by the Spring Cloud.
}

package net.tayebi.jpa_enset;

import net.tayebi.jpa_enset.entities.Role;
import net.tayebi.jpa_enset.entities.User;
import net.tayebi.jpa_enset.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.stream.Stream;

@SpringBootApplication
public class JpaEnsetApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaEnsetApplication.class, args);

	}
	// creer un meth qui retrn une fct qui sesec au demarage
	@Bean
	//fait inject dep auto userservice
   CommandLineRunner start(UserService userService){
		return args -> {
			User u1 = new User();
			u1.setUsername("Siham");
			u1.setPassword("1234");
			userService.addNewUser(u1);

			User u2 = new User();
			u2.setUsername("Imane");
			u2.setPassword("1234");
			userService.addNewUser(u2);




			User u3 = new User();
			u3.setUsername("Omar");
			u3.setPassword("1234");
			userService.addNewUser(u3);

			Stream.of("STUDENT","USER","ADMIN").forEach(
					r->{
						Role role1 = new Role();
						role1.setRoleName(r);
						userService.addNewRole(role1);
					}
			);

			userService.addRoleToUser("Siham","STUDENT");
			userService.addRoleToUser("Siham","USER");
			userService.addRoleToUser("Imane","STUDENT");
			userService.addRoleToUser("Imane","USER");
			userService.addRoleToUser("Omar","USER");
			userService.addRoleToUser("Omar","ADMIN");
           try {
      			User user=userService.authenticate("Siham","1234");
				  System.out.println(user.getUserId());
				  System.out.println(user.getUsername());
				  System.out.println(user.getPassword());
			   System.out.println("Roles=>");
				  user.getRoles().forEach(r-> System.out.println(r.getRoleName()));
		   } catch (Exception e) {
			   throw new RuntimeException(e);
		   }
		};
	}
}

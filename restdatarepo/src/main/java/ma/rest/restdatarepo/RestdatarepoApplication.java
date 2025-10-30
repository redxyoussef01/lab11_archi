package ma.rest.restdatarepo;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import ma.rest.restdatarepo.entities.Client;
import ma.rest.restdatarepo.entities.Compte;
import ma.rest.restdatarepo.entities.TypeCompte;
import ma.rest.restdatarepo.repository.ClientRepository;
import ma.rest.restdatarepo.repository.CompteRepository;

@SpringBootApplication
public class RestdatarepoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestdatarepoApplication.class, args);
	}
	  @Bean
	    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository, RepositoryRestConfiguration restConfiguration){
	        return args -> {
	            restConfiguration.exposeIdsFor(Compte.class);
	            
	            Client c1 = clientRepository.save(new Client(null, "Amal", null));
	            Client c2 = clientRepository.save(new Client(null, "Ali", null));
	            
	            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
	            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
	            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));
	            
	            compteRepository.findAll().forEach(c -> {
	                System.out.println(c.toString());
	            });
	        };
	    }
	
}

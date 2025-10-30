package ma.rest.restdatarepo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import ma.rest.restdatarepo.entities.Compte;
import ma.rest.restdatarepo.entities.TypeCompte;

@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {
	 @RestResource(path = "/byType")
	    public List<Compte> findByType(@Param("t") TypeCompte type);
}
package br.com.selenna.baozistore.repository;
import br.com.selenna.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
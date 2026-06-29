package br.com.selenna.baozistore.repository;
import br.com.selenna.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
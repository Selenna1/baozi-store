package br.com.selenna.baozistore.repository;
import br.com.selenna.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

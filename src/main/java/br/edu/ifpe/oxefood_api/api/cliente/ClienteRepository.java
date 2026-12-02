package br.edu.ifpe.oxefood_api.api.cliente;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Busca aproximada por nome com ordenação
    List<Cliente> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);

    // Busca por CPF (aceita busca parcial ou exata)
    @Query(value = "SELECT c FROM Cliente c WHERE c.cpf ilike %:cpf% ORDER BY c.nome")
    List<Cliente> consultarPorCpf(String cpf);

    // Busca combinada por nome e CPF
    @Query(value = "SELECT c FROM Cliente c WHERE c.nome ilike %:nome% AND c.cpf ilike %:cpf% ORDER BY c.nome")
    List<Cliente> consultarPorNomeECpf(String nome, String cpf);
}

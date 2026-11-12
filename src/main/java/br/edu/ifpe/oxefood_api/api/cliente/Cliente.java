package br.edu.ifpe.oxefood_api.api.cliente;

import java.time.LocalDate;
import java.util.List;

import br.edu.ifpe.oxefood_api.api.acesso.Usuario;
import br.edu.ifpe.oxefood_api.util.EntidadeAuditavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
//import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "Cliente")
@SQLRestriction("habilitado = true")
@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor

public class Cliente extends EntidadeAuditavel  {
  
       @OneToOne
    @JoinColumn(nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "cliente", orphanRemoval = true, fetch = FetchType.EAGER)
    private List<EnderecoCliente> enderecos;


   @Column (nullable = false, length = 100)
   private String nome;
   @Column
   private LocalDate dataNascimento;
   @Column (unique = true)
   private String cpf;
   @Column
   private String foneCelular;
   @Column
   private String foneFixo;

}

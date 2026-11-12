package br.edu.ifpe.oxefood_api.util;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;

import br.edu.ifpe.oxefood_api.api.acesso.Usuario;


@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)

@Getter
@Setter
public abstract class EntidadeAuditavel extends EntidadeNegocio {

    @JsonIgnore
    @Version
    private Long versao;

    @JsonIgnore
       @CreatedDate
    private LocalDate dataCriacao;

    @JsonIgnore
      @LastModifiedDate
    private LocalDate dataUltimaModificacao;

    
    @CreatedBy
    @ManyToOne
    @JoinColumn
    private Usuario criadoPor;

    @LastModifiedBy
    @ManyToOne
    @JoinColumn
    private Usuario ultimaModificacaoPor;


}

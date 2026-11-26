package br.com.upa.rouparia.model;

import br.com.upa.rouparia.model.enums.StatusMovimentacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Movimentacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Item item;

    @ManyToOne(optional = false)
    private Setor setor;

    @Column(nullable = false)
    private Integer quantidadeMovimentacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMovimentacao status;

    @Column(nullable = false)
    private LocalDateTime entrega;

    private LocalDateTime devolucao;
}

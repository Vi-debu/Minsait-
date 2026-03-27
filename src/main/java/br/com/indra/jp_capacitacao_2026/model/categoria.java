package br.com.indra.jp_capacitacao_2026.model;

import jakarta.persistence.*;

@Entity

public class categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne
    private categoria primeira;

    public Object getNome() {
        try {
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Object getPrimeira() {
        return primeira;
    }

    public void setPrimeira(Object primeira) {
        this.primeira = (categoria) primeira;
    }

    public void getprimeira() {
    }
}

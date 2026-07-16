package com.example.linguas.entity;

import jakarta.persistence.*;
    import java.util.Objects;
import org.hibernate.annotations.DynamicInsert;

@Entity
@DynamicInsert
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "descricao")
    private String descricao;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Aula> aulas = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Matricula> matriculas = new java.util.ArrayList<>();

    public Curso() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public java.util.List<Aula> getAulas() { return aulas; }
    public void setAulas(java.util.List<Aula> aulas) { this.aulas = aulas; }

    public java.util.List<Matricula> getMatriculas() { return matriculas; }
    public void setMatriculas(java.util.List<Matricula> matriculas) { this.matriculas = matriculas; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Curso other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}

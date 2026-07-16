package com.example.linguas.entity;

import jakarta.persistence.*;
    import java.util.Objects;
import org.hibernate.annotations.DynamicInsert;

@Entity
@DynamicInsert
@Table(name = "professors")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "email")
    private String email;

    @Column(name = "especialidade")
    private String especialidade;

    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Aula> aulas = new java.util.ArrayList<>();

    public Professor() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    public java.util.List<Aula> getAulas() { return aulas; }
    public void setAulas(java.util.List<Aula> aulas) { this.aulas = aulas; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Professor other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}

package br.com.bassi.safenotes.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_scopes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Scope {
    @Id
    @Column(name = "scope_id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    public Scope(String name) {
        this.name = name;
    }
}

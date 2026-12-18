package com.darieldon.produtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class Produtos {

    record Entrada(@NotBlank @Size(max = 80) String nome,
                   @Positive int centavos) {
    }

    record Produto(UUID id, String nome, int centavos) {
    }

    private final JdbcTemplate db;
    Produtos(JdbcTemplate db) {
        this.db = db;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    Produto cadastrar (@Valid @RequestBody Entrada entrada) {
        var p = new Produto(UUID.randomUUID(), entrada.nome().strip(), entrada.centavos());
        db.update("insert into produto values (?, ?, ?)", p.id(), p.nome(), p.centavos());
        return p;
    }

    @GetMapping
    List<Produto> listar() {
        return db.query("select * from produto order by nome, id",
                (rs, _) -> new Produto(rs.getObject("id", UUID.class),
                        rs.getString("nome"), rs.getInt("centavos")));
    }
}

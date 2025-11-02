package org.example.service;

import org.example.model.Produto;
import org.example.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository repo;

    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }

    public List<Produto> findAll() {
        return repo.findAll();
    }

    public Optional<Produto> findOne(Integer id) {
        return repo.findById(id);
    }

    public Produto save(Produto produto) {
        return repo.save(produto);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
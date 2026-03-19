package com.example.gerenciamento_produtos.services;

import com.example.gerenciamento_produtos.models.ProdutoModel;
import com.example.gerenciamento_produtos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public ProdutoModel salvar(ProdutoModel produto) {
        return repository.save(produto);
    }

    public List<ProdutoModel> listarTodos() {
        return repository.findAll();
    }

    public ProdutoModel buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ProdutoModel atualizar(Long id, ProdutoModel produto) {
        produto.setId(id);
        return repository.save(produto);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
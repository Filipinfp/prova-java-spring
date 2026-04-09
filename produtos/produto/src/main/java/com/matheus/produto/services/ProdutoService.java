package com.matheus.produto.services;

import com.matheus.produto.models.ProdutoModel;
import com.matheus.produto.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel save(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> findAll(){
        return produtoRepository.findAll();
    }

    public ProdutoModel findById(Long id){
        return produtoRepository.findById(id).orElseThrow(()-> new RuntimeException("Produto não encontrado"));
    }

    public ProdutoModel update(Long id, ProdutoModel produtoModel){
        ProdutoModel produto = produtoRepository.findById(id).orElseThrow(()->new RuntimeException("Produto não encontrado"));
        produto.setNome(produtoModel.getNome());
        produto.setDescricao(produtoModel.getDescricao());
        produto.setPreco(produtoModel.getPreco());
        produto.setStatus(produtoModel.getStatus());

        return produtoRepository.save(produto);
    }

    public void delete(Long id){
        if (!produtoRepository.existsById(id)){
            new RuntimeException("Produto não encontrado");
        }else{
            produtoRepository.deleteById(id);
        }
    }
}

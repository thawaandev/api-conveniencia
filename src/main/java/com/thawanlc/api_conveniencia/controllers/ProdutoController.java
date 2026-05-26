package com.thawanlc.api_conveniencia.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thawanlc.api_conveniencia.dto.ProdutoRequest;
import com.thawanlc.api_conveniencia.dto.ProdutoResponse;
import com.thawanlc.api_conveniencia.service.ProdutoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResponse> salvarProduto(@Valid @RequestBody ProdutoRequest request) {
        return ResponseEntity.ok(produtoService.criarProduto(request));
    }
    

}

package br.com.ada.projeto.extratobanco.service;

import br.com.ada.projeto.extratobanco.model.Conta;
import br.com.ada.projeto.extratobanco.model.Transacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.Callable;

public class Processador {


    public List<Transacao> carregarEProcessar(String caminhoArquivo) throws IOException {
        List<Transacao> listaBruta = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            br.readLine();
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    listaBruta.add(new Transacao(linha.split(",")));
                }
            }
        }


        Set<Transacao> setSemDuplicatas = new HashSet<>(listaBruta);
        List<Transacao> listaProcessada = new ArrayList<>(setSemDuplicatas);
        Collections.sort(listaProcessada);

        return listaProcessada;
    }

    public Map<Conta, BigDecimal> calcularSaldos(List<Transacao> transacoes) {
        Map<Conta, BigDecimal> mapaSaldos = new HashMap<>();

        for (Transacao t : transacoes) {
            Conta chave = t.extrairConta();
            BigDecimal ajuste = t.operacao.equalsIgnoreCase("SAQUE") ? t.valor.negate() : t.valor;

            mapaSaldos.merge(chave, ajuste, BigDecimal::add);
        }
        return mapaSaldos;
    }
}
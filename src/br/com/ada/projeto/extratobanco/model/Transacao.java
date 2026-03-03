package br.com.ada.projeto.extratobanco.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transacao implements Comparable<Transacao> {
    String agencia;
    String conta;
    String banco;
    public String titular;
    public String operacao;
    LocalDateTime dataHora;
    public BigDecimal valor;

    public Transacao(String[] dados) {
        this.agencia = dados[0].trim();
        this.conta = dados[1].trim();
        this.banco = dados[2].trim();
        this.titular = dados[3].trim();
        this.operacao = dados[4].trim();
        this.dataHora = LocalDateTime.parse(dados[5].trim());
        this.valor = new BigDecimal(dados[6].trim());
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transacao t = (Transacao) o;
        return agencia.equals(t.agencia) && conta.equals(t.conta) &&
                operacao.equals(t.operacao) && dataHora.equals(t.dataHora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agencia, conta, operacao, dataHora);
    }


    @Override
    public int compareTo(Transacao outra) {
        return this.dataHora.compareTo(outra.dataHora);
    }
}

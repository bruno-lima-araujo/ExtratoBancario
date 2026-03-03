package br.com.ada.projeto.extratobanco.model;

import java.util.Objects;

public class Conta {

    private String banco;
    private String agencia;
    private String numero;
    private String titular;

    public Conta(String banco, String agencia, String numero, String titular) {
        this.banco = banco;
        this.agencia = agencia;
        this.numero = numero;
        this.titular = titular;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conta conta = (Conta) o;
        return Objects.equals(banco, conta.banco) &&
                Objects.equals(agencia, conta.agencia) &&
                Objects.equals(numero, conta.numero) &&
                Objects.equals(titular, conta.titular);
    }

    @Override
    public int hashCode() {
        return Objects.hash(banco, agencia, numero, titular);
    }

    @Override
    public String toString() {
        return String.format("BANCO: %-12s | AG: %-5s | C/C: %-10s | TITULAR: %-15s",
                banco, agencia, numero, titular);
    }
}

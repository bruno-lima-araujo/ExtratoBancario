import br.com.ada.projeto.extratobanco.model.Conta;
import br.com.ada.projeto.extratobanco.model.Transacao;
import br.com.ada.projeto.extratobanco.service.Processador;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Processador processador = new Processador();

        NumberFormat formatoMoeda = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
        formatoMoeda.setMinimumFractionDigits(2);
        formatoMoeda.setMaximumFractionDigits(2);
        try {
        List<Transacao> transacoes = processador.carregarEProcessar("operacoes_100.csv");
//            System.out.println("=== ORDEM CRONOLÓGICA ===");
//            for (Transacao t : transacoes) {
//                System.out.println(t.toString());
//            }

        Map<Conta, BigDecimal> saldos = processador.calcularSaldos(transacoes);
            System.out.println("\n----------------------------------- RELATÓRIO FINAL DE SALDOS --------------------------------------");
            saldos.forEach((conta, saldo) -> {
                System.out.printf("%s | SALDO: R$ %12s%n", conta, formatoMoeda.format(saldo));});
            System.out.println("------------------------------------------------------------------------------------------------------");

        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());

        }


    }
}
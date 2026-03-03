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

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        try {
        List<Transacao> transacoes = processador.carregarEProcessar("operacoes_100.csv");

        Map<String, BigDecimal> saldos = processador.calcularSaldos(transacoes);
            System.out.println("=========================================");
            System.out.println("        Relatório gerado com sucesso:    ");
            System.out.println("=========================================");

            saldos.forEach((titular,saldo) -> {
                    System.out.printf("Titular: %-15s | Saldo: R$ %s%n", titular,formatoMoeda.format(saldo));});

        } catch (Exception e) {
            System.err.println("Erro durante a execuçaõ: " + e.getMessage());
            e.printStackTrace();
        }


    }
}
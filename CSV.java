import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CSV {
    static void carregarCSV(String csvFile, DateTimeFormatter formatter, List<Funcionario> lista) {
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine(); // skip header line
            String linha;
            int linhaNum = 1;
            while ((linha = br.readLine()) != null) {
                linhaNum++;
                if (linha.trim().isEmpty()) continue;
                String[] campos = linha.split(",");
                if (campos.length != 4) {
                    System.out.println("Linha " + linhaNum + " inválida: " + linha);
                    continue;
                }
                String nome          = campos[0];
                LocalDate dataNasc   = LocalDate.parse(campos[1], formatter);
                BigDecimal salario   = new BigDecimal(campos[2]);
                String funcao        = campos[3];
                if (nome.isEmpty() || funcao.isEmpty() || salario.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Linha " + linhaNum + " inválida: campos obrigatórios.");
                    continue;
                }
                lista.add(new Funcionario(nome, dataNasc, salario, funcao));
            }
            System.out.println(lista.size() + " funcionário(s) carregado(s).");
        } catch (IOException e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }
    }
}

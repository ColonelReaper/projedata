import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    static List<Funcionario> lista = new ArrayList<>(); //Lista de funcionários
    static final String CSV_FILE = "funcionarios.csv"; //Arquivo de leitura dos funcionários
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); //Formatador de data

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        CSV.carregarCSV(CSV_FILE, formatter, lista);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Remover João da lista");
            System.out.println("2. Imprimir informações dos usuários");
            System.out.println("3. Aumentar salário de todos em 10%");
            System.out.println("4. Agrupar os funcionários por função e imprimir");
            System.out.println("5. Imprimir funcionários que fazem aniversário no mês 10 e 12");
            System.out.println("6. Funcionário com maior idade e seus atributos");
            System.out.println("7. Funcionários em ordem alfabética");
            System.out.println("8. Total dos salários dos funcionários");
            System.out.println("9. Quantos salários minimos ganha cada funcionário (R$1212.00)");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            opcao = scn.nextInt();
            scn.nextLine();

            switch (opcao) {
                case 1: if (removerJoao()){
                            System.out.println("João removido com sucesso.");
                        } else {
                            System.out.println("Não encontrado");
                        }
                        break;
                case 2: imprimirInformacoesUsuarios(); 
                        break;
                case 3: aumentarSalarioDeTodos(); 
                        break;
                case 4: agruparFuncionariosImprimir(); 
                        break;
                case 5: imprimirAniversariantes();
                        break;
                case 6: imprimirMaiorIdade();
                        break;
                case 7: imprimirOrdemAlfabetica();
                        break;
                case 8: totalSalarios();
                        break;
                case 9: calcularSalariosMinimos();
                        break;
                case 0: System.out.println("Saindo..."); 
                        break;
                default: System.out.println("Opção inválida.");
            }
        }

        scn.close();

    }

    static boolean removerJoao(){
        Boolean encontrado = lista.removeIf(f -> f.getNome().equalsIgnoreCase("Joao"));
        return encontrado;
    }

    static void imprimirInformacoesUsuarios(){
        for(Funcionario f: lista){
            System.out.println(f);
        }
    }

    static void aumentarSalarioDeTodos() {
        BigDecimal percentage = new BigDecimal("1.1");
        for(Funcionario f: lista){
            BigDecimal total = f.getSalario().multiply(percentage);
            f.setSalario(total);
        }
    }
    
    static void agruparFuncionariosImprimir() {
        Map<String, List<Funcionario>> mapa = new HashMap<>();
        for(Funcionario f: lista){
            String key = f.getFuncao();
            if (!mapa.containsKey(key)){
                mapa.put(key, new ArrayList<>());
            }
            mapa.get(key).add(f);
        }
        for(String funcao: mapa.keySet()) {
            System.out.println("\nFunção: " + funcao);
            for(Funcionario fn: mapa.get(funcao)){
                System.out.println(fn);
            }
        }
    }

    static void imprimirAniversariantes() {
        for(Funcionario f: lista) {
            int mes = f.getDataNascimento().getMonthValue();
            if(mes == 10 || mes == 12) {
                System.out.println(f.getNome());
            }
        }
    }

    static void imprimirMaiorIdade() {
        int menorAno = 9999;
        String nomeMaisVelho = "";
        for(Funcionario f: lista){
            int ano = f.getDataNascimento().getYear();
            if (ano < menorAno){
                menorAno = ano;
                nomeMaisVelho = f.getNome();
            }
        }
        System.out.printf("Nome: %s%nIdade de %d anos.%n", nomeMaisVelho, LocalDate.now().getYear() - menorAno);
    }

    static void imprimirOrdemAlfabetica() {
        lista.sort(Comparator.comparing(Funcionario::getNome));
        for(Funcionario f: lista){
            System.out.println(f);
        }
    }

    static void totalSalarios() {
        BigDecimal salarioTotal = BigDecimal.ZERO;
        for(Funcionario f: lista){
            salarioTotal = salarioTotal.add(f.getSalario());
        }
        System.out.printf("Salario de todos os funcionários: %s%n", formatarValor(salarioTotal));
    }

    static void calcularSalariosMinimos() {
        for(Funcionario f: lista) {
            BigDecimal salarioMinimo = f.getSalario().divide(new BigDecimal("1212.00"), 2, java.math.RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + salarioMinimo + " salários mínimos");
        }
    }

    static String formatarValor(BigDecimal valor){
        String pattern = "R$ ###,###.##";
        DecimalFormat formatter = new DecimalFormat(pattern);
        String formatedSalario = formatter.format(valor);
        return formatedSalario;
    }
}
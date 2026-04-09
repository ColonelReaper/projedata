import java.math.BigDecimal;
import java.time.LocalDate;
import java.text.*;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;
    
    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao){
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setSalario(BigDecimal novoSalario) {
        this.salario = novoSalario;
    }

    public void setFuncao(String novaFuncao) {
        this.funcao = novaFuncao;
    }

    public String toString() {
        String pattern = "R$ ###,###.##";
        DecimalFormat formatter = new DecimalFormat(pattern);
        String formatedSalario = formatter.format(salario);
        return getNome() + " | " + getDataNascimento().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
               + " | " + formatedSalario + " | " + funcao;
    }
}

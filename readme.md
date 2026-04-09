# Teste prático

Considerando que uma indústria possui as pessoas/funcionários abaixo:

Diante disso, você deve desenvolver um projeto java, com os seguintes requisitos:
 
1– Classe Pessoa com os atributos: nome (String) e data nascimento (LocalDate).
    Feito

2 – Classe Funcionário que estenda a classe Pessoa, com os atributos: salário (BigDecimal) e função (String).
    Feito

3 – Deve conter uma classe Principal para executar as seguintes ações:

3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
    Feito

3.2 – Remover o funcionário “João” da lista.
    Feito

3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
    • informação de data deve ser exibido no formato dd/mm/aaaa;
    • informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
    Feito formatação com DecimalFormat

3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
    Feito

3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
    Usuário mapeados e impressos os seus dados quando o mapeamento é feito.
3.6 – Imprimir os funcionários, agrupados por função.

3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
    Feito

3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
    Feito

3.10 – Imprimir a lista de funcionários por ordem alfabética.
    Usando o .sort() ordenei toda a lista, entendo o efeito colateral de que agora a lista esta ordenada, caso nao fosse possivel outra solução seria abordada.

3.11 – Imprimir o total dos salários dos funcionários.
    Valor impresso e formato de conforme requisitado anteriormente

3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
    Feito
    
 
Orientações gerais:
    • você poderá utilizar a ferramenta que tem maior domínio (exemplos: eclipse, netbeans etc);
    • após finalizado o desenvolvimento, exportar o projeto e encaminhar o link do seu teste aqui mesmo na etapa Mão na Massa 🖐. 
 Basta Colar o link ainda aqui nessa etapa. 
    • Assim que recebermos seu projeto desenvolvido, será agendada uma entrevista com nosso time técnico para avaliação.
 
Esperamos que você use todo seu conhecimento e criatividade nesse teste. 

Caso você não souber resolver determinado requisito comente no código que aquele item você não sabe como desenvolver, e vá para o próximo. Avaliaremos o que você conseguiu desenvolver e como foi desenvolvido.
 
Boa sorte!


# Minhas considerações quanto a execução e porque escolhi fazer assim

Criei a classe pessoa e funcionario em arquivos separados, justamente para manter tudo modular e organizado.
A classe funcionario como pedido herda de pessoa.

A tabela do exercicio foi convertida para csv e usei um leitor para carregar as informações dela, em produção real eu usaria uma DB relacional para persistencia, restrições e desempenho nas consultas ao invés do Map e do CSV para salvar e carregar informações. 
Então eu revisei a documentação no dev.Java com relação a tudo que foi pedido e desenvolvi o projeto.

Tudo foi separado em fluxo no menu, o usuário que estará testando pode usar o fluxo em qualquer ordem que queira ou repetir os comandos do exercicio em ordem.

--- MENU ---
1. Remover João da lista
2. Imprimir informações dos usuários
3. Aumentar salário de todos em 10%
4. Agrupar os funcionários por função e imprimir
5. Imprimir funcionários que fazem aniversário no mês 10 e 12
6. Funcionário com maior idade e seus atributos
7. Funcionários em ordem alfabética
8. Total dos salários dos funcionários
9. Quantos salários minimos ganha cada funcionário (R$1212.00)
0. Sair
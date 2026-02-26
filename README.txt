PROJETO: Sistema de Gerenciamento de Lojas - Desafio Laboratório

Este projeto foi desenvolvido em Java, conforme as etapas 1, 2 e 3 do desafio.
Ele contém classes que representam lojas, produtos, endereços e datas, além de subclasses
para diferentes tipos de lojas (Cosmetico, Vestuario, Bijuteria, Alimentacao e Informatica).

ESTRUTURA DE PASTAS:
GerenciadorShopping/
 ├─ src/
 │   ├─ Loja.java
 │   ├─ Produto.java
 │   ├─ Endereco.java
 │   ├─ Data.java
 │   ├─ Principal.java
 │   ├─ Cosmetico.java
 │   ├─ Vestuario.java
 │   ├─ Bijuteria.java
 │   ├─ Alimentacao.java
 │   └─ Informatica.java
 └─ validators/
     ├─ ValidadorEtapa1.java
     ├─ ValidadorEtapa2.java
     ├─ ValidadorEtapa3.java
     └─ ValidadorEtapa4.java

COMO COMPILAR E EXECUTAR:
1. Abra o terminal na pasta src.
2. Compile todas as classes:
   javac *.java
3. Execute o programa principal:
   java Principal

Para testar com os validadores:
1. Copie os arquivos ValidadorEtapaX.java para a pasta src ou execute na pasta src:
   javac ../validators/ValidadorEtapa1.java
   java ValidadorEtapa1

AUTORA: Sarah Silveira Campelo
CURSO: Análise e Desenvolvimento de Sistemas
DISCIPLINA: Programação I / Desafio Laboratório

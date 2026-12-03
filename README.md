# Folha de pagamento em Java

Desenvolvi este projeto para praticar orientação a objetos com um problema simples: como gerar uma única folha de pagamento quando cada tipo de colaborador recebe de um jeito?

Pelo terminal, é possível cadastrar colaboradores, consultar a remuneração de cada pessoa e ver o total e a média salarial da equipe.

![Demonstração no terminal: cadastro de um colaborador comissionado e consulta da folha](docs/demonstracao.gif)

Na demonstração, R$ 5.000 em vendas a 4% geram R$ 200 de comissão. Com o salário-base, o colaborador recebe **R$ 2.200**.

## Regras de cálculo

| Colaborador | Salário-base | Adicional |
| --- | ---: | --- |
| Padrão | R$ 2.000,00 | Nenhum |
| Comissionado | R$ 2.000,00 | Vendas × percentual de comissão ÷ 100 |
| Produção | R$ 2.000,00 | Peças produzidas × valor por peça |

## Como organizei as classes

```mermaid
classDiagram
    Colaborador <|-- ColaboradorPadrao
    Colaborador <|-- ColaboradorComissionado
    Colaborador <|-- ColaboradorProducao
    Principal --> Colaborador : mantém a lista
```

Em `Principal`, guardo os três tipos em um único `ArrayList<Colaborador>`. Ao somar a folha, chamo `calcularSalarioFinal()` para cada pessoa. O colaborador padrão herda o cálculo da classe base. As classes de comissão e produção sobrescrevem esse método para incluir seus adicionais.

[Ver o fluxograma completo no Figma](https://www.figma.com/board/VflpKKp0RX0GhH5Eaf0L3T/FLuxoGramaA3?node-id=0-1)

## Executar

Com o JDK instalado, execute na raiz do projeto:

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Principal
```

No menu, use **1 a 3** para cadastrar, **4** para gerar a folha, **5** para consultar o resumo e **0** para sair. Os cadastros ficam em memória até o encerramento do programa.

Testado com Java 21.

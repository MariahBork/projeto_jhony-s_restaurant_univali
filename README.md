# Jhonny's Restaurant

Sistema de gerenciamento de restaurante em **Java**, rodando no terminal. Trabalho de
Programação Orientada a Objetos: o exercício foi modelar um domínio real com hierarquia
de classes, composição e um fluxo de compra completo.

Todo o código está em um único arquivo, `johnys_restaurant.java`, com as classes
declaradas no mesmo arquivo — opção válida em Java e comum em trabalhos de disciplina.

## O que o sistema faz

**Lado do cliente**

- Cadastro e login com nome e senha
- Navegação pelo cardápio por categoria (comidas, bebidas e sobremesas)
- Adicionar produtos ao carrinho, ver o carrinho e conferir o total
- Finalizar a compra e limpar o carrinho

**Lado do funcionário**

- Login com credenciais de funcionário
- Cadastro de novos produtos no cardápio
- Consulta da lista de produtos

## Modelagem das classes

```
Usuario (abstrata)
├── nome, senha
├── Funcionario
└── Cliente
    └── carrinho: List<Produto>

Produto
└── nome, categoria, preco
```

`Usuario` é abstrata porque não existe "um usuário" genérico no sistema: ou é cliente ou
é funcionário. Os dois herdam o nome e a senha, mas só o cliente tem carrinho — o que
mostra a diferença entre o que é comum à hierarquia e o que pertence a um caso específico.

`Cliente` **tem** produtos no carrinho (composição), em vez de herdar de uma lista. O
`calcularTotal()` percorre o carrinho somando os preços, e `limparCarrinho()` zera o
estado depois da compra.

## Como executar

Precisa apenas do **JDK instalado** (Java 8 ou superior). Confira com:

```bash
java -version
javac -version
```

Se o segundo comando não responder, falta o JDK — só o runtime não compila.

```bash
git clone https://github.com/MariahBork/projeto_jhony-s_restaurant_univali.git
cd projeto_jhony-s_restaurant_univali
javac johnys_restaurant.java
java johnys_restaurant
```

Atenção ao nome: o arquivo é `johnys_restaurant.java` (com apóstrofo removido) e a
classe que tem o `main` segue esse mesmo nome — é o que o `javac` exige. Se você compilar
de outro jeito e aparecer `ClassNotFoundException`, confira se a classe do `main` tem o
mesmo nome do arquivo.

## Estrutura

```
projeto_jhony-s_restaurant_univali/
└── johnys_restaurant.java    todo o sistema (17 KB)
```

## O que eu faria diferente hoje

- **Separar as classes em arquivos próprios.** Um arquivo com tudo funciona, mas
  `Usuario`, `Produto` e `Cliente` merecem cada um o seu, como manda a convenção Java.
- **Guardar as senhas com hash.** Hoje a senha fica em texto puro na memória, o que é
  aceitável num exercício mas nunca num sistema real.
- **Persistir os dados.** Ao fechar o programa, produtos cadastrados e usuários somem.
  Um arquivo ou um banco resolveria.
- **Testes.** Não há teste automatizado: a validação foi feita rodando o programa.

---

**Autora:** Mariah Bork · Ciência da Computação, Univali

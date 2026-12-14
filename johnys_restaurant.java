import java.util.*; // Importa todas as classes utilitárias do Java

// Classes gerais/padrão (usuário, funcionário, cliente, produto)
abstract class Usuario { // Classe abstrata que serve como base para todos os usuários
    private String nome;  // Armazena o nome do usuário
    private String senha; // Armazena a senha do usuário
    
    public Usuario(String nome, String senha) { // Construtor da classe Usuario
        this.nome = nome;   // Inicializa o nome do usuário
        this.senha = senha; // Inicializa a senha do usuário
    }
    
    public String getNome() { return nome; }   // Retorna o nome do usuário
    public String getSenha() { return senha; } // Retorna a senha do usuário
}

class Funcionario extends Usuario { // Classe que representa um funcionário do sistema
    public Funcionario(String nome, String senha) { // Construtor do Funcionario
        super(nome, senha); // Chama o construtor da classe pai (Usuario)
    }
}

class Cliente extends Usuario { // Classe que representa um cliente do restaurante
    private List<Produto> carrinho; // Lista para armazenar os produtos do carrinho
    
    public Cliente(String nome, String senha) { // Construtor do Cliente
        super(nome, senha); // Chama o construtor da classe pai (Usuario)
        this.carrinho = new ArrayList<>(); // Inicializa o carrinho vazio
    }
    
    public List<Produto> getCarrinho() { return carrinho; } // Retorna a lista do carrinho
    
    public void adicionarAoCarrinho(Produto produto) { // Adiciona produto ao carrinho
        carrinho.add(produto); // Adiciona um produto ao carrinho
    }
    
    public void verCarrinho() { // Exibe todos os produtos do carrinho
        System.out.println("\n=== CARRINHO ==="); // Cabeçalho do carrinho
        for (Produto produto : carrinho) { // Percorre todos os produtos do carrinho
            System.out.printf("- %s: R$ %.2f\n", produto.getNome(), produto.getPreco()); // Exibe cada produto
        }
    }
    
    public double calcularTotal() { // Calcula o valor total do carrinho
        double total = 0; // Inicializa o total como zero
        for (Produto produto : carrinho) { // Percorre todos os produtos do carrinho
            total += produto.getPreco(); // Soma o preço de cada produto ao total
        }
        return total; // Retorna o valor total calculado
    }
    
    public void limparCarrinho() { // Esvazia o carrinho após a compra
        carrinho.clear(); // Remove todos os produtos do carrinho
    }
}

class Produto { // Classe que representa um produto do cardápio
    private String nome;      // Nome do produto
    private String categoria; // Categoria do produto (Comidas, Bebidas, etc)
    private double preco;     // Preço do produto
    
    public Produto(String nome, String categoria, double preco) { // Construtor do Produto
        this.nome = nome;         // Inicializa o nome do produto
        this.categoria = categoria; // Inicializa a categoria do produto
        this.preco = preco;       // Inicializa o preço do produto
    }
    
    public String getNome() { return nome; }           // Retorna o nome do produto
    public String getCategoria() { return categoria; } // Retorna a categoria do produto
    public double getPreco() { return preco; }         // Retorna o preço do produto
}

// Classes de pagamento (cartão, dinheiro)
interface Pagamento { // Interface que define o contrato para pagamentos
    void processarPagamento(double valor); // Método para processar pagamento
}

class PagamentoCartao implements Pagamento { // Classe para pagamento com cartão
    public void processarPagamento(double valor) { // Processa pagamento com cartão
        System.out.printf("Pagamento de R$ %.2f processado com cartão.\n", valor); // Mensagem de confirmação
    }
}

class PagamentoDinheiro implements Pagamento { // Classe para pagamento em dinheiro
    public void processarPagamento(double valor) { // Processa pagamento em dinheiro
        System.out.printf("Pagamento de R$ %.2f processado em dinheiro.\n", valor); // Mensagem de confirmação
    }
}

class Main { // Classe principal que contém o método main e controla o fluxo do sistema
    private static List<Usuario> usuarios = new ArrayList<>(); // Array para todos os funcionários criados
    private static List<Produto> produtos = new ArrayList<>(); // Array para todos os produtos criados
    private static Usuario usuarioLogado = null; // Armazena o usuário atualmente logado
    private static Scanner scanner = new Scanner(System.in); // Scanner para entrada de dados

    public static void main(String[] args) { // Método principal - ponto de entrada do programa
        inicializarDados(); // Inicializa dados do sistema
        
        while (true) { // Loop principal do sistema (executa indefinidamente)
            if (usuarioLogado == null) { // Verifica se não há usuário logado
                exibirMenuPrincipal(); // Menu quando não há usuário logado
            } else { // Se há usuário logado
                if (usuarioLogado instanceof Cliente) { // Verifica se é um cliente
                    exibirMenuCliente(); // Menu específico para clientes
                } else if (usuarioLogado instanceof Funcionario) { // Verifica se é um funcionário
                    exibirMenuFuncionario(); // Menu específico para funcionários
                }
            }
        }
    }

    private static void inicializarDados() { // Serão inicializados os dados que já foram cadastrados
        // Adicionar o funcionário/administrador padrão (pré-definido)
        usuarios.add(new Funcionario("adm", "123")); // Cria usuário administrador padrão
        
        // Adicionar alguns produtos (juntamente com o seu "suposto" setor e preço)
        produtos.add(new Produto("Hambúrguer", "Comidas", 25.90)); // Produto 1
        produtos.add(new Produto("Refrigerante", "Bebidas", 8.50));  // Produto 2
        produtos.add(new Produto("Pizza", "Comidas", 45.90));      // Produto 3
        produtos.add(new Produto("Chocolate", "Comidas", 5.90));   // Produto 4
    }

    private static void exibirMenuPrincipal() {  // Menu principal (e suas opções)
        System.out.println("\n=== JHONY'S RESTAURANT ==="); // Cabeçalho do restaurante
        System.out.println("1. Login");    // Opção 1 - Fazer login
        System.out.println("2. Cadastro"); // Opção 2 - Fazer cadastro
        System.out.println("3. Sair");     // Opção 3 - Sair do sistema
        System.out.print("Escolha uma opção (digite o número): "); // Solicita escolha do usuário
        
        if (!scanner.hasNextInt()) { // entrada encerrada ou valor não numérico
            System.out.println("\nEntrada inválida, encerrando.");
            System.exit(0);
        }
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int opcao = scanner.nextInt(); // Lê a opção escolhida pelo usuário
        scanner.nextLine(); // Limpar buffer do teclado
        
        switch (opcao) { // Opções de login (cada opção levará a uma "etapa" diferente)
            case 1:
                fazerLogin(); // Chama método para fazer login
                break;
            case 2:
                cadastrarCliente(); // Chama método para cadastrar cliente
                break;
            case 3:
                System.out.println("Saindo..."); // Mensagem de saída
                System.out.println("Até a próxima!"); // Mensagem de despedida
                System.exit(0); // Encerra o programa
                break;
            default:
                System.out.println("Opção inválida!"); // Caso o usuário digitar um número (opção) que não existe
        }
    }

    private static void fazerLogin() { // Etapa de login
        System.out.print("Nome de usuário: "); // Solicita nome de usuário
        String nome = scanner.nextLine(); // Lê o nome digitado
        System.out.print("Senha: "); // Solicita senha
        String senha = scanner.nextLine(); // Lê a senha digitada
        
        for (Usuario usuario : usuarios) { // Verifica cada usuário cadastrado
            if (usuario.getNome().equals(nome) && usuario.getSenha().equals(senha)) { // Verifica credenciais
                usuarioLogado = usuario; // Define o usuário como logado
                System.out.println("Login realizado com sucesso!"); // Mensagem de sucesso
                return; // Sai do método
            }
        }
        System.out.println("Usuário ou senha inválidos!"); // Mensagem de erro
    }

    private static void cadastrarCliente() { // Etapa de cadastro
        System.out.print("Nome de usuário: "); // Solicita nome de usuário
        String nome = scanner.nextLine(); // Lê o nome digitado
        System.out.print("Senha: "); // Solicita senha
        String senha = scanner.nextLine(); // Lê a senha digitada
        
        usuarios.add(new Cliente(nome, senha)); // Adiciona novo cliente à lista
        System.out.println("Cliente cadastrado com sucesso!"); // Mensagem de confirmação
    }

    private static void exibirMenuCliente() { // Menu do cliente (e suas opções)
        Cliente cliente = (Cliente) usuarioLogado; // Converte para Cliente
        
        System.out.println("\n=== MENU CLIENTE ==="); // Cabeçalho do menu cliente
        System.out.println("1. Ver Cardápio");        // Opção 1 - Ver cardápio
        System.out.println("2. Adicionar ao Carrinho"); // Opção 2 - Adicionar ao carrinho
        System.out.println("3. Finalizar Compra");    // Opção 3 - Finalizar compra
        System.out.println("4. Ver Carrinho");        // Opção 4 - Ver carrinho
        System.out.println("5. Logout");              // Opção 5 - Fazer logout
        System.out.print("Escolha uma opção: ");      // Solicita escolha
        
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int opcao = scanner.nextInt(); // Lê a opção escolhida
        scanner.nextLine(); // Limpar buffer do teclado
        
        switch (opcao) { // Opções de compra (cada opção levará a uma "etapa" diferente)
            case 1:
                verCardapio(); // Ver os produtos disponíveis (já foram cadastrados)
                break;
            case 2:
                adicionarAoCarrinho(cliente); // Colocar o produto que desejar no carrinho
                break;
            case 3:
                finalizarCompra(cliente); // "Parar de comprar" e irá para a opção de pagamento
                break;
            case 4:
                cliente.verCarrinho(); // Ver o seu próprio carrinho de compras
                break;
            case 5:
                usuarioLogado = null; // Desloga o usuário
                System.out.println("Logout realizado!"); // Mensagem de confirmação
                break;
            default:
                System.out.println("Opção inválida!"); // Caso o usuário digitar um número (opção) que não existe
        }
    }

    private static void exibirMenuFuncionario() { // Menu do funcioário/administrador (e suas opções)
        Funcionario funcionario = (Funcionario) usuarioLogado; // Converte para Funcionario
        
        System.out.println("\n=== MENU FUNCIONÁRIO ==="); // Cabeçalho do menu funcionário
        System.out.println("1. Adicionar Produto");  // Opção 1 - Adicionar produto
        System.out.println("2. Excluir Produto");    // Opção 2 - Excluir produto
        System.out.println("3. Ver Produtos");       // Opção 3 - Ver produtos
        System.out.println("4. Logout");             // Opção 4 - Fazer logout
        System.out.print("Escolha uma opção (digite o número): "); // Solicita escolha
        
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int opcao = scanner.nextInt(); // Lê a opção escolhida
        scanner.nextLine(); // Limpar buffer do teclado
        
        switch (opcao) { // Opções de administração (cada opção levará a uma "etapa" diferente)
            case 1:
                adicionarProduto(); // Adicionar mais produtos
                break;
            case 2:
                excluirProduto(); // Excluir produtos que não estarão mais no cardápio
                break;
            case 3:
                verCardapio(); // Ver o cardápio atual
                break;
            case 4:
                usuarioLogado = null; // Desloga o usuário
                System.out.println("Logout realizado!"); // Mensagem de confirmação
                break;
            default:
                System.out.println("Opção inválida!"); // Caso o usuário digitar um número (opção) que não existe
        }
    }

    private static void adicionarProduto() { // Etapa de criação e adição de um novo produto
        System.out.print("Nome do produto: "); // Solicita nome do produto
        String nome = scanner.nextLine(); // Lê o nome digitado
        System.out.print("Categoria: "); // Solicita categoria
        String categoria = scanner.nextLine(); // Lê a categoria digitada
        System.out.print("Preço: "); // Solicita preço
        double preco = scanner.nextDouble(); // Lê o preço digitado
        scanner.nextLine(); // Limpar buffer do teclado
        
        produtos.add(new Produto(nome, categoria, preco)); // Adiciona novo produto à lista
        System.out.println("Produto adicionado com sucesso!"); // Mensagem de confirmação
    }

    private static void excluirProduto() { // Etapa de exclusão de um produto
        verCardapio(); // Mostra o cardápio atual
        System.out.print("Escolha o número do produto para excluir: "); // Solicita número do produto
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int escolha = scanner.nextInt(); // Lê a escolha do usuário
        scanner.nextLine(); // Limpar buffer do teclado
        
        if (escolha > 0 && escolha <= produtos.size()) { // Verifica se a escolha é válida
            Produto produto = produtos.remove(escolha - 1); // Remove o produto da lista
            System.out.println(produto.getNome() + " removido do cardápio!"); // Mensagem de confirmação
        } else {
            System.out.println("Produto inválido!"); // Caso o número seja inválido
        }
    }

    private static void verCardapio() { // Etapa de visualização do cardápio
        System.out.println("\n=== CARDÁPIO ==="); // Cabeçalho do cardápio
        for (int i = 0; i < produtos.size(); i++) { // Percorre todos os produtos
            Produto produto = produtos.get(i); // Obtém o produto na posição i
            System.out.printf("%d. %s - %s - R$ %.2f\n", 
                i + 1, produto.getNome(), produto.getCategoria(), produto.getPreco()); // Exibe produto formatado
        }
    }

    private static void adicionarAoCarrinho(Cliente cliente) { // Adiciona produto ao carrinho do cliente
        verCardapio(); // Mostra o cardápio para o cliente
        System.out.print("Escolha o número do produto: "); // Solicita escolha do produto
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int escolha = scanner.nextInt(); // Lê a escolha do usuário
        scanner.nextLine(); // Limpar buffer do teclado
        
        if (escolha > 0 && escolha <= produtos.size()) { // Verifica se a escolha é válida
            Produto produto = produtos.get(escolha - 1); // Obtém o produto escolhido
            cliente.adicionarAoCarrinho(produto); // Adiciona ao carrinho do cliente
            System.out.println(produto.getNome() + " adicionado ao carrinho!"); // Mensagem de confirmação
        } else {
            System.out.println("Produto inválido!"); // Caso o número seja inválido
        }
    }

    private static void finalizarCompra(Cliente cliente) { // Processa a finalização da compra
        if (cliente.getCarrinho().isEmpty()) { // Verifica se o carrinho está vazio
            System.out.println("Carrinho vazio!"); // Mensagem de carrinho vazio
            return; // Sai do método
        }
        
        System.out.println("\n=== FINALIZAR COMPRA ==="); // Cabeçalho da finalização
        cliente.verCarrinho(); // Mostra os itens do carrinho
        System.out.printf("Total: R$ %.2f\n", cliente.calcularTotal()); // Mostra o total
        
        System.out.println("\nForma de pagamento:"); // Solicita forma de pagamento
        System.out.println("1. Cartão");    // Opção 1 - Cartão
        System.out.println("2. Dinheiro");  // Opção 2 - Dinheiro
        System.out.print("Escolha: ");      // Solicita escolha
        if (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida.");
            return;
        }
        int formaPagamento = scanner.nextInt(); // Lê a forma de pagamento
        scanner.nextLine(); // Limpar buffer do teclado
        
        Pagamento pagamento; // Interface para o pagamento
        if (formaPagamento == 1) {
            pagamento = new PagamentoCartao(); // Cria pagamento com cartão
        } else {
            pagamento = new PagamentoDinheiro(); // Cria pagamento em dinheiro
        }
        
        pagamento.processarPagamento(cliente.calcularTotal()); // Processa o pagamento
        cliente.limparCarrinho(); // Limpa o carrinho após a compra
        System.out.println("Compra finalizada com sucesso!"); // Mensagem de confirmação
    }
}



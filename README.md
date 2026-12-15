# Jhonny's Restaurant

A restaurant management system in **Java**, running in the terminal. Built for an
Object-Oriented Programming assignment, the exercise was modelling a real domain with class
hierarchy, composition and a complete purchase flow.

All the code lives in a single file, `johnys_restaurant.java`, with the classes declared
inside it — valid in Java and common in coursework.

## What the system does

**Customer side**
- Sign up and log in with name and password
- Browse the menu by category (food, drinks and desserts)
- Add products to the cart, view the cart and check the total
- Check out and clear the cart

**Staff side**
- Log in with staff credentials
- Register new products in the menu
- List the products

## The class model

```
Usuario (abstract)
├── nome, senha
├── Funcionario
└── Cliente
    └── carrinho: List<Produto>

Produto
└── nome, categoria, preco
```

`Usuario` is abstract because there is no generic "user" in the system: it is either a
customer or a staff member. Both inherit name and password, but only the customer has a
cart — which shows the difference between what is common to the hierarchy and what belongs
to one case.

`Cliente` **has** products in its cart (composition) instead of extending a list.
`calcularTotal()` walks the cart summing the prices, and `limparCarrinho()` resets the state
after checkout.

## How to run

Needs only a JDK (Java 8 or above). Check with:

```bash
java -version
javac -version
```

If the second command does not respond, the JDK is missing — the runtime alone does not
compile.

```bash
git clone https://github.com/MariahBork/projeto_jhony-s_restaurant_univali.git
cd projeto_jhony-s_restaurant_univali
javac johnys_restaurant.java
java Main
```

Note the names: the file is `johnys_restaurant.java` (apostrophe removed) and the class
holding `main` is `Main`, which is **not** public — a public class must live in a file with
its own name, and making it public here would stop the project from compiling. `javac`
builds every class in the file, and `java Main` runs the entry point.

## A bug that was fixed here

The entry class was declared `public class Main` inside `johnys_restaurant.java`. Java
requires a public class to be in a file named after it, so `javac` refused the whole
project with:

```
error: class Main is public, should be declared in a file named Main.java
```

Removing `public` makes the file compile while keeping `Main` as the entry point.

The input handling was also hardened: reading a menu option that could not be converted
threw `NoSuchElementException` and crashed the program. It now ends cleanly instead.

## Structure

```
projeto_jhony-s_restaurant_univali/
├── johnys_restaurant.java   the whole system
└── .gitignore               ignores compiled .class files
```

## What I would do differently

- **Split the classes into their own files.** One file works, but `Usuario`, `Produto` and
  `Cliente` each deserve their own, as the Java convention requires.
- **Hash the passwords.** They sit in plain text in memory today, acceptable for an
  exercise but never in a real system.
- **Persist the data.** Products and users are lost when the program closes; a file or a
  database would fix that.
- **Add tests.** There are none: validation was done by running the program.

---

**Author:** Mariah Bork · Computer Science, Univali

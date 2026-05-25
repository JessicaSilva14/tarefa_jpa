package br.com.exemplo;

import br.com.exemplo.model.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        // Inicializa a fábrica do JPA usando o nome definido no persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("meuPU");
        EntityManager em = emf.createEntityManager();

        // Criando a instância do produto
        Produto produto = new Produto("Notebook", 3500.00);

        // Iniciando a transação e salvando no banco
        em.getTransaction().begin();
        em.persist(produto);
        em.getTransaction().commit();

        System.out.println("Produto salvo com sucesso! ID gerado: " + produto.getId());

        // Fechando as conexões
        em.close();
        emf.close();
    }
}

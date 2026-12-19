package com.example.moviestore;

import java.util.List;

import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class MovieStoreApplication {

    public static void main(String[] args) throws Exception {
        
        Configuration configuration = new Configuration()
                .configure()
                .addAnnotatedClass(Movie.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        Movie movie = new Movie("Inception", "Christopher Nolan");
        session.persist(movie);
        transaction.commit();

        List<Movie> movies = session
                .createQuery("from Movie", Movie.class)
                .getResultList();

        System.out.println("Movies in mov table:");
        for (Movie savedMovie : movies) {
            System.out.println(savedMovie);
        }

        session.close();
        sessionFactory.close();
    }
}

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("myPU");
        EntityManager em =emf.createEntityManager();
        em.getTransaction().begin();
        System.out.println("<----------1st call-------->");

        User u1=em.find(User.class,101);
        System.out.println(u1);

        System.out.println("<----------2nd call-------->");

        User u2= em.find(User.class,101);
        System.out.println(u2);

        System.out.println("Obj are same :" + (u1==u2));
        em.getTransaction().commit();
        em.close();
        emf.close();
    }
}

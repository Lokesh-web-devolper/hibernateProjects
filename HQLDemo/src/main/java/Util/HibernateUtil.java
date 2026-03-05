package Util;
import enity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class HibernateUtil {

    private static SessionFactory factory;

    static {
        Configuration config = new Configuration();
        config.addAnnotatedClass(Student.class);
        config.configure();
        factory = config.buildSessionFactory();
        
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}
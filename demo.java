package hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class demo {
    public static void main(String[] args) {
        Configuration configuration =new Configuration().configure().addAnnotatedClass(emp_Details.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();


        emp_Details empDetails = new emp_Details();
//        customers.setCustomerName("sarath");
        Transaction transaction = session.beginTransaction();
        empDetails.upload(101,"Jenny",25,10000);
        session.persist(empDetails); // save method
        transaction.commit();

        emp_Details empDetails1 = new emp_Details();
        transaction= session.beginTransaction();
        empDetails1.upload(102,"Jacky",30,20000);
        session.persist(empDetails1); // save method
        transaction.commit();

        emp_Details empDetails2 = new emp_Details();
        transaction= session.beginTransaction();
        empDetails2.upload(103,"Joe",20,40000);
        session.persist(empDetails2); // save method
        transaction.commit();

        emp_Details empDetails3 = new emp_Details();
        transaction= session.beginTransaction();
        empDetails3.upload(104,"John",40,80000);
        session.persist(empDetails3); // save method
        transaction.commit();

        emp_Details empDetails4 = new emp_Details();
        transaction= session.beginTransaction();
        empDetails4.upload(105,"Shameer",25,90000);
        session.persist(empDetails4); // save method
        transaction.commit();
    }
}

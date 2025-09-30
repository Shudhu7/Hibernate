package com.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hibernate.entities.Certificate;
import com.hibernate.entities.Student;
import com.hibernate.util.HibernateUtil;



@SpringBootApplication
public class HibernateApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateApplication.class, args);
		
		//create Student Object 
		Student student = new Student();
		
		student.setName("Shuddhodan Ingale");
		student.setCollege("vppcoe");
		student.setActive(true);
		student.setPhone("8165784595");
		student.setAbout("This is my first project, i used hibernate");
		
		Certificate certificate = new Certificate();
		certificate.setTitle("Java Certification");
		certificate.setAbout("This is Java certification From Vppcoe");
		certificate.setLink("https//javacertificate");
		certificate.setStudent(student);
		
		Certificate certificate1 = new Certificate();
		certificate1.setTitle("Java Certification");
		certificate1.setAbout("This is python certification From Vppcoe");
		certificate1.setLink("https//pythoncertificate");
		certificate1.setStudent(student);
		
		student.getCertificates().add(certificate);
		student.getCertificates().add(certificate1);
		
		SessionFactory sessionFactory = HibernateUtil.getSesssionFactory();
		//System.out.println(sessionFactory);
		
		Session session = sessionFactory.openSession();
		
		Transaction transaction = null;
		
		try {
			
			transaction = session.beginTransaction();
			session.persist(student);
			transaction.commit();
			System.out.println("Student saved successfully");
			
		} catch(Exception e){
			
			if(transaction!=null) {
				transaction.rollback();
			}
				e.printStackTrace();
		}finally {
			session.close();
		}
		
	}

}

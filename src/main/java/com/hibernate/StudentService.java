package com.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import com.hibernate.entities.Student;
import com.hibernate.util.HibernateUtil;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class StudentService {
	
	private SessionFactory sessionFactory = HibernateUtil.getSesssionFactory();
	
	// Save
	
	public void saveStudent(Student student) {
		try(Session session = sessionFactory.openSession()) {
			Transaction beginTransaction = session.beginTransaction();
			session.persist(student);
			beginTransaction.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	// Get by Id
	
	public Student getById(long studentId) {
		
		try (Session session = sessionFactory.openSession()){
			
			Student student= session.get(Student.class, studentId);
			return student;
			
		} catch(Exception e) {
			
			e.printStackTrace();
			return null;
			
		}
		
	}
  
	// Update
	
 
	public Student updateStudent(long studentId, Student student) {
	    try (Session session = sessionFactory.openSession()) {
	        Transaction transaction = session.beginTransaction();
	        Student oldStudent = session.get(Student.class, studentId);
	        
	        if (oldStudent != null) {
	            oldStudent.setName(student.getName());
	            oldStudent.setCollege(student.getCollege());
	            oldStudent.setPhone(student.getPhone());
	            oldStudent.setAbout(student.getAbout());
	            oldStudent = session.merge(oldStudent);
	        }
	        
	        transaction.commit();
	        return oldStudent;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

	public void deleteStudent(long studentId) {
	    try (Session session = sessionFactory.openSession()) {
	        Transaction transaction = session.beginTransaction();
	        Student student = session.get(Student.class, studentId);
	        if (student != null) {
	            session.remove(student);
	        }
	        transaction.commit();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	// HQL [JPA] --> native query 
	// Database independent
	
	public List<Student> getAllStudentsHQL(){
		try (Session session = sessionFactory.openSession()){
			String getHQL = "From Student";
			Query<Student> query = session.createQuery(getHQL, Student.class);
			return query.list();
		}
	}
	
	//get student by name
	
	public Student getStudentByNameHQL(String name) {
		try (Session session = sessionFactory.openSession()){
			String getByNameHql = "FROM Student WHERE name = :studentName";
			Query<Student> query = session.createQuery(getByNameHql, Student.class);
			query.setParameter("studentName", name);
			return query.uniqueResult();
		}
	}
	
	// criteria api;
	
	public List<Student> getStudentsByCollegeCriteria(String college) {
	    try (Session session = sessionFactory.openSession()) {

	        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
	        CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);
	        Root<Student> root = query.from(Student.class);

	        query.select(root).where(criteriaBuilder.equal(root.get("college"), college));
	        Query<Student> query2 = session.createQuery(query);
	        return query2.getResultList();
	    }
	}
	
	public List<Student> getStudentWithPaginaiaion(int pageNo, int pageSize) {
	    try (Session session = sessionFactory.openSession()) {
	        String pagiQuery = "FROM Student";
	        
	        Query<Student> query = session.createQuery(pagiQuery, Student.class);
	        
	        query.setFirstResult((pageNo - 1) * pageSize);
	        query.setMaxResults(pageSize);
	        
	        return query.list();
	    }
	}
	
}

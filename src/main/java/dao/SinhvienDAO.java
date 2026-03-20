package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Sinhvien;

public class SinhvienDAO {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("huy");
	
	public List<Sinhvien> getAllSinhvien(){
		EntityManager em = emf.createEntityManager();
		List<Sinhvien> list = em.createQuery("From Sinhvien",Sinhvien.class).getResultList();
		em.close();
		return list;
	}
	
	public Sinhvien getSinhvien(int id){
		EntityManager em = emf.createEntityManager();
		Sinhvien sv = em.find(Sinhvien.class, id);
		em.close();
		return sv;
	}
	
	public void insert(Sinhvien sv) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(sv);
		em.getTransaction().commit();
		em.close();
	}
	
	public void delete(int id) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		Sinhvien sv = em.find(Sinhvien.class, id);
		em.remove(sv);
		em.getTransaction().commit();
		em.close();
	}
	
	public void update(Sinhvien sv) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.merge(sv);
		em.getTransaction().commit();
		em.close();
	}
}

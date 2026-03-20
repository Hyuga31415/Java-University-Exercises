package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Lophoc;

public class LophocDAO {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("huy");
	
	public List<Lophoc> getAllLophoc(){
		EntityManager em = emf.createEntityManager();
		List<Lophoc> list = em.createQuery("From Lophoc",Lophoc.class).getResultList();
		em.close();
		return list;
	}
	
	public Lophoc getLophoc(int id){
		EntityManager em = emf.createEntityManager();
		Lophoc lh = em.find(Lophoc.class, id);
		em.close();
		return lh;
	}
	
}

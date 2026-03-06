package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayAllTheDetails {

	public static void main(String[] args) {
		String display="from Product_details product";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Project_Management_System_By_Using_Hybernate");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(display);
		List<Product_details> list =query.getResultList();
		for (Product_details product_details : list) {
			System.out.println(product_details);
		}
		et.commit();
		em.close();
		
	}

}

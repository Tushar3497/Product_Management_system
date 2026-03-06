package com;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayProductDetailByUsingProductCategory {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String display=" from Product_details product  where product.Product_Category=?1";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Project_Management_System_By_Using_Hybernate");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(display);
		
		System.out.println("Enter the Product Category");
		query.setParameter(1, sc.nextLine());
		List<Product_details> list=query.getResultList();
		for (Product_details product_details : list) {
			System.out.println(product_details);
		}
       
		et.commit();
		em.close();

	}
}

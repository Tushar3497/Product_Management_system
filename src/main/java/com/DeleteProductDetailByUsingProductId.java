package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteProductDetailByUsingProductId {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String display="Delete Product_details product  where product.Id=?1";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Project_Management_System_By_Using_Hybernate");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(display);
		
		System.out.println("Enter the Product Id");
		query.setParameter(1, sc.nextInt());
		int result=query.executeUpdate();
       
		et.commit();
		em.close();
	}
}

package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class InsertAllDetailsOfProduct {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Project_Management_System_By_Using_Hybernate");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		ApplicationContext contex=new AnnotationConfigApplicationContext(Product_details.class);
		Product_details details=contex.getBean(Product_details.class);
		System.out.println("Enter The Product Name");
		details.setProduct_Name(sc.nextLine());
		System.out.println("Enter The Product Price");
		details.setProduct_Price(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter The Product Category");
		details.setProduct_Category(sc.nextLine());
		em.persist(details);
		System.out.println(details);
		
		et.commit();
		em.close();
	}

}

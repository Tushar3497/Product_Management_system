package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateProductPriceByUsingProductNameAndProductId {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String display="Update Product_details product set product.Product_Price=?1 where product.Id=?2 and product.Product_Name=?3";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Project_Management_System_By_Using_Hybernate");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(display);
		System.out.println("Enter the New Product Price");
		query.setParameter(1, sc.nextDouble());
		System.out.println("Enter the Product Id");
		query.setParameter(2, sc.nextInt());
		sc.nextLine();
		System.out.println("Enter the  Product Name");
		query.setParameter(3, sc.nextLine());
		int result=query.executeUpdate();
        if(result!=0) {
			System.out.println("Data Update");

        }else {
			System.out.println("Data not Update");

        }
		et.commit();
		em.close();
	}
}

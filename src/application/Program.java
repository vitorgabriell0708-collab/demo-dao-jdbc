package application;


import java.util.Date;
import java.util.List;
import java.util.Scanner;

import entities.Department;
import entities.Seller;
import model.dao.DaoFactory;
import model.dao.SellerDao;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        SellerDao sellerDao = DaoFactory.createSellerDao();
        System.out.println("=== TEST 1: seller findById ===");
        Seller seller = sellerDao.findById(3);
        System.out.println(seller);
        System.out.println("\n=== TEST 2: seller findByIdDepartment ===");
        Department department = new Department(2, null);
        List<Seller> list = sellerDao.findByDepartment(department);
        for (Seller seller2 : list) {
            System.out.println(seller2);
        }
        System.out.println("==== find all ====");
        list = sellerDao.findAll();
        for (Seller iterable_element : list) {
            System.out.println(iterable_element);
        }
        System.out.println("==== Insert ====");
        Seller newSeller = new Seller(null, "Greg", "Greg@gmail.com", new Date(), 4000.00, department);
        sellerDao.insert(newSeller);
        System.out.println("Inserted! new id = "+ newSeller.getId());

        System.out.println("==== Update ====");
        seller = sellerDao.findById(1);
        seller.setName("Martha waine");
        sellerDao.update(seller);
        System.out.println("Update completed");

        System.out.println("==== Delete ====");
        System.out.println("Enter id for delete test: ");
        int id = sc.nextInt();
        sellerDao.deleteByld(id);
        System.out.println("Delete completed");

        sc.close(); 
        }
    }

package Ip;
import java.util.Scanner;
import Payments.CreditCardPayment;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import AmntCal.Total;
 class Invalidfile extends Exception{
	public Invalidfile(String message) {
		super(message);
	}
}
public class Products {
int s_no;
String name;
String id;
public double price;
String ctgy;
int qnty;
Products(int s_no,String name,String id,double price,String ctgy,int qnty){
	this.s_no=s_no;
	this.name=name;
	this.id=id;
	this.price=price;
	this.ctgy=ctgy;
	this.qnty=qnty;
}
public static Map<String,Products> loadProducts(String file){
	Map<String,Products> pdts=new LinkedHashMap<>();
	try(BufferedReader br=new BufferedReader(new FileReader(file))){
		br.readLine();
		String line;
		while((line=br.readLine())!=null) {
			String[] data=line.split(",");
			Products item=new Products(
				Integer.parseInt(data[0]),
				data[1],
				data[2],
				Double.parseDouble(data[3]),
				data[4],
				Integer.parseInt(data[5])
					);
			pdts.put(item.id, item);
		}
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	return pdts;
}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String file="prdts.csv";
	int sn = 0;
 Map<String,Products> pdts= loadProducts(file);
 System.out.printf("%-5s %-25s %-10s %-10s %-10s %-10s%n",
         "S.No", "Name", "ID", "Price", "Category", "Qty");
	for(Products p: pdts.values()) {
		 System.out.printf("%-5d %-25s %-10s %-10.2f %-10s %-10d%n",
                 p.s_no, p.name, p.id, p.price, p.ctgy, p.qnty);}
	Map<String, Integer> cart=new LinkedHashMap<>();
		 do {
			 try {
				 System.out.print("Enter product ID: ");
				 String id=sc.nextLine();
				 Products ps=EH.getProductById(id,pdts);
				 if(ps==null) {
					 System.out.println("Invalid Product id!");
					 continue;
				 }
				 System.out.print("Enter Quantity: ");
				 int qty=sc.nextInt();
				 sc.nextLine();
				 cart.put(ps.id, cart.getOrDefault(ps.id, 0) + qty);
				 System.out.println("Added: ");
				 System.out.println("products: "+ ps.name +" | Qty: "+qty);
			 }
			 catch(InvalidPID e) {
				 System.out.println(e.getMessage());
			 }
			 System.out.println("You want Add one more product Enter 1, If you don't want Enter 0");
				 sn=sc.nextInt();
				 sc.nextLine();
		 }
		  while(sn==1);
		 System.out.println("\n===== FINAL CART =====");
		    System.out.printf("%-10s %-20s %-10s %-10s%n", "ID", "Name", "Qty", "Price");
		 for(String cid:cart.keySet()) {
			 Products p=pdts.get(cid);
			 int qty=cart.get(cid);
			 System.out.printf("%-10s %-20s %-10d %-10.2f%n",
		                p.id, p.name, qty, p.price * qty);
		 }
		 System.out.println("TotalBill is: "+Total.getTotalBill(pdts, cart));
		 
      double TotAmnt=Total.getTotalBill(pdts, cart);
      System.out.println("Enter Coupon Code");
      String coupon=sc.next().trim();
      Map<String,Coupon> coupons=Coupon.loadCoupons("src/Ip/Coupon.csv");
      if(coupons.containsKey(coupon)) {
      Coupon c=coupons.get(coupon);
      int per=c.dis;
      double disamt=(TotAmnt*per)/100;
      double finalamount=TotAmnt-disamt;
      System.out.println("Cooupon Found!");
      System.out.println("After Applying Coupon Code Amount is: ");
      }
      else {
    	  System.out.println("Invalid Coupon");
    	  System.out.println("Final Amount = "+TotAmnt);
      }
      double gst=(TotAmnt+TotAmnt*18/100);
      System.out.println("Final Amount is : "+gst);

      System.out.println("----- PAYMENT MENU -----");
      System.out.println("1. Credit Card");
      System.out.println("2. UPI");
      System.out.println("3. Cash on Delivery");
      System.out.print("Choose payment method: ");
      int choice = sc.nextInt();
      sc.nextLine(); 
      String method = "";
      String details = "";

      System.out.print("Enter total amount: ₹");
      double amount = sc.nextDouble();
      sc.nextLine();

      switch (choice) {

          case 1:
              method = "CARD";
              System.out.print("Enter Card Number: ");
              details = sc.nextLine();
              if(details!=null) {
            	  System.out.println("Amount Paid Successfully");
              }
              break;

          case 2:
              method = "UPI";
              System.out.print("Enter UPI ID: ");
              details = sc.nextLine();
              if(details!=null) {
            	  System.out.println("Amount Paid Successfully");
              }
              break;

          case 3:
              method = "COD";
              details = "";
              break;

          default:
              System.out.println("Invalid choice");
              sc.close();
              return;
      }

      CreditCardPayment.processPayment(method, details, amount);
      System.out.println("------------------Thank You For Visiting--------------------");
System.out.println("------------------Visit Again--------------------");
      sc.close();
}
}


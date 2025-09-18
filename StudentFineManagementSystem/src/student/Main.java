package student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Scanner;

public class Main {
	public static int AddPayment(Scanner sc) {
		//HashMap<Integer,Double> AddPay=new HashMap<>();
		System.out.println("Enter the How Many Student go to pay");
		int mumber=sc.nextInt();
		sc.nextLine();

	    List<Integer> AddPay_id=new ArrayList<>();
	    List<Double> AddPay_transaction=new ArrayList<>();
		do {
		System.out.println("Enter the ID ");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Name of the Student: ");
		String name=sc.nextLine();
		System.out.println("Enter the Payment Details Of the Student: ");
		Double transaction=sc.nextDouble();
		sc.nextLine();
		AddPay_id.add(id);
		AddPay_transaction.add(transaction);
		mumber--;
		}while(mumber>0);
//		for(HashMap.Entry<Integer, Double> entry:AddPay.entrySet()) {
//			 Object transaction;
//			System.out.println(entry.get(id),"->",entry.get(transaction));
//		}
		for(int Admin_id:AddPay_id) {
			System.out.println(Admin_id);
		}
		for(Double Admin_trans:AddPay_transaction) {
			System.out.println(Admin_trans);
		}
		return 0;
	}
	public static int UpdatePayment(Scanner sc) {
		return 0;
		
	}
   public static int DeletePayment(Scanner sc) {
	return 0;
		
	}
	static List<Admin> Admin_List=new ArrayList<>(); 
	static List<Cashier> Cashier_List=new ArrayList<>(); 
	static List<Student> Student_List=new ArrayList<>(); 
	
	public static void main(String[] args) throws Exception{
	    Scanner sc=new Scanner(System.in);
		System.out.println("---Enter the Role--- ");
		System.out.println("1.Admin");
		System.out.println("2.Cashier");
		System.out.println("3.Student");
		System.out.println("4.Exit");
		int Choice;
  do {
	  System.out.println("Enter the Choice: ");
	   Choice=sc.nextInt();
	  sc.nextLine();
    if(Choice==1) {
    System.out.println("-----------ADMIN DETAILS----------\n");
    System.out.println("Enter the Email Address: ");
    String Email_Address=sc.nextLine();
    System.out.println("Enter the Admin Id:");
    int id=sc.nextInt();
    sc.nextLine();
     if(Email_Address.equals("Manju@gmail.com" )&& id==4321) {
    	System.out.println("Admin Login Successfully!");
    	System.out.println("1.AddPayment Details");
    	System.out.println("2.UpdatePayment Details");
    	System.out.println("DeletePayment Details");
    	int choice=sc.nextInt();
    	sc.nextLine();
    	
    	if(choice==1) {
    	int Add=AddPayment(sc);}
    	else if(choice==2) {
    		int Update=UpdatePayment(sc);
    	}
    	else if(choice==3) {
    		int Delete=DeletePayment(sc);
    	}
    	else {
    		System.out.println("Invalid Choice");
    	}
    }
    else {
    	System.out.println("Invalid Id and Email Address");
    }
    }
    else if(Choice==2) {
    System.out.println("-----------CASHIER DETAILS----------\n");
    System.out.println("Enter the Cashier Name: ");
    String cashier_name=sc.nextLine();
    System.out.println("Enter the Cashier Id:");
    int cashier_id=sc.nextInt();
    sc.nextLine();
    System.out.println("Enter the Cashier Phone Number: ");
    long Cashier_phone_no=sc.nextLong();
    sc.nextLine();
    System.out.println("Enter the Cashier Details: ");
    String Cashier_details=sc.nextLine();
    System.out.println("\n");
    Cashier_List.add(new Cashier(cashier_id,cashier_name,Cashier_phone_no,Cashier_details));
    System.out.println("******************Cashier Details******************\n");
    System.out.println(Cashier_List);
    System.out.println("\n");
    }
    else if(Choice==3) {
    System.out.println("-----------STUDENT DETAILS----------\n");
    System.out.println("Enter the Name of the Student: ");
    String Stud_Name=sc.nextLine();
    System.out.println("Enter the Roll Number: ");
    String Stud_roll_no=sc.nextLine();
    System.out.println("Enter the Address of the student:");
    String Stud_Address=sc.nextLine();
    System.out.println("Enter the Student Phone Number: ");
    long Stud_Phono=sc.nextLong();
    sc.nextLine();
    System.out.println("Enter the Student Department:");
    String Stud_Dept=sc.nextLine();
    System.out.println("Enter the Student Transaction Details: ");
    Double Stud_transaction=sc.nextDouble();
    sc.nextLine();
    Student_List.add(new Student(Stud_Name,Stud_roll_no,Stud_Address,Stud_Phono,Stud_Dept,Stud_transaction));
    System.out.println("\n");
    System.out.println("***********************Student Details*************************\n");
    System.out.println(Student_List);
    System.out.println("\n");
    System.out.println("*****************************************************************************************************************************************************************************************************************************************************************************************************\n");
    
    }
    else if(Choice==4) {
   	 System.out.println("*****EXIT*******\n");
    }
    else {
   	 System.out.println("<<<<<Invalid Choice,The Only Choice is 1,2,3 and 4 is the Exit Choice>>>>>>");
   	 System.out.println("!!!Please Enter The Valid Choice!!!");
    }
	}
  while(Choice!=5);
  }
}
//package student;
//
//import java.util.*;
//
//public class Main {
//    static Scanner sc = new Scanner(System.in);
//    static List<Payments> paymentList = new ArrayList<>();
//    static List<Student> studentList = new ArrayList<>();
//    static List<Cashier> cashierList = new ArrayList<>();
//
//    // ---------- ADMIN FEATURES ----------
//    public static void viewAllPayments() {
//        if (paymentList.isEmpty()) {
//            System.out.println("No payments found.");
//            return;
//        }
//        for (Payments p : paymentList) {
//            System.out.println(p);
//        }
//    }
//
//    public static void filterByFineType() {
//        System.out.print("Enter Fine Type: ");
//        String fine = sc.nextLine();
//        for (Payments p : paymentList) {
//            if (p.fineType.equalsIgnoreCase(fine)) {
//                System.out.println(p);
//            }
//        }
//    }
//
//    public static void filterByStudent() {
//        System.out.print("Enter Student Name: ");
//        String name = sc.nextLine();
//        for (Payments p : paymentList) {
//            if (p.studentName.equalsIgnoreCase(name)) {
//                System.out.println(p);
//            }
//        }
//    }
//
//    public static void addPayment() {
//        System.out.print("Enter Payment ID: ");
//        int id = sc.nextInt();
//        sc.nextLine();
//        System.out.print("Enter Student Name: ");
//        String name = sc.nextLine();
//        System.out.print("Enter Fine Type: ");
//        String fine = sc.nextLine();
//        System.out.print("Enter Amount: ");
//        double amt = sc.nextDouble();
//        sc.nextLine();
//        paymentList.add(new Payments(id, name, fine, amt, new Date()));
//        System.out.println("Payment added successfully!");
//    }
//
//    public static void updatePayment() {
//        System.out.print("Enter Payment ID to update: ");
//        int id = sc.nextInt();
//        sc.nextLine();
//        for (Payments p : paymentList) {
//            if (p.id == id) {
//                System.out.print("Enter New Fine Type: ");
//                p.fineType = sc.nextLine();
//                System.out.print("Enter New Amount: ");
//                p.amount = sc.nextDouble();
//                sc.nextLine();
//                System.out.println("Payment updated successfully!");
//                return;
//            }
//        }
//        System.out.println("Payment ID not found!");
//    }
//
//    public static void deletePayment() {
//        System.out.print("Enter Payment ID to delete: ");
//        int id = sc.nextInt();
//        sc.nextLine();
//        paymentList.removeIf(p -> p.id == id);
//        System.out.println("Payment deleted successfully!");
//    }
//
//    // ---------- STUDENT FEATURES ----------
//    public static void studentProfile(Student s) {
//    	if (studentList.isEmpty()) {
//            System.out.println("Students Not found.");
//            return;
//        }
//        for (Student stu : studentList) {
//            System.out.println(stu);
//        }
//    }
//
//    public static void editStudentProfile(Student s) {
//        System.out.print("Enter New Address: ");
//        s.setStud_Address(sc.nextLine());
//        System.out.print("Enter New Phone: ");
//        s.setStud_phoneNO(sc.nextLong());
//        sc.nextLine();
//        System.out.println("Profile updated!");
//    }
//
//    public static void viewStudentTransactions(String studentName) {
//        for (Payments p : paymentList) {
//            if (p.studentName.equalsIgnoreCase(studentName)) {
//                System.out.println(p);
//            }
//        }
//    }
//
//    public static void viewBalance() {
//        double total = 0;
//        for (Payments p : paymentList) {
//            total += p.amount;
//        }
//        System.out.println("Current Total Fund Balance: " + total);
//    }
//
//    public static void main(String[] args) {
//        int choice;
//        do {
//            System.out.println("\n--- Select Role ---");
//            System.out.println("1. Admin");
//            System.out.println("2. Cashier");
//            System.out.println("3. Student");
//            System.out.println("4. Exit");
//            System.out.print("Choice: ");
//            choice = sc.nextInt();
//            sc.nextLine();
//
//            switch (choice) {
//                case 1: 
//                    System.out.print("Enter Admin Email: ");
//                    String email = sc.nextLine();
//                    System.out.print("Enter Admin ID: ");
//                    int id = sc.nextInt();
//                    sc.nextLine();
//                    if (email.equals("Manju@gmail.com") && id == 23112005) {
//                        System.out.println("****Admin Login Successful!****");
//                        System.out.println("1.View All Payments\n2.Filter by Fine Type\n3.Filter by Student\n4.Add Payment\n5.Update Payment\n6.Delete Payment");
//                        int adminChoice = sc.nextInt();
//                        sc.nextLine();
//                        switch (adminChoice) {
//                            case 1: viewAllPayments(); break;
//                            case 2: filterByFineType(); break;
//                            case 3: filterByStudent(); break;
//                            case 4: addPayment(); break;
//                            case 5: updatePayment(); break;
//                            case 6: deletePayment(); break;
//                            default: System.out.println("Invalid Choice!");
//                        }
//                    } else {
//                        System.out.println("Invalid Admin!");
//                    }
//                    break;
//
//                case 2: 
//                    System.out.println("Cashier Menu:\n 1.Add Payment\n 2.Update Payment\n 3.Delete Payment\n");
//                    int cChoice = sc.nextInt();
//                    sc.nextLine();
//                    if (cChoice == 1) addPayment();
//                    else if (cChoice == 2) updatePayment();
//                    else if (cChoice == 3) deletePayment();
//                    else System.out.println("Invalid!");
//                    break;
//
//                case 3: 
//                    System.out.print("Enter Student Name: ");
//                    String sName = sc.nextLine();
//                    System.out.println("Enter the Student Roll Number : ");
//                    String sRollno=sc.nextLine();
//                    System.out.println("Enter the Student Address: ");
//                    String sAddress=sc.nextLine();
//                    System.out.println("Enter the Student Phone Number: ");
//                    long sPhoneNo=sc.nextLong();
//                    sc.nextLine();
//                    System.out.println("Enter the Student Department: ");
//                    String sDept=sc.nextLine();
//                    System.out.println("Enter the Transaction: ");
//                    Double sTransaction=sc.nextDouble();
//                    sc.nextLine();
//                    Student s = new Student(sName, sRollno, sAddress,sPhoneNo,sDept, sTransaction);
//                    studentList.add(s);
//
//                    System.out.println("Student Menu:\n 1.View Profile\n 2.Edit Profile\n 3.View Transactions\n 4.View Balance\n");
//                    int sChoice = sc.nextInt();
//                    sc.nextLine();
//                    switch (sChoice) {
//                        case 1: studentProfile(s); break;
//                        case 2: editStudentProfile(s); break;
//                        case 3: viewStudentTransactions(sName); break;
//                        case 4: viewBalance(); break;
//                    }
//                    break;
//
//                case 4: 
//                    System.out.println("Exiting...");
//                    break;
//
//                default:
//                    System.out.println("Invalid Choice!");
//            }
//
//        } while (choice != 4);
//    }
//}

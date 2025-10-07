package com.pro1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcPro6 {
	String driver ="oracle.jdbc.OracleDriver";
	String Dburl="jdbc:oracle:thin:@localhost:1521:orcl";
	String DbUname="system";
	String DbPwd ="vishal";
	Scanner sc=new Scanner(System.in);
	 
	Connection connect() 
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(Dburl,DbUname,DbPwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void Operation()
	{
		Connection con=connect();
		
		try
		{
			PreparedStatement pstmt =con.prepareStatement("insert into patient values(?,?,?,?)");
			PreparedStatement pstmtView = con.prepareStatement("select * from patient where PID = ?");
			PreparedStatement pstmtAll = con.prepareStatement("select * from patient");
			PreparedStatement pstmtUpdate=con.prepareStatement("update patient set pname=?,age=?,pcontact=? where pid=?");
			PreparedStatement pstmtDelete=con.prepareStatement("delete from patient where pid=?");
			
			while(true)
			{
				System.out.println("Welcome to patient portal\n");
				System.out.println("1.AddPatient\n2.view patient data\n3.Retriving patient data\n4.Update patient data\n5.Delete patient data\n6.Exit");
				System.out.println("Enter your choice");
				int choice=Integer.parseInt(sc.nextLine());
				
				
				switch(choice)
				{
				case 1 : System.out.println("\nAdding the patient data");
				
				System.out.println("Enter patient id");
				int p_id=Integer.parseInt(sc.nextLine());
				System.out.println("Enter patient name");
				String p_name=sc.nextLine();
				System.out.println("Enter patient age");
				int p_age=Integer.parseInt(sc.nextLine());
				System.out.println("Enter patient contact ");
				long p_contact=Long.parseLong(sc.nextLine());
				
				pstmt.setInt(1,p_id);
				pstmt.setString(2, p_name);
				pstmt.setInt(3, p_age);
				pstmt.setLong(4, p_contact);
				int rowCount=pstmt.executeUpdate();
				if(rowCount>0)
				{
					System.out.println("Data added successfully");
				}
				else
				{
					System.out.println("Data not inserted successfully");
				}
				break;
				
				case 2 : 
                    System.out.println("\nViewing the patient data");
                    
                    System.out.println("Enter patient id: "); 
                    int searchId=Integer.parseInt(sc.nextLine());
                     
                    pstmtView.setInt(1, searchId);
                    ResultSet rs = pstmtView.executeQuery();
                   
                    if(rs.next()) { 
                        System.out.println("Patient ID: " + rs.getInt("pid"));
                        System.out.println("Patient Name: " + rs.getString("pname"));
                        System.out.println("Patient Age: " + rs.getInt("age"));
                        System.out.println("Patient Contact: " + rs.getLong("pcontact")); 
                    } else {
                        System.out.println("No patient found with ID: " + searchId);
                    }
                    
                    rs.close();
                    break;
				case 3 : System.out.println("\nRetriving the patient data");
				ResultSet rsAll =pstmtAll.executeQuery();
				while(rsAll.next()) 
				{
					 System.out.println("Patient ID: " + rsAll.getInt("pid"));
                     System.out.println("Patient Name: " + rsAll.getString("pname"));
                     System.out.println("Patient Age: " + rsAll.getInt("age"));
                     System.out.println("Patient Contact: " + rsAll.getLong("pcontact")); 
                     System.out.println("---------------------------------------------");
				}
				     break;
				case 4 : System.out.println("\nUpdating the patient data");
				System.out.println("Enter patient id to update: ");
				int updateId =Integer.parseInt(sc.nextLine());
				System.out.println("Enter new patient name: ");
				String newName=sc.nextLine();
				System.out.println("Enter new patient age: ");
				int newAge=Integer.parseInt(sc.nextLine());
				System.out.println("Enter patient contact: ");
				long newContact = Long.parseLong(sc.nextLine());
				
				pstmtUpdate.setString(1, newName);
				pstmtUpdate.setInt(2, newAge);
				pstmtUpdate.setLong(3, newContact); 
				pstmtUpdate.setInt(4, updateId);
				
				int upCount =pstmtUpdate.executeUpdate();
				if(upCount>0)
				{
					System.out.println("Patient data updated successfully");
				}
				else
				{
					System.out.println("No patient found with Id: "+updateId);
				}
				break;
				
				case 5 : System.out.println("\nDeleting the patient data");
				System.out.println("Enter patient id to delete data: ");
				int deleteId =Integer.parseInt(sc.nextLine());
				pstmtDelete.setInt(1, deleteId);
				 
				int delCount=pstmtDelete.executeUpdate();
				if(delCount>0)
				{
					System.out.println("Patient data deleted successfully");
				}
				else
				{
					System.out.println("Patient data not fount with this Id: "+deleteId);
				}
				
				break;
				case 6 : System.out.println("\nThank you for visiting !!!");
				System.exit(0);
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		 
	}
	public static void main(String[] args) {
		JdbcPro6 obj =new JdbcPro6();
		obj.Operation(); 
	}
			
}

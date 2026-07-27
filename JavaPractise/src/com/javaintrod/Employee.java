package com.javaintrod;

public class Employee {
	int employeeId;
    String employeeName;
    long mobileNo;
    double salary;
    //Boolean itWorker;
    static int companyId;
    static String companyName;
	//private static Boolean TRUE;
    

	public static void main(String[] args) {
		
	    System.out.println(" Main Method started! ");
	    System.out.println("Employees Info in IT company");
        System.out.println("*********************************");

	    companyId=1001;
	    companyName="INFOSYS";
        System.out.println("companyId: " +companyId);
        System.out.println("companyName: " +companyName);
        
        Employee E = new Employee();
        E.employeeId=1073256;
        E.employeeName="Eswara Sowmya K";
        E.mobileNo=6303972638L;
        E.salary=500000;
        //E.itWorker=TRUE;
        
        System.out.println("EmployeeId: " +E.employeeId);
        System.out.println("EmployeeName: " +E.employeeName);
        System.out.println("EmployeeMobileNo: " +E.mobileNo);
        System.out.println("EmployeeSalary: " +E.salary);
        //System.out.println("EmployeeActive: "E.itWorker);
        System.out.println("*********************************");
        Employee E1 = new Employee();
        E1.employeeId=1073254;
        E1.employeeName="Thrinad Saka";
        E1.mobileNo=1234567890L;
        E1.salary=1200000;
        //E.itWorker=TRUE;
        
        System.out.println("EmployeeId: " +E1.employeeId);
        System.out.println("EmployeeName: " +E1.employeeName);
        System.out.println("EmployeeMobileNo: " +E1.mobileNo);
        System.out.println("EmployeeSalary: " +E1.salary);
        System.out.println("*********************************");
        Employee E2 = new Employee();
        E2.employeeId=1073257;
        E2.employeeName="Satya P";
        E2.mobileNo=1234507890L;
        E2.salary=1200000;
        //E.itWorker=TRUE;
        
        System.out.println("EmployeeId: " +E2.employeeId);
        System.out.println("EmployeeName: " +E2.employeeName);
        System.out.println("EmployeeMobileNo: " +E2.mobileNo);
        System.out.println("EmployeeSalary: " +E2.salary);
	}

}

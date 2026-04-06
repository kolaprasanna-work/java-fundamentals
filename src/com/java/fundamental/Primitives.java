package com.java.fundamenta;

public class Primitives {
    public static void main(String[] args) {
        //Primitives
        // byte
        //stores 1 byte of memory
        //range : -128 to +127
        byte age;
        byte subject1Marks, subject2Marks, subject3Marks, subject4Marks, subject5Marks;
        age = 100;
        subject1Marks = 90;
        subject2Marks = 80;
        subject3Marks = 70;
        subject4Marks = 60;
        subject5Marks = 50;
        System.out.println("age:" + age);
        System.out.println("Subject 1 Marks: " + subject1Marks);
        System.out.println("Subject 2 Marks: " + subject2Marks);
        System.out.println("Subject 3 Marks: " + subject3Marks);
        System.out.println("Subject 4 Marks: " + subject4Marks);
        System.out.println("Subject 5 Marks: " + subject5Marks);
        System.out.println("---------------------------");
        System.out.println("Subject 1 Marks: " + subject1Marks + ", Subject 2 Marks: " + subject2Marks + ", Subject 3 Marks: " + subject3Marks + ", Subject 4  Marks: " + subject4Marks + ", Subject 5 Marks: " + subject5Marks);
        short totalMarks = 324;
        System.out.println("Total Marks: " + totalMarks);
        //manufacturing year,days in expiry
        //stores 2 bytes of memory
        //range : -324 to +324
        short manufacturingYear;
        short daysInExpriy;
        manufacturingYear = 2022;
        daysInExpriy = 300;
        System.out.println("Manufactring Year: " + manufacturingYear);
        System.out.println("Days In Expiry: " + daysInExpriy);
        System.out.println("Manufactring Year: " + manufacturingYear + " Days In Expiry: " + daysInExpriy);
//integer varaibles
        //produt price
        //roll numbers
        //otp
        //salary
        int empSalary = 15000;
        int otp = 123456;
        int price = 10000;
        System.out.println("Employee Salary: " + empSalary);
        System.out.println("OTP:" + otp);
        System.out.println("Price: " + price);
        //long 8 bytes
        long moblieNumber = 9848802129L;
        long population = 1234567898;
        long aadharNumber = 202425265678L;
        System.out.println("Moblie Number: " + moblieNumber);
        System.out.println("Population: " + population);
        System.out.println("Aadhar Number: " + aadharNumber);
        //boolean
        boolean isMale = true;
        boolean isPassed = true;
        System.out.println("Is Male: " + isMale);
        System.out.println("Is Passed: " + isPassed);
        //character
        char departmentCode = 't';
        char gouds = 'b';
        System.out.println("Department code: " + departmentCode);
        System.out.println("Gouds: " + gouds);
        //product details
        int emplId = 50001;
        char catergoryCode = 'E';
        short quantity = 40;
        long shopContact = 56789104357L;
        boolean isAvailable = true;
        byte productRating = 4;
        System.out.println("Employee Id: " + emplId);
        System.out.println("Catergory Code: " + catergoryCode);
        System.out.println("Quality: " + quantity);
        System.out.println("Shop Contact: " + shopContact);
        System.out.println("IS Available: " + isAvailable);
        System.out.println("Produc Rating: " + productRating);
        //order details
    }
}



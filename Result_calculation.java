
import java.util.Scanner;

// 
public class Result_calculation {
    public static void main(String[] args) {
        Scanner inp =new Scanner(System.in);
        System.out.print("Enter the no of subjects for calculating marks  : ");
        int n = inp.nextInt();
     
         int [] arr =new int[n];
        int sum=0 ;
        int i;
        int count =0;
        int c =0;
        int avg ;
        
        for (i = 0; i < n; i++) {
            System.out.print("Enter  marks of subject is : "+(i+1)+" ");
            arr[i]=inp.nextInt();
            
        }
        for (i = 0; i < n; i++) {
           System.out.println("Your marks is  "+arr[i]);
               sum+=arr[i];
               
            }
            for (i = 0; i < n; i++) {
            if(arr[i]>75){
               count++;
               System.out.println("your marks above 75 is in  "+count+" subject " +  arr[i]);
               }

           if(arr[i]<40){
               c++;
               System.out.println("your marks below 40 is in  "+c+" subject " +  arr[i]);
               }
               
            }
            avg = (sum/n);
            System.out.println("The sum  of your marks is : " +sum);
            System.out.println("The avg of your marks is : " + avg );
            if(avg>=90){
                 System.out.print("Grade is : A"+" You are passed ");
            }
            if((avg<90)&&(avg>=75)){
                 System.out.print("Grade is : B"+" You are passed ");
            }
            if((avg<75)&&(avg>=60)){
                 System.out.print("Grade is : C"+" You are passed ");
            }
            if((avg<60)&&(avg>=40)){
                 System.out.print("Grade is : D" +" You are passed ");
            }
            if(avg<40){
                System.out.println("Grade is : Fail  "+"You are Fail ");
            }
            

    }
    
    }
           
    


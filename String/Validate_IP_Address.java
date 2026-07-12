package String;

import java.util.Scanner;

public class Validate_IP_Address {
    public  static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String ip = sc.nextLine();
        String[] parts = ip.split("\\.");
        boolean re =true;
        if(parts.length!=4){
            System.out.println("Invalid IP");
        }
        else{
            for(int i =0; i<parts.length;i++){
                int number = Integer.parseInt(parts[i]);
                if (number < 0 || number > 255){
                    re=false;
                    break;
                }
            }

        }
    if (re){
    System.out.println("Valid IP");}
    else {
        System.out.println("Not A Valid IP");
    }
    }
}

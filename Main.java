import java.util.Scanner;
public class Main {

// arrays = a collection of  values of the same data type
 //        think of it as a variable that can store more than 1 value*


    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String[] foods  = new String [4]; //creating an array that has space for 3 values


        for(int i = 0; i < foods.length; i++){

            System.out.print("Enter a food: ");
            foods[i] = scanner.nextLine();
        }



        for(String food:  foods){
            System.out.println(food);
        }



        scanner.close();
    }
}

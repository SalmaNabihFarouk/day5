import java.util.Scanner;

public class LetterSearch {


   public static void main( String[] args) {
//       ex1
//       Scanner scanner= new Scanner(System.in);
//       boolean flag=false;
//       int position=0;
//       System.out.println("Enter some text");
//       String text= scanner.nextLine();
//       for (int i=0; i<text.length();i++){
//
//           char currentLetter=text.charAt(i);
//           if(currentLetter=='a'||currentLetter=='A'){
//               position=i+1;
//                flag=true;
//               break;
//           }
//
//       }
//
//
//
//       if(flag){
//           System.out.println("text contains letter a"+"in position"+position);
//
//       }
//       else {
//           System.out.println("text  no contains letter a");
//
//       }
//



//       Ex2


//       Scanner scanner=new Scanner(System.in);
//       for( int i=0;i<2;i++){
//
//           double total=0;
//           for(int j=0;j<3;j++){
//               System.out.println("Enter  the grade of course"+ (j+1)+"for student" +(i+1));
//               double score= scanner.nextDouble();
//
//              total+=score;
//
//           }
//          double average=total/3;
//           System.out.println("the average of course of student"+(i+1) +"is"+average);
//
//
//       }
//
//
//
//



//  ex3
String name = getUserName();

    greetUser(name);

        scanner.close();
   }
    static Scanner scanner = new Scanner(System.in);
    static String getUserName() {

        System.out.println("Enter Your Name:");
        String name = scanner.nextLine();

        return name;
    }

    static void greetUser(String name) {

        System.out.println("Hello " + name);
    }
}

package day5;

import java.util.Random;

public class Ticket {
    private static final int LENGTH=6;
    private static final int MAX_NUM=69;

         public static void main( String[] args) {
        int[] ticket=genrateTicket();
        printTicket(ticket);
    }
    public static int[] genrateTicket(){



        int[]ticket=new int[6];
        Random random =new Random();
        for (int i=0;i<ticket.length;i++){
            ticket[i]=random.nextInt( MAX_NUM)+1;
        }
        return ticket;
    }

    public static void printTicket(int[]ticket){
   for (int number:ticket) {
       System.out.println(number);
   }


    }
}

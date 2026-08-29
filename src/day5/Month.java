package day5;

public class Month {

    public static String getMonth( int monthNumber){
        switch (monthNumber) {

            case 1: return "jan";
            case 2:return "feb";
            case 3:return "mar";
            case 4:return "april";
            case 5:return "may";
            case 6:return "jun";
            case 7:return "jul";
            case 8:return "aug";
            case 9:return "septmper";
            case 10:return "octb";
            case 11:return "nov";
            case 12:return "dec";
            default: return "invalid day number";


        }



    }

    public static int getMonth( String monthNumber){
        switch (monthNumber) {

            case"jan": return 1;
            case "feb":return 2;
            case "mar":return 3;
            case "april":return 4;
            case "may":return 5;
            case "jun":return 6;
            case "jul":return 7;
            case "aug":return 8;
            case "septmper":return 9;
            case "octb":return 10;
            case "nov":return 11;
            case "dec":return 12;
            default: return -1;


        }



    }
}

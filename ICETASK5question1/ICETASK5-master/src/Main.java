public class Main {
    public static void main (String[] args){
        String [] rooms = {"BATHROOMS","KITCHENS","GARDEN"};
        String [] months = {"JAN","FEB","MAR","APR","MAY","JUN"};
        int [][] numberOfJobs = {{8,2,5},{7,4,5},{5,5,2},{2,2,3},{7,7,9},{7,8,5}};
        String stars = "***";
        int Size = numberOfJobs.length;

        int [] totals = new int[Size];

        System.out.println("--------------------------------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("--------------------------------------------------------------------");
        System.out.printf("%-7.5s", "");

        for (String room : rooms){
            System.out.printf("%-15s",room);
        }
        System.out.println();
        System.out.println("--------------------------------------------------------------------");

        for (int i = 0; i < numberOfJobs.length; i++){
            System.out.printf("%-7.5s%-15d%-15d%-15d",months[i],numberOfJobs[i][0],numberOfJobs[i][1],numberOfJobs[i][2]);
            for (int j = 0; j < rooms.length;j++){
                int monthlyTotals = numberOfJobs[i][j];
                totals[i] += monthlyTotals;
            }
            System.out.println();
        }
        System.out.println("--------------------------------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("--------------------------------------------------------------------");
        for (int i = 0; i < numberOfJobs.length; i++){
            System.out.printf("%-7.5s%-15d",months[i],totals[i]);
            if (totals[i] >= 15){
                System.out.print(stars);
            }
            System.out.println();
            }
        System.out.println("--------------------------------------------------------------------");
    }
}

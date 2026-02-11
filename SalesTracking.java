package testingwork;
public class SalesTracking {

    public static void main(String[] args) {

       
        int[][] sales = {
                {100, 80, 60},   
                {120, 70, 50},   
                {90,  60, 40},   
                {110, 85, 55},  
                {95,  75, 45}    
        };

        int days = 5;
        int products = 3;

        // Loop through each product (column)
        for (int p = 0; p < products; p++) {

            int total = 0;

            // Add sales for all 5 days
            for (int d = 0; d < days; d++) {
                total += sales[d][p];
            }

            // Print result based on total
            System.out.println("Product " + (p + 1) + " Total Sales: " + total);

            if (total >= 500) {
                System.out.println("Target Achieved");
            } 
            else if (total >= 300) {
                System.out.println("Average Performance");
            } 
            else {
                System.out.println("Needs Improvement");
            }

            System.out.println(); // space line
        }
    }
}

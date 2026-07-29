public class Shoe {

    public static void main(String[] args) {

        String[] Brands = {"NIKE", "ADIDAS", "REEBOK"};
        String[] Quarter = {"Q1", "Q2", "Q3", "Q4"};
        int[][] sales = {{100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175}};

        int[] total = new int[3];
        double[] average = new double[3];
        int[] min = new int[3];
        int[] max = new int[3];


        for (int col = 0; col < 3; col++) {

            min[col] = sales[0][col];
            max[col] = sales[0][col];

            for (int row = 0; row < 4; row++) {
                total[col] += sales[row][col];

                if (sales[row][col] < min[col]) {
                    min[col] = sales[row][col];
                }

                if (sales[row][col] > max[col]) {
                    max[col] = sales[row][col];
                }
            }

            average[col] = (double) total[col] / 4;
        }

        // Display Output
        System.out.println("ULTIMATE SHOE SALES");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s%-10s%-10s%-10s%n",
                "QUARTER", "NIKE", "ADIDAS", "REEBOK");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < 4; i++) {
            System.out.printf("%-10s%-10d%-10d%-10d%n",
                    Quarter[i],
                    sales[i][0],
                    sales[i][1],
                    sales[i][2]);
        }

        System.out.println("-------------------------------------------------------------");

        System.out.printf("%-10s%-10d%-10d%-10d%n",
                "TOTAL:", total[0], total[1], total[2]);

        System.out.printf("%-10s%-10.1f%-10.1f%-10.1f%n",
                "AVERAGE:", average[0], average[1], average[2]);

        System.out.printf("%-10s%-10d%-10d%-10d%n",
                "MIN:", min[0], min[1], min[2]);

        System.out.printf("%-10s%-10d%-10d%-10d%n",
                "MAX:", max[0], max[1], max[2]);

        System.out.println("-------------------------------------------------------------");
    }
}
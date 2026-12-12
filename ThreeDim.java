import java.util.Scanner;

public class ThreeDim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String answer;

        do {
            int[][][] threeDim = new int[2][2][2];
            int total = 0;
            int count = 0;

            System.out.println("Enter the values for 3D array:");
            
            // input values 
            for (int L = 0; L < threeDim.length; L++) {
                
                System.out.println("Layer[" + L + "]:");
                        
                        for (int r = 0; r < threeDim[L].length; r++) {
                            for (int c = 0; c < threeDim[L][r].length; c++) {
                                System.out.print("Element[" + L + "][" + r + "][" + c + "]: ");
                                threeDim[L][r][c] = sc.nextInt();

                                total += threeDim[L][r][c];
                                count++;

                            }
                        }
                    }
                
                            // display total and count
                            System.out.println("Array has " + count + " number of elements.");
                            System.out.println("The total is: " + total);

                            // ask user

                            System.out.println("Do you want to try again? [Y/N]: ");
                            answer = sc.next();

                            
            
                 } while (answer.equalsIgnoreCase("Y"));
                           System.out.println("Program terminated");


                            
                            

        }
    }
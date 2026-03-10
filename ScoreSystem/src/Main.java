import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        int[] scores = new int[5];

        for(int i = 0; i < scores.length; i++){
                takeScores(scores, i);
        }

        printScores(scores);
        computeAverage(scores);
        findHighLow(scores);

    }

    public static void takeScores(int[] scores, int index){
        System.out.println("Enter the number of '"+ (index + 1) +"' score");
        Scanner kbd = new Scanner(System.in);
        scores[index] = kbd.nextInt();

    }
    public static void printScores(int[] scores){
        System.out.print("Scores: ");
        for(int score : scores){
            System.out.print(score + " ");
        }
        System.out.println("\n");

    }
    public static void computeAverage(int[] scores){

        float sum = 0;
        for(int score: scores){
            sum += score;
        }
        float average = sum / scores.length;
        System.out.print("Average: ");
        System.out.print(average + "\n");
    }
    public static void findHighLow(int[] scores){

        for(int i = 0; i < scores.length-1; i++){
            for(int j = 0; j < scores.length-1-i; j++){ //[5,4,3,2,1]
                    if(scores[j]>scores[j+1]){// 5> 4 then switch
                        int temp = scores[j];
                        scores[j] = scores[j+1];
                        scores[j+1] = temp;
                    }
            }

        }
        System.out.print("Sorted: ");
        for(int score : scores){
            System.out.print(score + " " );
        }
        System.out.println("\n" + "Highest: " + scores[4]);
        System.out.println("Lowest: " + scores[0]);

    }

}
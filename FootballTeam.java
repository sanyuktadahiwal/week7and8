import java.util.Random;
public class FootballTeam {
    public static int[] generateHeights(int size, int minHeight, int maxHeight) {
        int[] heights = new int[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            heights[i] = random.nextInt(maxHeight - minHeight + 1) + minHeight;
        }
        return heights;
    }
    public static int calculateSum(int[] heights) {
        int sum = 0;
        for (int height : heights) {
            sum += height;
        }
        return sum;
    }
    public static double calculateMean(int[] heights){
        return (double) calculateSum(heights) / heights.length;
    }
    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int height : heights) {
            if (height < shortest) {
                shortest = height;
            }
        }
        return shortest;
    }
    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int height : heights) {
            if (height > tallest) {
                tallest = height;
            }
        }
        return tallest;
    }
    public static void main(String[] args) {
        int size = 11; // Number of players in a football team
        int minHeight = 150; // Minimum height in cm
        int maxHeight = 250; // Maximum height in cm

        int[] heights = generateHeights(size, minHeight, maxHeight);
        System.out.println("Heights of the football team:");
        for (int height : heights) {
            System.out.println(height + " cm");
        }

        int sum = calculateSum(heights);
        double mean = calculateMean(heights);
        int shortest = findShortest(heights);
        int tallest = findTallest(heights);

        System.out.println("\nTotal height of the team: " + sum + " cm");
        System.out.println("Average height of the team: " + mean + " cm");
        System.out.println("Shortest player: " + shortest + " cm");
        System.out.println("Tallest player: " + tallest + " cm");
    }
}
public class AppKey {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // Create a variable to store our team number
        int teamNumber = 4859;

        // Create a variable to store our team name
        String teamName = "The CyBears";

        // Create a variable to store our robot name
        String robotName = "Shrimp Scampi";

        // Create a variable to store the current match time
        double currentMatchTime = 70; // in seconds

        // Create a variable to store whether our robot is ready to climb
        // Hint (true/false)
        boolean readyToClimb = false;

        /* if the current match time is past 67.5 seconds,
         * and the robot is ready to climb, 
         * 
         * then print a statement or set of statements listing acknowleding our climbing
         * include robot name, team name, and team number variables
         * 
         * if either condition is not met, then print a statement declaring the reason.
         */
        if (currentMatchTime >= 67.5 && readyToClimb) {
            
            System.out.println(robotName + " (created by " + teamName + ": " + teamName + ") is starting to climb!");
            System.out.println("Good Job Team: " + teamNumber);

        } else if (!readyToClimb) {
            
            System.out.println("Shrimp Scampi doesn't feel like climbing right now.");

        } else {
            
            System.out.println("Current match time (" + currentMatchTime + "s) is too early to climb");

        }

    }
}

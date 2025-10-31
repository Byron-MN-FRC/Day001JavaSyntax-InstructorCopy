import java.util.TreeMap;

public class Debug1Key {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to the Arena!");
        
        /* 
         * code should run with no errors
         * 
         * the print statement inside the if statement should run
         * 
         * the second print statement should say 65
         * 
         * the third should say 65.5
         */

        // Store our squad code
        double percentOfMatchesWon = 3.0;
        
        // Store our squad title
        String team4859 = "The Cybears (lowercase b)";

        // Store our machine alias
        String machineAlias = "Insomnolence";

        // Store the seconds left in the round
        double secondsLeft = 65.0;

        // Store if our machine is powered up for defense
        // Hint: true or false
        boolean defenseReady = false;
        
        // Check if defenseReady is false and print Minecraft sleep quote
        if (defenseReady == false) {
            System.out.println("You may not rest now, [" + machineAlias + "] is nearby");
        }
        
        // this line of code does not need to change. 
        TreeMap<String, Integer> map = new TreeMap<String, Integer>();

        // should print 65
        System.out.println(secondsLeft);

        secondsLeft += .5;
        
        // should print 65.5
        System.out.println(secondsLeft);

    }
}

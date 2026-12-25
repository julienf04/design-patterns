package abstractFactory;

import abstractFactory.branch.Branch;
import abstractFactory.branch.impl.*;

public class App {
    public static void main(String[] args) {

        // We configure the system to use the Modern Branch.
        // If we're in a Cowboy or Aesthetic, we can change it very easy.
        // Actually, we might read a configuration file to improve this, but this is just an example
        String currentBranch = "ModernBranch";
        Branch branch;

        if (currentBranch.equalsIgnoreCase("ModernBranch")) {
            branch = new ModernBranch();
        }
        else if (currentBranch.equalsIgnoreCase("CowboyBranch")) {
            branch = new CowboyBranch();
        }
        else if (currentBranch.equalsIgnoreCase("AestheticBranch")) {
            branch = new AestheticBranch();
        }
        else {
            System.out.println("Invalid branch. Please try again with an existing branch.");
            return;
        }

        // Now we can add new cloths based on the branch style.

        // Adding a new t-shirt based on the branch style.
        branch.AddNewTshirt();
        // Adding new pants based on the branch style.
        branch.AddNewPants();
        // Adding a new sneaker based on the branch style.
        branch.AddNewSneaker();
    }
}

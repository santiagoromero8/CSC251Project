import java.util.Scanner;
import java.io.File;
 
public class PolicyDemo 
{   
   public static void main(String[] args)
   {
      try
      {
         File policyFile = new File("PolicyInformation.txt");
         Scanner fileScanner = new Scanner(policyFile);
 
         while (fileScanner.hasNextLine())
         {
            // Read the next line as the policy number
            String policyNumber = fileScanner.nextLine().trim();
 
            
            if (policyNumber.isEmpty())
               continue;
 
            // Read the remaining 7 
            String providerName  = fileScanner.nextLine().trim();
            String firstName     = fileScanner.nextLine().trim();
            String lastName      = fileScanner.nextLine().trim();
            int    age           = Integer.parseInt(fileScanner.nextLine().trim());
            String smokingStatus = fileScanner.nextLine().trim();
            double height        = Double.parseDouble(fileScanner.nextLine().trim());
            double weight        = Double.parseDouble(fileScanner.nextLine().trim());
 
            // Create a Policy object 
            Policy policy = new Policy(policyNumber, providerName, firstName, lastName,
                                       age, smokingStatus, height, weight);
 
            // Display information for this Policy
            System.out.println("Policy Number: "                + policy.getPolicyNumber());
            System.out.println("Provider Name: "                + policy.getProviderName());
            System.out.println("Policyholder's First Name: "    + policy.getFirstName());
            System.out.println("Policyholder's Last Name: "     + policy.getLastName());
            System.out.println("Policyholder's Age: "           + policy.getAge());
            System.out.println("Policyholder's Smoking Status: "+ policy.getSmokingStatus());
            System.out.println("Policyholder's Height: "        + policy.getHeight() + " inches");
            System.out.println("Policyholder's Weight: "        + policy.getWeight() + " pounds");
            System.out.printf ("Policyholder's BMI: %.2f%n",     policy.getBMI());
            System.out.printf ("Policy Price: $%.2f%n",          policy.getPrice());
            System.out.println();
         }
 
         fileScanner.close();
      }
      catch (FileNotFoundException e)
      {
         System.out.println("Error: PolicyInformation.txt was not found.");
         System.exit(1);
      }
   }
}
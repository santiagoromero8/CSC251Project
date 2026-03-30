public class Policy {

   
    private int policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    // No-arg constructor
    public Policy() {
        policyNumber = 0;
        providerName = "";
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }

    // Constructor with arguments
    public Policy(int pNumber, String pName, String fName, String lName,
                  int pAge, String smokeStatus, double pHeight, double pWeight) {
        policyNumber = pNumber;
        providerName = pName;
        firstName = fName;
        lastName = lName;
        age = pAge;
        smokingStatus = smokeStatus;
        height = pHeight;
        weight = pWeight;
    }

    // Setters
    public void setPolicyNumber(int pNumber) {
        policyNumber = pNumber;
    }

    public void setProviderName(String pName) {
        providerName = pName;
    }

    public void setFirstName(String fName) {
        firstName = fName;
    }

    public void setLastName(String lName) {
        lastName = lName;
    }

    public void setAge(int pAge) {
        age = pAge;
    }

    public void setSmokingStatus(String smokeStatus) {
        smokingStatus = smokeStatus;
    }

    public void setHeight(double pHeight) {
        height = pHeight;
    }

    public void setWeight(double pWeight) {
        weight = pWeight;
    }

    // Getters
    public int getPolicyNumber() {
        return policyNumber;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getSmokingStatus() {
        return smokingStatus;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    //  calculate BMI
    public double calculateBMI() {
        return (weight * 703) / (height * height);
    }

    //  calculate Policy Price
    public double calculatePolicyPrice() {
        double price = 600.0;

        // Age fee
        if (age > 50) {
            price += 75;
        }

        // Smoking fee
        if (smokingStatus.equalsIgnoreCase("smoker")) {
            price += 100;
        }

        // BMI fee
        double bmi = calculateBMI();
        if (bmi > 35) {
            price += (bmi - 35) * 20;
        }

        return price;
    }
}
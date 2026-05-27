public class Taxpayer {
    static String governmentName;
    static double basicExemptionLimit;

    String taxpayerName;
    double annualIncome;
    double taxRate;

    public Taxpayer() {
        this.taxpayerName = "Unknown";
        this.annualIncome = 0.0;
        this.taxRate = 0.0;
    }

    public Taxpayer(String taxpayerName, double annualIncome) {
        this.taxpayerName = taxpayerName;
        this.annualIncome = annualIncome;
        this.taxRate = 10.0;
    }

    public Taxpayer(String taxpayerName, double annualIncome, double taxRate) {
        this.taxpayerName = taxpayerName;
        this.annualIncome = annualIncome;
        this.taxRate = taxRate;
    }

    public double calculateTax() {
        double taxableIncome = this.annualIncome - basicExemptionLimit;
        if (taxableIncome <= 0) {
            return 0.0;
        }
        return taxableIncome * (this.taxRate / 100.0);
    }

    public double calculateTax(double rebate) {
        double finalTax = this.calculateTax() - rebate;
        if (finalTax < 0) {
            return 0.0;
        }
        return finalTax;
    }

    public String compareTax(Taxpayer other) {
        double myTax = this.calculateTax();
        double otherTax = other.calculateTax();

        if (myTax > otherTax) {
            return this.taxpayerName;
        } else if (otherTax > myTax) {
            return other.taxpayerName;
        }
        return "Equal";
    }

    public static Taxpayer searchTaxpayer(Taxpayer[] taxpayers, String name) {
        if (taxpayers == null || name == null) {
            return null;
        }
        for (int i = 0; i < taxpayers.length; i++) {
            if (taxpayers[i] != null && taxpayers[i].taxpayerName.equalsIgnoreCase(name)) {
                return taxpayers[i];
            }
        }
        return null;
    }
}
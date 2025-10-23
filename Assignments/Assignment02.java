class FooCorporation {
    public static void TotalPay(double hours, double basePay) {
        double totalPay;
        if (basePay < 8) {
            System.out.println("Error: Votre salaire horaire est trop bas");
        } else if (hours <= 40) {
            totalPay = hours * basePay;
            System.out.println("Votre salaire est " + totalPay);
        } else if (hours > 40 && hours <= 60) {
            totalPay = 40 * basePay + 1.5 * basePay * (hours - 40);
            System.out.println("Votre salaire est " + totalPay); 
        } else {
            System.out.println("Reposez-vous!");
        }
    }

    public static void main(String[] args) {
        TotalPay(35, 7.5);
        TotalPay(47, 8.2);
        TotalPay(73, 10);
    }
}
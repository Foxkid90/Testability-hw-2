public class Main {
    public static void main(String[] args) {

        bmiService service = new bmiService();

        int weightKG = 98;
        double heightM = 1.87;

        int index = service.calculate(weightKG, heightM);

        System.out.println(index);

    }
}
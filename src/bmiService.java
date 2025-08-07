public class bmiService {

    public int calculate(int weightKG, double heightM) {

        double index = weightKG / heightM / heightM;
        return (int) index;
    }
}

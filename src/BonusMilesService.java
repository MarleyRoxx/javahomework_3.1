public class BonusMilesService {

    public int calculate(int price) {
        int milesPerRuble = 20;
        int bonusMiles = price / milesPerRuble;
        return bonusMiles;
    }
}

package lostagent.sensitivityenhancer;

public class SensitivityCalculator {

public static double calculateDegreesPerCount(double cpi, double cmper360) {
    double cpc = cpi / 2.54;
    double countsper360 = cmper360 * cpc;
    double degreesPerCount = 360 / countsper360;
    return degreesPerCount;
}

public static double calculateCubed(double cpi, double cmper360) {
    return calculateDegreesPerCount(cpi, cmper360) / 1.2;

}

}
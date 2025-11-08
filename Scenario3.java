import java.util.Random;

public class Scenario3 {
    public static void main(String[] args) {
        Random rn=new Random();
        int indDays=1000000;
        int[] probabilities={40,30,20,10};
        int sunnydays=0;
        int cloudydays=0;
        int rainydays=0;
        int stormydays=0;
        for(int i=0;i<indDays;i++){
            int probabilities1=rn.nextInt(100)+1;
            if(probabilities1<=probabilities[0]){
                sunnydays++;
            }else if(probabilities1<=probabilities[0]+probabilities[1]){
                cloudydays++;
            } else if (probabilities1 <= probabilities[0] + probabilities[1] + probabilities[2]) {
                rainydays++;
            }else{
                stormydays++;
            }
        }
        float SunnyPercentage=(sunnydays/1000000f)*100f;
        float CloudyPercentage=(cloudydays/1000000f)*100f;
        float RainyPercentage=(rainydays/1000000f)*100f;
        float StormyPercentage=(stormydays/1000000f)*100f;
        System.out.printf("The percantage of the sunny days= %.2f", SunnyPercentage);
        System.out.println(" ");
        System.out.printf("The percentage of the cloudy days= %.2f ", CloudyPercentage);
        System.out.println(" ");
        System.out.printf("The percentage of the rainy days= %.2f ", RainyPercentage);
        System.out.println(" ");
        System.out.printf("The percentage of the stormy days= %.2f ", StormyPercentage);
        System.out.println(" ");
        System.out.println("Number of the sunny days: "+ sunnydays);
        System.out.println("Number of the cloudy days: "+ cloudydays);
        System.out.println("Number of the rainy days: "+ rainydays);
        System.out.println("Number of the stormy days: "+ stormydays);
    }
}

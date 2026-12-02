import org.junit.jupiter.api.Test;

public class FoodTest {

//    @Test
//    public void nonsenseTest(){
//        Food food = Food.MONDAY;
//
//
//    }

    public static void main (String...args){
        String morning = Food.MONDAY.getMorningFood();
        String evening = Food.MONDAY.getEveningFood();

        System.out.println("Monday Morning: " + morning);
        System.out.println("Monday Evening: " + evening);

    }


}

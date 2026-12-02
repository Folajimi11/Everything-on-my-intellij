//import java.util.ArrayList;
//
//public class StringCount {
//
//    public static String encode(String name){
//        ArrayList<String> items = new ArrayList<String>();
//        for(int index = 0; index < name.length(); index++){
//            int counter = 1;
//            for(int count = index + 1; count < name.length(); count++) {
//                if (name.charAt(index) != name.charAt(count)) {
//                    items.add(String.valueOf(name.charAt(index)));
//                    break;
//                }
//                else{
//                    counter++;
//                    items.add(String.valueOf(name.charAt(index)));
//                    items.add(String.valueOf(counter));
//                }
//            }
//        }
//        return String.join("",items);
//    }
//
//    public static  void main(String...args) {
//        System.out.print(encode("abbc"));
//    }
//}


//import java.util.ArrayList;
//
//public class StringCount {
//    public static String encode(String name) {
//        ArrayList<String> items = new ArrayList<String>();
//        int index = 0;
//        while (index < name.length()) {
//            int counter = 1;
//            for (int count = index + 1;
//                 count < name.length(); count++) {
//                if (name.charAt(index) == name.charAt(count)) {
//                    counter++;
//                } else {
//                    break;
//                }
//            }
//            items.add(String.valueOf(name.charAt(index)));
//            if (counter > 1) {
//                items.add(String.valueOf(counter));
//            }
//            index += counter;
//        }
//        return String.join("", items);
//    }
//    public static void main(String... args) {
//        System.out.println(encode("abbc"));
//    }
//}

public class StringCount{
    public static String encode(String name){
        String result = "";
        for(int index = 0; index < name.length(); index++){
            boolean counter = false;

            for(int count = 0; count < index; count++){
                if(name.charAt(index) == name.charAt(count)){
                    counter = true;
                    break;
                }
            }
            if(counter){
                continue;
            }
            int counted = 0;
            for(int counts = 0; counts < name.length(); counts++){
                if(name.charAt(index) == name.charAt(counts)){
                    counted++;
                }
            }
           result += name.charAt(index) + "" + counted;
        }
        return  result;
    }
    public static void main(String... args) {
        System.out.println(encode("abbc"));
    }
}
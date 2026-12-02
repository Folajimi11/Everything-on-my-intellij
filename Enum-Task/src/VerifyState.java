public class VerifyState {


    public String check(String state) {
        String zoneFound = "";

       for(GeoPoliticalZone zones : GeoPoliticalZone.values()){

           for(String eachState : zones.getZone()){
               if(eachState.equalsIgnoreCase(state)){
                    zoneFound = zones.toString();
               }
           }

       }

       if(zoneFound.isEmpty()) throw new IllegalArgumentException("State Not Found");

       return zoneFound;
    }
}

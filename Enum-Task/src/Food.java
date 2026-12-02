public enum Food {
    MONDAY("eba","rice" ),
    TUESDAY("rice", "eba"),
    WEDNESDAY("eba", "rice"),
    THURSDAY("rice", "eba"),
    FRIDAY("eba", "rice"),
    SATURDAY("rice", "eba"),
    SUNDAY("eba", "rice");

    private final String morningFood;
    private final String eveningFood;
    Food(String morningFood, String eveningFood) {
        this.morningFood = morningFood;
        this.eveningFood = eveningFood;
    }

    public String getMorningFood(){
        return morningFood;
    }
    public String getEveningFood(){
        return eveningFood;
    }
}

interface Vechile{
    void engine();
    void fuelType();

   
}

interface Car extends Vechile {
    static String vechile = "car";

   

    static String vechileName(){
        return vechile;
    }

}

interface Bike extends Vechile{
    static String vechile = "bike";

    static String vechileName(){
        return vechile;
    }

    
}






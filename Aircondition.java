public class Aircondition{

    static String status = "off";
    static int temperature = 0;

    public static void main(String... args){


}

public static String turnOn(String input){
    if(input.equalsIgnoreCase("on")){
        temperature = 16;
    }
return "AC is on";
}

public static int increaseTemperature(){

    
    if(temperature == 30){
        temperature = temperature;
    }else{

    temperature++;
    }

    return temperature;
}

public static int decreaseTemperature(){

//    temperature--;

   if(temperature ==16 ){
   temperature = temperature;      
    }else{
    temperature--;
    }
        return temperature;
}


}

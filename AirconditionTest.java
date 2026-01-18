import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AirconditionTest{

@Test
public void checkIfDefaultIsOff(){
String status = Aircondition.status;

assertEquals("off",status);

}

@Test
public void  checkIfACIsTurningOn(){

String status = Aircondition.turnOn("on");

assertEquals("AC is on",status);


}

@Test
public void checkIfTemperatureIncrease(){

Aircondition.turnOn("on");

int temperature = Aircondition.increaseTemperature();
assertEquals(17,temperature);
}

@Test
public void checkIfTemperatureDecreaseBeyond(){

Aircondition.turnOn("on");

int temperature = Aircondition.decreaseTemperature();
assertEquals(16,temperature);
}


@Test
public void checkIfTemperatureDecrease(){
int temperature = 0;
 Aircondition.turnOn("on");
for(int count = 1; count<=4;count++){
    temperature = Aircondition.increaseTemperature();
    }
temperature = Aircondition.decreaseTemperature();
assertEquals(19,temperature);

}


@Test
public void checkIfTemperatureIncreaseBeyondThirty(){

Aircondition.turnOn("on");

int temperature = 0;
for(int count = 16; count<=30;count++){
    temperature = Aircondition.increaseTemperature();
    }
assertEquals(30,temperature);
}


}

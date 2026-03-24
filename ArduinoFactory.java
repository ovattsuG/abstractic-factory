class TemperaturaArduino implements SensorTemperatura {
    public void lerTemperatura() {
        System.out.println("Temperatura lida pelo Arduino");
    }
}

class LuzArduino implements SensorLuz {
    public void lerLuz() {
        System.out.println("Luz lida pelo Arduino");
    }
}

public class ArduinoFactory implements SensorFactory {

    public SensorTemperatura criarSensorTemperatura() {
        return new TemperaturaArduino();
    }

    public SensorLuz criarSensorLuz() {
        return new LuzArduino();
    }
}
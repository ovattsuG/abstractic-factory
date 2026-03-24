class TemperaturaESP32 implements SensorTemperatura {
    public void lerTemperatura() {
        System.out.println("Temperatura lida pelo ESP32");
    }
}

class LuzESP32 implements SensorLuz {
    public void lerLuz() {
        System.out.println("Luz lida pelo ESP32");
    }
}

public class ESP32Factory implements SensorFactory {

    public SensorTemperatura criarSensorTemperatura() {
        return new TemperaturaESP32();
    }

    public SensorLuz criarSensorLuz() {
        return new LuzESP32();
    }
}
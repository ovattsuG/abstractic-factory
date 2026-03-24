public class Main {
    public static void main(String[] args) {

       
        SensorFactory fabrica = new ArduinoFactory();
       

        SensorTemperatura temp = fabrica.criarSensorTemperatura();
        SensorLuz luz = fabrica.criarSensorLuz();

        temp.lerTemperatura();
        luz.lerLuz();
    }
}
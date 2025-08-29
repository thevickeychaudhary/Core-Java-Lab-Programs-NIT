package InterFace_Test;

import java.util.function.Function;

public class SensorData
{
    private double temperature;
    private double humidity;
    
    public SensorData(double temperature, double humidity) 
    {
        this.temperature = temperature;
        this.humidity = humidity;
    }
    public double getTemperature()
    {
        return temperature;
    }
    public void setTemperature(double temperature)
    {
        this.temperature = temperature;
    }
    public double getHumidity() 
    {
        return humidity;
    }
    
    public void setHumidity(double humidity) 
    {
        this.humidity = humidity;
    }
    
    
    public static void main(String[] args) 
    {
        
        SensorData sensor = new SensorData(28.5, 65.0);   
        Function<SensorData, Double> getTemperature = SensorData::getTemperature;
 
        double temperature = getTemperature.apply(sensor);
        System.out.printf("Temperature: %.2f\n", temperature);
    
        double threshold = 26.0;
        Function<Double, Boolean> isAboveThreshold = temp -> temp > threshold;

        boolean result = isAboveThreshold.apply(temperature);
        System.out.printf("Is temperature above threshold (%.2f)? %b\n", threshold, result);
    }
}

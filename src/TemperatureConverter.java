import java.util.Scanner; 

public class TemperatureConverter {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        // Step 1: Get temperature and unit from the user
		        
		        System.out.print("Enter the temperature value for converting: ");
		        double temperature = sc.nextDouble();

		        System.out.print("Enter the unit (C for Celsius, F for Fahrenheit, K for Kelvin): ");
		        char unit = sc.next().toUpperCase().charAt(0);
		        
		        // Step 2: Perform conversions to exact proper temperature scales input given by user
		        
		        switch (unit) {
		            case 'C':
		                double CToF = (temperature * 9 / 5) + 32;  // Celsius to Fahrenheit
		                double CToK = temperature + 273.15;        // Celsius to Kelvin
		                System.out.printf("%.2f °C = %.2f °F\n", temperature, CToF);
		                System.out.printf("%.2f °C = %.2f K\n", temperature, CToK);
		                break;

		            case 'F':
		                double FToC = (temperature - 32) * 5 / 9;  // Fahrenheit to Celsius
		                double FToK = FToC + 273.15;             // Fahrenheit to Kelvin
		                System.out.printf("%.2f °F = %.2f °C\n", temperature, FToC);
		                System.out.printf("%.2f °F = %.2f K\n", temperature, FToK);
		                break;

		            case 'K':
		                double KToC = temperature - 273.15;        // Kelvin to Celsius
		                double KToF = (KToC * 9 / 5) + 32;        // Kelvin to Fahrenheit
		                System.out.printf("%.2f K = %.2f °C\n", temperature, KToC);
		                System.out.printf("%.2f K = %.2f °F\n", temperature, KToF);
		                break;

		            default:
		                System.out.println("Invalid unit entered. Please use C, F, or K.");
		        }

		        sc.close();

	}

}


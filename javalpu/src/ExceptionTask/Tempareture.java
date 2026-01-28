package ExceptionTask;

public class Tempareture {
	public static void main(String[] args) {
		int temp=870;
		try {
			check(temp);
		}
		catch(TemperatureOutOfRangeException t){
			System.out.println(t.getMessage());
		}
	}
	public static void check(int temp) throws TemperatureOutOfRangeException{
			if(temp>-50 && temp<100) {
				System.out.println("The temperature is : "+temp);
				}
			else {
				throw new TemperatureOutOfRangeException("This is not under given temp");
				}
			}
}
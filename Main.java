package AlarmClock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Main {
    
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime=null;
        LocalDateTime alarmDateTime=null;
        while (alarmTime==null) {
            try {
                System.out.print("Enter time in (HH:mm:ss): ");
                String inputTime=input.nextLine().trim();
                alarmTime=LocalTime.parse(inputTime,formatter);

                System.out.println("Alarm set for: "+alarmTime);

                alarmDateTime=LocalDateTime.of(LocalDate.now(),alarmTime);

                if(!LocalDateTime.now().isBefore(alarmDateTime)){
                    alarmDateTime=alarmDateTime.plusDays(1);
                }
           
            } 
            catch (java.time.format.DateTimeParseException e) {
                System.out.println("invalid format. Use HH:MM:SS");
            }
        }
      
        Alarm alarm = new Alarm(alarmDateTime);
        Thread thread = new Thread(alarm);
        thread.start();
        

       
    }
   
    
}

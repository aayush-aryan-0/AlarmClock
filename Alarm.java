package AlarmClock;

import java.time.LocalDateTime;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Alarm implements Runnable {

    private LocalDateTime alarmDateTime;
    private static final Scanner INPUT= new Scanner(System.in);

    Alarm(LocalDateTime alarmDateTime){
        this.alarmDateTime=alarmDateTime;
    }

    @Override
    public void run(){
        
       while(LocalDateTime.now().isBefore(alarmDateTime)){
        try{
            Thread.sleep(1000);
            LocalDateTime now=LocalDateTime.now();
            System.out.printf("\r%02d:%02d:%02d",now.getHour(),now.getMinute(),now.getSecond());
            
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        catch(Exception e){
            System.out.println(e);
        }
       }
       
       playSound();

     
    }
    
    void playSound(){
         try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(Alarm.class.getResource("/AlarmClock/resources/alarm1.wav"))) {

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("\nAlarm ringing. Press ENTER to stop.");
            INPUT.nextLine();
            clip.close();
        } 
        catch (Exception e) {
           System.out.println(e);
        }

    }
}

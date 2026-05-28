import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock implements Runnable {
    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner sc;

    AlarmClock(LocalTime alarmTime,String filePath,Scanner sc){
        this.alarmTime=alarmTime;
        this.filePath=filePath;
        this.sc=sc;
    }
    @Override
    public void run() {

        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);

                LocalTime now=LocalTime.now();

                System.out.printf("\r%02d:%02d:%02d",
                        now.getHour(),
                        now.getMinute(),
                        now.getSecond());

            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }
        }
        System.out.println("\n*Alarm noises**");
        playSound(filePath);
    }
    private void playSound(String filePath) {

        File audioFile = new File(filePath);

        try (AudioInputStream audioStream =
                     AudioSystem.getAudioInputStream(audioFile)) {

            Clip clip = AudioSystem.getClip();

            clip.open(audioStream);

            clip.loop(Clip.LOOP_CONTINUOUSLY);

            System.out.println("\nPress Enter to stop the alarm...");
            sc.nextLine();

            clip.stop();
            clip.close();

        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("Audio file format is not supported");
        }
        catch (LineUnavailableException e) {
            System.out.println("Audio is not available");
        }
        catch (IOException e) {
            System.out.println("Error reading audio file");
        }
    }
}
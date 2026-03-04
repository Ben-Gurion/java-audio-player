import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========AUDIO PLAYER==========");

        String audioPath = "src/Pufino - Enlivening.wav";
        File audioFile = new File(audioPath);

        // Use the modern try if a class implements the autoclose interface

        try(Scanner scanner = new Scanner(System.in);
        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile)){

            // Load the controls
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);

            char selection = ' ';
            while (!(selection == 'Q')){
                printMenu();
                selection = scanner.next().toUpperCase().charAt(0);

                switch (selection){
                    case 'P' ->  clip.start();
                    case 'S' ->  clip.stop();
                    case 'R' ->  {
                        clip.setMicrosecondPosition(0); clip.start(); // Reset then Start
                    }
                    case 'Q' ->  clip.close();
                    default -> System.out.println("Invalid Selection!");
                }
            }

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported Audio Format");
        } catch (IOException e) {
            System.out.println("Could not play audio!");
        } catch (LineUnavailableException e) {
            System.out.println("Audio is not available");
        } finally {
            System.out.println("Bye!");
        }

    }

    static void printMenu(){
        System.out.println("MENU");
        System.out.println("P = Play");
        System.out.println("S = Stop");
        System.out.println("R = Reset");
        System.out.println("Q = Quit");
        System.out.print("Enter Selection: ");
    }
}
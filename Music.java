package com.Music;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Music {

	public static void main(String[] args) {



		String filePath="C:\\Users\\movesh m\\eclipse-workspace\\MusicProject\\src\\Resource\\Lose-My-Mind-PagalWorld.wav";

		File file = new File(filePath);

		try(Scanner scan = new Scanner(System.in);
			AudioInputStream audioStream= AudioSystem.getAudioInputStream(file)) {

			Clip clip=AudioSystem.getClip(); 
			clip.open(audioStream);

			
		
			String response ="";
			
			while(!response.equals("Q")) {
				
				System.out.println("P = Play");
				System.out.println("S = Stop");
				System.out.println("R = Reset");
				System.out.println("Q = Quit");
				System.out.println("Enter your Choice: ");
				
				response=scan.next().toUpperCase();
				
				switch(response) {
				
				case "P" -> clip.start();
				case "S" -> clip.stop();
				case "R" -> clip.setMicrosecondPosition(0);
				case "Q" -> clip.close();
				
				default -> System.out.println("Invalid Choice");
				
				}
				
			}

		}
		catch(FileNotFoundException e) {
			System.out.println("Not found");
		}
		catch(IOException e) {
			System.out.println("Something Went Wrong");
		} catch (UnsupportedAudioFileException e) {
			System.out.println("unsupported file");
		} catch (LineUnavailableException e) {
			System.out.println("Unable to access audio");
		}
		finally {
			System.out.println("!Bye");
		}
	}

}

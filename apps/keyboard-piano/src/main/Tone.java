package main;

import javax.sound.sampled.*;

public class Tone {

    public static void play(double frequency) {
        try {
            float sampleRate = 44100;
            byte[] buffer = new byte[1];
            AudioFormat format = new AudioFormat(sampleRate, 8, 1, true, false);
            SourceDataLine line = AudioSystem.getSourceDataLine(format);

            line.open(format);
            line.start();

            for (int i = 0; i < sampleRate / 4; i++) {
                double angle = i / (sampleRate / frequency) * 2.0 * Math.PI;
                buffer[0] = (byte) (Math.sin(angle) * 127);
                line.write(buffer, 0, 1);
            }

            line.drain();
            line.stop();
            line.close();

        } catch (Exception e) {
            System.out.println("Error playing sound.");
        }
    }
}


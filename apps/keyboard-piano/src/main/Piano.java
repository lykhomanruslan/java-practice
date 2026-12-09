package main;

public class Piano {

    public static void showKeyMapping() {
        System.out.println("Piano Keys Mapping:\n");
        System.out.println("a = C  (261.63 Hz)");
        System.out.println("s = D  (293.66 Hz)");
        System.out.println("d = E  (329.63 Hz)");
        System.out.println("f = F  (349.23 Hz)");
        System.out.println("g = G  (392.00 Hz)");
        System.out.println("h = A  (440.00 Hz)");
        System.out.println("j = B  (493.88 Hz)");
        System.out.println("k = High C  (523.25 Hz)");
        System.out.println();
    }

    public static void playNote(char key) {
        // Make it robust: allow uppercase input too
        key = Character.toLowerCase(key);

        if (key == 'a') {
            System.out.println("Playing note: C (261.63 Hz)");
            Tone.play(261.63);
        } else if (key == 's') {
            System.out.println("Playing note: D (293.66 Hz)");
            Tone.play(293.66);
        } else if (key == 'd') {
            System.out.println("Playing note: E (329.63 Hz)");
            Tone.play(329.63);
        } else if (key == 'f') {
            System.out.println("Playing note: F (349.23 Hz)");
            Tone.play(349.23);
        } else if (key == 'g') {
            System.out.println("Playing note: G (392.00 Hz)");
            Tone.play(392.00);
        } else if (key == 'h') {
            System.out.println("Playing note: A (440.00 Hz)");
            Tone.play(440.00);
        } else if (key == 'j') {
            System.out.println("Playing note: B (493.88 Hz)");
            Tone.play(493.88);
        } else if (key == 'k') {
            System.out.println("Playing note: High C (523.25 Hz)");
            Tone.play(523.25);
        }
    }

    public static void playSequence(String input) {
        for (int i = 0; i < input.length(); i++) {
            char key = input.charAt(i);
            playNote(key);
        }
    }
}

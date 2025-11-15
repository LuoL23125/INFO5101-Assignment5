public class Thread1 extends Thread {
    private FilePlayer player = new FilePlayer();

    public void run() {
        try {
            // Play "do" at 0ms
            player.play("sounds/do.wav");
            System.out.println("do");

            sleep(2000);  // Wait for do to finish + re to finish, then play "mi" at 2000ms
            player.play("sounds/mi.wav");
            System.out.println("mi");

            sleep(2000);  // Wait for mi to finish + fa to finish, then play "sol" at 4000ms
            player.play("sounds/sol.wav");
            System.out.println("sol");

            sleep(2000);  // Wait for sol to finish + la to finish, then play "si" at 6000ms
            player.play("sounds/si.wav");
            System.out.println("si");

            sleep(1000);  // Wait for si to finish + gap, then play "do-octave" at 7000ms
            player.play("sounds/do-octave.wav");
            System.out.println("do-octave");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
public class Thread2 extends Thread {
    private FilePlayer player = new FilePlayer();

    public void run() {
        try {
            sleep(1000);  // Wait for "do" to finish, then play "re" at 1000ms
            player.play("sounds/re.wav");
            System.out.println("re");

            sleep(2000);  // Wait for re to finish + mi to finish, then play "fa" at 3000ms
            player.play("sounds/fa.wav");
            System.out.println("fa");

            sleep(2000);  // Wait for fa to finish + sol to finish, then play "la" at 5000ms
            player.play("sounds/la.wav");
            System.out.println("la");

            sleep(2000);  // Wait for la to finish + si to finish, then play final "do-octave" at 7000ms
            // Note: This creates a harmony with Thread1's do-octave
            // If you want them separate, change this to sleep(3000)
            player.play("sounds/do-octave.wav");
            System.out.println("do-octave");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
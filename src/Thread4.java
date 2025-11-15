public class Thread4 extends Thread {
    private FilePlayer player = new FilePlayer();

    public void run() {
        try {
            // 等待Thread1播放前四个音符 "do do sol sol"
            sleep(2000);

            // 播放 "la la"
            player.play("sounds/la.wav");
            System.out.println("Thread2: la");
            sleep(500);

            player.play("sounds/la.wav");
            System.out.println("Thread2: la");
            sleep(500);

            // 等待Thread1播放 "sol"
            sleep(500);

            // 播放 "fa fa"
            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            // 等待Thread1播放 "mi mi"
            sleep(1000);

            // 播放 "re re"
            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            // 等待Thread1播放 "do sol sol"
            sleep(1500);

            // 中间段第一次: 播放 "fa fa"
            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            // 等待Thread1播放 "mi mi"
            sleep(1000);

            // 播放 "re"
            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            // 等待Thread1播放 "sol sol"
            sleep(1000);

            // 中间段第二次: 播放 "fa fa"
            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            // 等待Thread1播放 "mi mi"
            sleep(1000);

            // 播放 "re"
            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            // 等待Thread1播放 "do do sol sol"
            sleep(2000);

            // 最后一段: 播放 "la la"
            player.play("sounds/la.wav");
            System.out.println("Thread2: la");
            sleep(500);

            player.play("sounds/la.wav");
            System.out.println("Thread2: la");
            sleep(500);

            // 等待Thread1播放 "sol"
            sleep(500);

            // 播放 "fa fa"
            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            player.play("sounds/fa.wav");
            System.out.println("Thread2: fa");
            sleep(500);

            // 等待Thread1播放 "mi mi"
            sleep(1000);

            // 播放 "re re"
            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            player.play("sounds/re.wav");
            System.out.println("Thread2: re");
            sleep(500);

            // 歌曲结束

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
public class Thread3 extends Thread {
    private FilePlayer player = new FilePlayer();

    public void run() {
        try {
            // 第一段: "do do sol sol" - Thread1负责
            player.play("sounds/do.wav");
            System.out.println("Thread1: do");
            sleep(500);

            player.play("sounds/do.wav");
            System.out.println("Thread1: do");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "la la"
            sleep(1000);

            // 播放 "sol"
            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "fa fa"
            sleep(1000);

            // 播放 "mi mi"
            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            // 等待Thread2播放 "re re"
            sleep(1000);

            // 播放 "do"
            player.play("sounds/do.wav");
            System.out.println("Thread1: do");
            sleep(500);

            // 中间段第一次: "sol sol" 开始
            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "fa fa"
            sleep(1000);

            // 播放 "mi mi"
            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            // 等待Thread2播放 "re"
            sleep(500);

            // 中间段第二次: "sol sol"
            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "fa fa"
            sleep(1000);

            // 播放 "mi mi"
            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            // 等待Thread2播放 "re"
            sleep(500);

            // 最后一段: "do do sol sol"
            player.play("sounds/do.wav");
            System.out.println("Thread1: do");
            sleep(500);

            player.play("sounds/do.wav");
            System.out.println("Thread1: do");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "la la"
            sleep(1000);

            // 播放 "sol"
            player.play("sounds/sol.wav");
            System.out.println("Thread1: sol");
            sleep(500);

            // 等待Thread2播放 "fa fa"
            sleep(1000);

            // 播放 "mi mi"
            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            player.play("sounds/mi.wav");
            System.out.println("Thread1: mi");
            sleep(500);

            // 等待Thread2播放 "re re"
            sleep(1000);

            // 最后的 "do"
            player.play("sounds/do.wav");
            System.out.println("Thread1: do (Complete)");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
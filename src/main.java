public class main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Playing Part 1 ===");

            // 创建并启动Thread1和Thread2（音阶）
            Thread t1 = new Thread1();
            Thread t2 = new Thread2();

            t1.start();
            t2.start();

            // 等待Thread1和Thread2都完成
            t1.join();
            t2.join();

            System.out.println("\n=== Part 1 Complete ===");
            System.out.println("wait 2s...\n");


            Thread.sleep(2000);

            System.out.println("=== Start playing Twinkle Twinkle Little Star ===");

            // 创建并启动Thread3和Thread4（Twinkle Twinkle）
            Thread t3 = new Thread3();
            Thread t4 = new Thread4();

            t3.start();
            t4.start();

            // 等待Thread3和Thread4都完成
            t3.join();
            t4.join();

            System.out.println("\n=== Twinkle Twinkle Little Star Complete ===");
            System.out.println("All plays Over！");

        } catch (InterruptedException e) {
            System.out.println("Something went wrong");
            e.printStackTrace();
        }
    }
}
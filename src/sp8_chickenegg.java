public class sp8_chickenegg {
    public static void main(String[] args) {
        EggThread eggThread = new EggThread();
        ChickenThread chickenThread = new ChickenThread();
        eggThread.start();
        chickenThread.start();
        try {
            eggThread.join();
            chickenThread.join();
            if (eggThread.isAlive()) {
                System.out.println("Сначала появилась курица");
            } else {
                System.out.println("Сначала появилось яйцо");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
class ChickenThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Курочка");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class EggThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Яйцо");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
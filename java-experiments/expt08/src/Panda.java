public class Panda extends Thread {

    // 三个平台共用 10 个挂件和同一把锁。
    static int stock = 10;
    static final Object LOCK = new Object();

    public Panda(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (true) {
            // 检查库存、输出编号和扣减库存要一起完成。
            synchronized (LOCK) {
                if (stock > 0) {
                    System.out.println(getName() + " 卖出了第 " + stock + " 个冰墩墩");
                    stock--;
                } else {
                    System.out.println(getName() + "：冰墩墩已售罄");
                    break;
                }
            }

            // 先释放锁，再模拟下单耗时，让其他平台可以继续售卖。
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Panda panda1 = new Panda("官网");
        Panda panda2 = new Panda("直营店");
        Panda panda3 = new Panda("授权店");

        panda1.start();
        panda2.start();
        panda3.start();
    }
}

import java.util.ArrayList;

public class BankTest {
    
    public static void main(String[] args) {

        final BankAccount Balance = new BankAccount();
        final int numdeposite = 1;
        final int incrementsPerThread = 10000;
        final int numwithdraw = 1;
        //final int expectedValue = numThreads * incrementsPerThread;
         ArrayList<Thread> threads = new ArrayList<>();

        // 4. สร้างและเริ่มการทำงานของเทรด
        for (int i = 0; i < numdeposite; i++) {
            Thread deposite = new Thread(new Runnable() {
                @Override
                public void run() {
                    for (int j = 0; j < incrementsPerThread; j++) {
                        Balance.deposit(1);
                    }
                }
            });
            threads.add(deposite);
            deposite.start(); // สั่งให้เทรดเริ่มทำงาน
        }
            //ทำการถอนเงินออกจากbank account 
        for (int i = 0; i < numwithdraw; i++) {
            Thread withdraw = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    Balance.withdraw(1);
                }
            });
            threads.add(withdraw);
            withdraw.start();
        }
        
          // 5. รอให้ทุกเทรดทำงานจนเสร็จ
          for (Thread t : threads) {
            try {
                // .join() จะทำให้เทรดหลัก (main) หยุดรอจนกว่าเทรด t จะทำงานจบ
                t.join();
            } catch (InterruptedException e) {
                // InterruptedException เป็น Checked Exception ที่ต้องจัดการ
                e.printStackTrace();
            }
        }

        // 6. พิมพ์ผลลัพธ์สุดท้าย
        System.out.println("Final balance: " + Balance.getBalance());
        System.out.println("Expected balance: 0");
    }
        
    }
    


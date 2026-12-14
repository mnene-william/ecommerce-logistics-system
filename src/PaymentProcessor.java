

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent. Executors;

import java.util.concurrent.TimeUnit;

public class PaymentProcessor {

    private final ExecutorService paymentPool = Executors.newFixedThreadPool(3);

    private final InventoryManager inventory;

    private final BlockingQueue<CustomerOrder> warehouseQueue;

    private final DatabaseManager databaseManager = new DatabaseManager();


    public PaymentProcessor(InventoryManager inventory, BlockingQueue<CustomerOrder> warehouseQueue){

        this.inventory = inventory;
        this.warehouseQueue = warehouseQueue;





    }

    public void submitPayment(CustomerOrder order){


        paymentPool.submit(() -> {

            try{

                System.out.println("Currently processing payment for " + order.getOrderId() + "using " + Thread.currentThread().getName());


                Thread.sleep(600);

                boolean paymentSuccessful = Math.random() < 0.9;

                double productPrice = order.getProductId().equals("A") ? 1000.00 : 1500.00;

                double amount = productPrice * order.getQuantity();

                try {
                    databaseManager.savePayment(
                     order.getOrderId(),
                     amount,
                     paymentSuccessful ? "SUCCESSFUL" : "FAILED"
                    );
                } catch (java.sql.SQLException e) {
                     System.out.println("Failed to record payment in database.");
                     e.printStackTrace();
                }



                


                if(paymentSuccessful){


                    order.setStatus(CustomerOrder.OrderStatus.PAID);



                    warehouseQueue.put(order);

                    System.out.println("The Payment made had been successful: " + order.getOrderId());
                } 
                
                else{

                    order.setStatus( CustomerOrder.OrderStatus.FAILED);

                    inventory.releaseStock(order);

                    System.out.println("The Payment made had failed: " + order.getOrderId());




            
                }


            }

            catch(InterruptedException e) {

                Thread.currentThread(). interrupt();


                order.setStatus(CustomerOrder.OrderStatus.FAILED);

                inventory.releaseStock(order);


            }
        });
    }


    public void shutdown(){


        paymentPool.shutdown();

        try{

            if(!paymentPool.awaitTermination(2, TimeUnit.MINUTES)){

                paymentPool.shutdownNow();
            }
        }
        catch(InterruptedException e){

            Thread.currentThread().interrupt();

            paymentPool.shutdownNow();
        }
    }
}
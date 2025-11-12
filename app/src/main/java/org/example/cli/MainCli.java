package org.example.cli;

import org.example.service.CliCommandsService;
import org.example.service.ProductService;

public class MainCli {
    private final CliCommandsService service;
    private final ProductService productService;
//    private OrderService orderService;

    public MainCli(){
         this.service = new CliCommandsService();
         this.productService = new ProductService();
        // OrderUseCases orderUseCases = new OrderUseCases();
    }

    public void menuMainCli(){
        boolean flag = true;

        while(flag){
            service.printLine("1. Products Menu");
            service.printLine("2. Order Menu");
            service.printLine("3. Exit");
            int choice = service.readInt("Select your option", 1, 3);
            if (choice == 1){
                ProductCli productCli = new ProductCli(productService);
                productCli.menuProductCli();
            } else if (choice == 2){
                service.printLine("Implementing feature");
            } else{
                flag = false;
            }
        }
    }
}

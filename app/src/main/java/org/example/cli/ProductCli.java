package org.example.cli;

import org.example.service.dto.CreateProductRequest;
import org.example.service.dto.ProductDto;
import org.example.service.CliCommandsService;
import org.example.service.ProductService;

import java.util.List;

public class ProductCli {
    private final ProductService productService;
    private final CliCommandsService service;

    public ProductCli(ProductService productService){
        this.productService = productService;
        this.service = new CliCommandsService();
    }

    private void menuAddNewProduct(){
        String name = service.readString("Name new product");
        service.printBlankLine();
        double price = service.readDouble("Price new product", 0.0, 10000000.00);
        service.printBlankLine();
        int stock = service.readInt("Stock new product", 0, 10000);
        service.printBlankLine();

        CreateProductRequest createProductRequest = new CreateProductRequest(name, price, stock);

        int id = productService.create(createProductRequest);
        service.printLine("New product ID: %d".formatted(id));
        service.printBlankLine();
    }

    private int getValidId(){
        int id = service.readInt("ID product", 0, 10000);
        service.printBlankLine();
        while (!productService.existsId(id)){
            service.printLine("Invalid ID! Try again");
            id = service.readInt("ID product", 0, 10000);
            service.printBlankLine();
        }
        return id;
    }

    private void renameProduct(){
        int id = getValidId();

        String name = service.readString("New name");
        service.printBlankLine();

        boolean finished = productService.rename(id, name);
        if (finished)
            service.printLine("Product name updated");
        else
            service.printLine("Product not updated. Check ID");
        service.printBlankLine();
    }

    private void changePrice(){
        int id = getValidId();

        double price = service.readDouble("Price update", 0.0, 10000000.00);
        service.printBlankLine();

        boolean finished = productService.changePrice(id, price);
        if (finished)
            service.printLine("Product updated");
        else
            service.printLine("Product not updated. Check ID");
        service.printBlankLine();
    }

    private void adjustStock(){
        int id = getValidId();

        int stock = service.readInt("New stock", 0, 10000);
        service.printBlankLine();

        boolean finished = productService.adjustStock(id, stock);
        if (finished)
            service.printLine("Product updated");
        else
            service.printLine("Product not updated. Check ID");
        service.printBlankLine();
    }

    private void removeProduct(){
        int id = getValidId();

        boolean finished = productService.delete(id);
        if (finished)
            service.printLine("Product removed");
        else
            service.printLine("Product not removed. Check ID");
        service.printBlankLine();
    }

    private void listAllProducts(){
        service.printLine("All Products List");
        List<ProductDto> products = productService.listAll();

        if (products.isEmpty()) {
            service.printLine("No products found.");
            return;
        }

        service.printLine("| ID |Name | Price | Stock |");
        service.printLine("-----------------------------");
        products.forEach(p ->
            service.printLine(String.format("| %d | %s | %.2f | %d |".formatted(p.id(), p.name(), p.price(), p.stock())))
        );
        service.printBlankLine();
    }

    private void callUseCase(int value){
        switch(value){
            case 1: // add new product
                menuAddNewProduct();
                break;
            case 2: // rename product
                renameProduct();
                break;
            case 3: // change price
                changePrice();
                break;
            case 4: // adjust stock
                adjustStock();
                break;
            case 5: // remove product
                removeProduct();
                break;
            default: // list products
                listAllProducts();
                break;
        }
    }

    public void menuProductCli(){
        boolean flag = true;

        while(flag) {
            service.printLine("1. Add new product");
            service.printLine("2. Rename product");
            service.printLine("3. Change price");
            service.printLine("4. Adjust stock");
            service.printLine("5. Remove product");
            service.printLine("6. List product");
            service.printLine("7. Return to main menu");
            service.printBlankLine();
            int choice = service.readInt("Select your option", 1, 7);
            if (choice == 7)
                flag = false;
            else callUseCase(choice);

        }
    }
}

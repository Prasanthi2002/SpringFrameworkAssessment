package model;

import java.time.LocalDate;

import firstspring.Product;

public class Purchase {
    private int purchaseId;
    private LocalDate purchaseDate;
    private Product product;

    public Purchase(int purchaseId, LocalDate purchaseDate, Product product) {
        this.purchaseId = purchaseId;
        this.purchaseDate = purchaseDate;
        this.product = product;
    }

    public void showPurchaseDetails() {
        System.out.println("Purchase ID   : " + purchaseId);
        System.out.println("Purchase Date : " + purchaseDate);
        product.showProductDetails();
    }
}
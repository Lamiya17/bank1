package com.example.bank;

import jakarta.persistence.*;

@Entity
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String custAcNo;
    private String cardNo;
    private String cardProduct;
    private String nameOnCard;
    private int cardBalance;

    public long getId() {
        return id;
    }
    public String getCustAcNo() {
        return custAcNo;
    }
    public String getCardNo() {
        return cardNo;
    }
    public String getCardProduct() {
        return cardProduct;
    }
    public String getNameOnCard() {
        return nameOnCard;
    }
    public int getCardBalance() {
        return cardBalance;
    }
    public void setId(long id) {
        this.id = id;
    }
    public void setCustAcNo(String custAcNo) {
        this.custAcNo = custAcNo;
    }
    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }
    public void setCardProduct(String cardProduct) {
        this.cardProduct = cardProduct;
    }
    public void setNameOnCard(String nameOnCard) {
        this.nameOnCard = nameOnCard;   }
    public void setCardBalance(int cardBalance) {
        this.cardBalance = cardBalance;}

}

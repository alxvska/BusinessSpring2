package org.barakholka.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.barakholka.enums.DealStatus;

public class Deal {

    private Long id;

    @NotNull(message = "Item id is mandatory")
    private Long itemId;

    @NotBlank(message = "Seller name is mandatory")
    private String sellerName;

    @NotBlank(message = "Buyer name is mandatory")
    private String buyerName;

    @NotNull(message = "Status is mandatory")
    private DealStatus status;

    @NotNull(message = "Agreed price is mandatory")
    @Positive(message = "Agreed price must be at least 1")
    private Double agreedPrice;

    public Deal(Long id, Long itemId, String sellerName, String buyerName,
                DealStatus status, Double agreedPrice) {
        this.id          = id;
        this.itemId      = itemId;
        this.sellerName  = sellerName;
        this.buyerName   = buyerName;
        this.status      = status;
        this.agreedPrice = agreedPrice;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getSellerName() { return sellerName; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }

    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }

    public DealStatus getStatus() { return status; }
    public void setStatus(DealStatus status){ this.status = status; }

    public Double getAgreedPrice(){ return agreedPrice; }
    public void setAgreedPrice(Double agreedPrice){ this.agreedPrice = agreedPrice; }
}

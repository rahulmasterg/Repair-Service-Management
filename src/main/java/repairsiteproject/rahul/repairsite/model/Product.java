package repairsiteproject.rahul.repairsite.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal mrp;

    @Column(name = "actual_price")
    private BigDecimal actualPrice;

    @Column(name = "coupon_code")
    private String couponCode;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // NEW FIELD (optional but useful)
    private String category;

    // ===============================
    // CONSTRUCTORS
    // ===============================

    public Product() {}

    public Product(Long id, String title, String description,
                   BigDecimal mrp, BigDecimal actualPrice,
                   String couponCode, String imageUrl, String category) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.mrp = mrp;
        this.actualPrice = actualPrice;
        this.couponCode = couponCode;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    // ===============================
    // GETTERS & SETTERS
    // ===============================

    public Long getId() { return id; }
    public void setId(Long id){this.id = id;}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getMrp() { return mrp; }
    public void setMrp(BigDecimal mrp) { this.mrp = mrp; }

    public BigDecimal getActualPrice() { return actualPrice; }
    public void setActualPrice(BigDecimal actualPrice) { this.actualPrice = actualPrice; }

    public String getCouponCode() { return couponCode; }
    public void setCouponCode(String couponCode) { this.couponCode = couponCode; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime dateTime){this.createdAt = dateTime;}

    // ===============================
    // HELPER METHODS (VERY USEFUL)
    // ===============================

    // Calculate discount %
    public int getDiscountPercentage() {
        if (mrp == null || actualPrice == null) return 0;

        return mrp.subtract(actualPrice)
                .multiply(BigDecimal.valueOf(100))
                .divide(mrp, 0, BigDecimal.ROUND_HALF_UP)
                .intValue();
    }

    // Check if product is on sale
    public boolean isOnSale() {
        return actualPrice != null && mrp != null
                && actualPrice.compareTo(mrp) < 0;
    }
}
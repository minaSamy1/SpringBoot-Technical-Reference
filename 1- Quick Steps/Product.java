
package Product.Model;

import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Product {

//    public Product(BigDecimal ProductId, String ProductName, BigDecimal ProductPrice, BigDecimal ProductQuantity) {
//        this.ProductId = ProductId;
//        this.ProductName = ProductName;
//        this.ProductPrice = ProductPrice;
//        this.ProductQuantity = ProductQuantity;
//    }

  

    public BigDecimal getProductId() {
        return ProductId;
    }

    public void setProductId(BigDecimal ProductId) {
        this.ProductId = ProductId;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String ProductName) {
        this.ProductName = ProductName;
    }

    public BigDecimal getProductPrice() {
        return ProductPrice;
    }

    public void setProductPrice(BigDecimal ProductPrice) {
        this.ProductPrice = ProductPrice;
    }

    public BigDecimal getProductQuantity() {
        return ProductQuantity;
    }

    public void setProductQuantity(BigDecimal ProductQuantity) {
        this.ProductQuantity = ProductQuantity;
    }
private BigDecimal ProductId;
    private String ProductName;
    private BigDecimal ProductPrice;
    private BigDecimal ProductQuantity;


   
}

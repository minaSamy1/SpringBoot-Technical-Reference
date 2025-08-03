/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Product.Services;

import Product.DAO.ProductDAO;
import Product.Model.Product;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/product")
public class ProductController {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    RowMapper<Product> rowmapper = (rs, rownum) -> {

        Product p = new Product();
        p.setProductId(rs.getBigDecimal("PRODUCT_ID"));
        p.setProductName(rs.getString("PRODUCT_NAME"));
        p.setProductPrice(rs.getBigDecimal("PRODUCT_PRICE"));
        p.setProductQuantity(rs.getBigDecimal("PRODUCT_QTY"));
        return p;
    };

    @GetMapping(value = "/GetProduct")
    public Product getOneProduct(@RequestParam int id ) {
        String query = "SELECT PRODUCT_ID,PRODUCT_NAME,PRODUCT_PRICE,PRODUCT_QTY FROM SENIOR_STOCK.PRODUCT where PRODUCT_ID =?";
        System.out.println(" /////////////////////////////  ");
        Product p = jdbcTemplate.queryForObject(query,new Object[]{id}, rowmapper);

        return p;
    }

    @GetMapping(value = "/AllProduct")
    public List<Product> GetAllProduct() {
        String query = "SELECT PRODUCT_ID,PRODUCT_NAME,PRODUCT_PRICE,PRODUCT_QTY FROM SENIOR_STOCK.PRODUCT";
        System.out.println(" /////////////////////////////  ");

        return jdbcTemplate.query(query, rowmapper);
    }

    @GetMapping(value = "/UpdateProduct")
    public String UpdateProduct(int id, int Price) {

        String sql = "update PRODUCT  set  PRODUCT_PRICE = ? where PRODUCT_ID =? ";
        int x = jdbcTemplate.update(sql, Price, id);
        return " Row Updated " + x;

    }

    @GetMapping(value = "/deleteProduct")
    public String deleteProductById(int id) {

        String sql = "delete PRODUCT  where PRODUCT_ID =? ";
        int x = jdbcTemplate.update(sql, id);
        return " Row Deleted " + x;

    }

    @GetMapping(value = "/addProduct")
    public String addProduct(@RequestBody Product p) {
        System.out.println(" >>>>>>>> "+p.getProductName());
            System.out.println(" >>>>>>>> "+p.getProductId());
        String sql = "INSERT INTO SENIOR_STOCK.PRODUCT (PRODUCT_ID, PRODUCT_NAME, PRODUCT_PRICE, PRODUCT_QTY)  VALUES (?, ?, ?, ?)";

        int x = jdbcTemplate.update(sql, p.getProductId(), p.getProductName(), p.getProductPrice(), p.getProductQuantity());
        return " Row Inserted " + x;

    }
    
     @GetMapping(value = "/addProduct2")
    public String addProduct2(Product p) {
   p.setProductId(new BigDecimal(5012));
   p.setProductName("JDBCTemp");
   p.setProductPrice(new BigDecimal(520));
    p.setProductQuantity(new BigDecimal(200));
        String sql = "INSERT INTO SENIOR_STOCK.PRODUCT (PRODUCT_ID, PRODUCT_NAME, PRODUCT_PRICE, PRODUCT_QTY)  VALUES (?, ?, ?, ?)";

        int x = jdbcTemplate.update(sql, p.getProductId(), p.getProductName(), p.getProductPrice(), p.getProductQuantity());
        return " Row Inserted " + x;

    }
}



int result = jdbcTemplate.queryForObject(
    "SELECT COUNT(*) FROM EMPLOYEE", Integer.class);



String SQL = "select CUSTOMER_PORTAL_PKG.GET_PART_ID ('"+policyRef+"',"+NationId+"') from dual";
int result = jdbcTemplateLife.queryForObject(SQL, Integer.class);
		
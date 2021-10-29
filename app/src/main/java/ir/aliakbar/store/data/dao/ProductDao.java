package ir.aliakbar.store.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import ir.aliakbar.store.data.entites.Product;

@Dao
public interface ProductDao {

    @Insert
    void insertAll(Product... products);

    @Query("SELECT * FROM Product WHERE name LIKE :str ORDER BY priority DESC, id DESC LIMIT 10 OFFSET :offset")
    List<Product> getProducts(String str, int offset);

    @Query("SELECT * FROM Product WHERE name LIKE :str ORDER BY priority DESC, price  ASC LIMIT 10 OFFSET :offset")
    List<Product> getProductsASC(String str, int offset);

    @Query("SELECT * FROM Product WHERE name LIKE :str ORDER BY priority DESC, price DESC LIMIT 10 OFFSET :offset")
    List<Product> getProductsDESC(String str, int offset);

    @Query("SELECT * FROM Product WHERE sellerId = :id")
    List<Product> getMyProducts(int id);

    @Query("DELETE FROM Product WHERE id = :id")
    void deleteProduct(int id);

    @Query("UPDATE Product SET price=:price, imagePath=:imgPath, `group`=:group, phoneNum=:phone, name = :name WHERE id=:id")
    void updateProduct(String name, String phone, String group, String imgPath, int price, int id);

    @Query("SELECT COUNT(*) FROM Product")
    int getProductsNum();

    @Query("SELECT SUM(price) FROM Product")
    int getPriceSum();

    @Query("UPDATE Product SET priority = :b WHERE id = :id")
    void setPriority(int id, boolean b);

}

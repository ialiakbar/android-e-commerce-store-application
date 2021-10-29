package ir.aliakbar.store.data.entites;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Product")
public class Product {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;

    public String group;

    public String imagePath;

    public String phoneNum;

    public String sellerUsername;

    public int price;

    public int sellerId;

    public boolean priority;

    public Product(String name, String group, String imagePath, String phoneNum, int price, int sellerId, String sellerUsername, boolean priority) {
        this.name = name;
        this.group = group;
        this.imagePath = imagePath;
        this.phoneNum = phoneNum;
        this.sellerUsername = sellerUsername;
        this.price = price;
        this.sellerId = sellerId;
        this.priority = priority;
    }
}

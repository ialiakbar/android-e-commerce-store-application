package ir.aliakbar.store.data.entites;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "User")
public class User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public int id;

    public String username;

    public String md5password;

    public String name;

    public String email;

    public String imagePath;

    public int productCount;

    public int loginCount;

    public boolean isGUser;

    public User(String username, String name, String email, String imagePath, String md5password, boolean isGUser) {
        this.username = username;
        this.name = name;
        this.email = email;
        this.imagePath = imagePath;
        this.md5password = md5password;
        this.isGUser = isGUser;
        productCount = 0;
        loginCount = 0;
    }
}

package ir.aliakbar.store.data;


import androidx.room.Database;
import androidx.room.RoomDatabase;

import ir.aliakbar.store.data.dao.ProductDao;
import ir.aliakbar.store.data.dao.UserDao;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.entites.User;

@Database(entities = {User.class, Product.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract ProductDao productDao();
}

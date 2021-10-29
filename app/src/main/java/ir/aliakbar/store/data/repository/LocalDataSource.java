package ir.aliakbar.store.data.repository;

import android.content.Context;

import androidx.room.Room;

import java.util.List;

import ir.aliakbar.store.data.AppDatabase;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.entites.User;

public class LocalDataSource {

    private AppDatabase db;

    public LocalDataSource(Context context) {
        db = Room.databaseBuilder(context, AppDatabase.class, "myDB").build();
    }

    public List<User> getAllUsers() {
        return db.userDao().getAll();
    }

    public void insertUser(User... users) {
        db.userDao().insertAll(users);
    }

    public List<User> getUserByUsername(String username) {
        return db.userDao().loadByUsername(username);
    }

    public int getLastUserId() {
        return db.userDao().getLastUserId();
    }

    public void updatePassword(String username, String email, String md5password) {
        db.userDao().updatePassword(username, email, md5password);
    }

    public void insertProduct(Product... products) {
        db.productDao().insertAll(products);
    }

    public List<Product> getProducts(String str, int offset, Boolean b) {
        String str2 = "%" + str + "%";
        if(b == null) {
            return db.productDao().getProducts(str2, offset);
        } else {
            if(b) {
                return db.productDao().getProductsASC(str2, offset);
            } else {
                return db.productDao().getProductsDESC(str2, offset);
            }
        }
    }

    public List<Product> getMyProducts(int id) {
        return db.productDao().getMyProducts(id);
    }

    public void deleteProduct(int id) {
        db.productDao().deleteProduct(id);
    }

    public void updateProduct(String name, String phone, String group, String imgPath, int price, int id) {
        db.productDao().updateProduct(name, phone, group, imgPath, price, id);
    }

    public int getProductsNum() {
        return db.productDao().getProductsNum();
    }

    public int getPriceSum() {
        return db.productDao().getPriceSum();
    }

    public int getUsersNum() {
        return db.userDao().getUsersNum();
    }

    public int getUsersLoginCount() {
        return db.userDao().getUsersLoginCount();
    }

    public List<User> getBestUser() {
        return db.userDao().getBestUser();
    }

    public void increaseLoginCount(int id) {
        db.userDao().increaseLoginCount(id);
    }

    public void increaseProductCount(int id) {
        db.userDao().increaseProductCount(id);
    }

    public void setPriority(int id, boolean b) {
        db.productDao().setPriority(id, b);
    }

}

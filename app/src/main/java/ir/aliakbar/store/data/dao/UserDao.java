package ir.aliakbar.store.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import ir.aliakbar.store.data.entites.User;

@Dao
public interface UserDao {
    @Query("SELECT * FROM User")
    List<User> getAll();

    @Query("SELECT * FROM User WHERE id IN (:userIds)")
    List<User> loadAllByIds(int[] userIds);

    @Insert
    void insertAll(User... users);

    @Delete
    void delete(User user);

    @Query("SELECT * FROM User WHERE username = :username")
    List<User> loadByUsername(String username);

    @Query("SELECT id FROM User ORDER BY id DESC LIMIT 1")
    int getLastUserId();

    @Query("UPDATE User SET md5password = (:md5password) WHERE username = (:username) AND email = (:email)")
    void updatePassword(String username, String email, String md5password);

    @Query("SELECT COUNT(*) FROM User")
    int getUsersNum();

    @Query("SELECT * FROM User ORDER BY productCount DESC LIMIT 1")
    List<User> getBestUser();

    @Query("SELECT SUM(loginCount) FROM User")
    int getUsersLoginCount();

    @Query("UPDATE User SET loginCount = loginCount + 1 WHERE id = :id")
    void increaseLoginCount(int id);

    @Query("UPDATE User SET productCount = productCount + 1 WHERE id = :id")
    void increaseProductCount(int id);

}

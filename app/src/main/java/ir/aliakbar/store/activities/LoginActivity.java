package ir.aliakbar.store.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Toast;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.login.LoginFragment;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
    }
}
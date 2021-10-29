package ir.aliakbar.store.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationView;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.aliakbar.store.R;
import ir.aliakbar.store.content.home.HomeFragment;
import ir.aliakbar.store.content.login.LoginFragment;
import ir.aliakbar.store.content.myProducts.MyProductsFragment;
import ir.aliakbar.store.data.repository.Repository;

public class HomeActivity extends AppCompatActivity {

    GoogleSignInClient mGoogleSignInClient;
    Toolbar toolbar;

    Repository repository;

    NavigationView navView;
    ImageView logout_btn;
    CircleImageView profile_iv;
    TextView profile_name, profile_email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        repository = Repository.getInstance(this);

        SignInButton signInButton = findViewById(R.id.signInBtn);
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        navView = findViewById(R.id.nvView);

        View view = navView.getHeaderView(0);

        profile_iv = view.findViewById(R.id.profile_iv);
        profile_name = view.findViewById(R.id.profile_name);
        profile_email = view.findViewById(R.id.profile_email);
        logout_btn = view.findViewById(R.id.logout_btn);

        logout_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                signOut();
            }
        });
        Uri uri = Uri.parse(repository.sharedPref.getString("image_path", ""));
        Picasso.get().load(uri).into(profile_iv);
        profile_name.setText(repository.sharedPref.getString("name", "null"));
        profile_email.setText(repository.sharedPref.getString("email","null"));



        toolbar = findViewById(R.id.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_home);
        NavController navController = navHostFragment.getNavController();

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        AppBarConfiguration appBarConfiguration =
                new AppBarConfiguration.Builder(navController.getGraph())
                        .setOpenableLayout(drawerLayout)
                        .build();
        NavigationUI.setupWithNavController(navView, navController);
        NavigationUI.setupWithNavController(toolbar, navController, appBarConfiguration);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if(repository.sharedPref.getBoolean("isAdmin", false))
            navView.getMenu().findItem(R.id.statisticsFragment).setVisible(true);
    }

    private void signOut() {
        repository.editor.putBoolean("isLoggedIn", false);
        boolean b = repository.editor.commit();
        if(b) {
            mGoogleSignInClient.signOut().addOnCompleteListener(this, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    // ...
                }
            });
            Toast.makeText(getApplicationContext(), "Logged out successfully", Toast.LENGTH_SHORT);
            startActivity(new Intent(getApplicationContext(), LoginActivity.class));
            finish();
        }

    }
}
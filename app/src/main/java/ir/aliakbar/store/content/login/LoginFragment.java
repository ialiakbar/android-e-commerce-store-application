package ir.aliakbar.store.content.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.activities.HomeActivity;
import ir.aliakbar.store.content.register.RegisterFragment;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class LoginFragment extends Fragment {
    private static final int RC_SIGN_IN = 1001;
    GoogleSignInClient mGoogleSignInClient;
    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;
    EditText usernameTV;
    EditText passwordTV;
    Repository repository;
    TextView errTv, gSignIn_btn_err, signup_tv, getHelp_tv;


    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);
        SignInButton signInButton = view.findViewById(R.id.signInBtn);



        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(getActivity(), gso);
        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                gSignIn();
            }
        });

        Button loginBtn = view.findViewById(R.id.login_btn);
        signup_tv = view.findViewById(R.id.tv_signup);
        usernameTV = view.findViewById(R.id.login_username_input);
        passwordTV = view.findViewById(R.id.login_password_input);
        errTv = view.findViewById(R.id.err_tv);
        gSignIn_btn_err = view.findViewById(R.id.gSignIn_btn_err);
        getHelp_tv = view.findViewById(R.id.getHep_tv);

        repository = Repository.getInstance(getContext());



        getHelp_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_loginFragment_to_helpFragment);
            }
        });

        signup_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(view).navigate(R.id.action_loginFragment_to_registerFragment);
            }
        });

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                login();
            }
        });

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        if(repository.sharedPref.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(getActivity(), HomeActivity.class));
            getActivity().finish();
        }
    }

    private void gSignIn() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        startActivityForResult(signInIntent, RC_SIGN_IN);
    }

    private void login() {
        repository.getUserByUsername(usernameTV.getText().toString(), new RepositoryCallback<List<User>>() {
            @Override
            public void onComplete(Result<List<User>> result) {
                if(result instanceof Result.Success) {
                    List<User> users = ((Result.Success<List<User>>) result).data;
                    if(users.size() > 0) {
                        User user = users.get(0);
                        if(user.md5password.equals(md5(passwordTV.getText().toString())) && !user.isGUser) {
                            if(!repository.sharedPref.getBoolean("isLoggedIn", false)) {
                                repository.editor.putString("username", user.username);
                                repository.editor.putInt("id", user.id);
                                repository.editor.putString("name", user.name);
                                repository.editor.putString("email", user.email);
                                repository.editor.putString("image_path", user.imagePath);
                                if(user.username.equals("admin"))
                                    repository.editor.putBoolean("isAdmin", true);
                                repository.increaseLoginCount(user.id, new RepositoryCallback<Void>() {
                                    @Override
                                    public void onComplete(Result<Void> result) {
                                        if(result instanceof Result.Success) {
                                            repository.editor.putBoolean("isLoggedIn", true);
                                            repository.editor.apply();
                                            startActivity(new Intent(getActivity(), HomeActivity.class));
                                        }
                                    }
                                });
                            }
                        } else {
                            errTv.setText("password or username is incorrect");
                        }
                    } else {
                        errTv.setText("Username not found");
                    }
                } else if(result instanceof Result.Error) {
                    errTv.setText("try");
                }
            }
        });

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        if (requestCode == RC_SIGN_IN) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            handleSignInResult(task);
        }
    }

    private void handleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount account = completedTask.getResult(ApiException.class);
            gSignInSuccess(account);
        } catch (ApiException e) {
            Toast.makeText(getActivity(), "signInResult:failed: " + e.getStatusCode(), Toast.LENGTH_SHORT).show();
            gSignInSuccess(null);
        }

    }

    private void gSignInSuccess(GoogleSignInAccount account) {
        if(account != null) {
            String username = account.getEmail().split("@")[0];
            Repository.getInstance(getContext()).getUserByUsername(username, new RepositoryCallback<List<User>>() {
                @Override
                public void onComplete(Result<List<User>> result) {
                    List<User> users;
                    if(result instanceof Result.Success) {
                        users = ((Result.Success<List<User>>) result).data;
                        if(users.size() > 0) {
                            User user = users.get(0);
                            if(user.isGUser) {
                                repository.editor.putString("username", user.username);
                                repository.editor.putInt("id", user.id);
                                repository.editor.putString("name", user.name);
                                repository.editor.putString("email", user.email);
                                repository.editor.putString("image_path", user.imagePath);
                                repository.increaseLoginCount(user.id, new RepositoryCallback<Void>() {
                                    @Override
                                    public void onComplete(Result<Void> result) {
                                        if(result instanceof Result.Success) {
                                            repository.editor.putBoolean("isLoggedIn", true);
                                            repository.editor.apply();
                                            startActivity(new Intent(getActivity(), HomeActivity.class));

                                        }
                                    }
                                });

                            }
                        } else {
                            Uri uri = account.getPhotoUrl();
                            String str = null;
                            if(uri != null) str = uri.toString();
                            RegisterFragment.signup(username, str, account.getEmail(), account.getDisplayName(), "", getContext(), true);
                            gSignIn_btn_err.setText("Signed up successfully.. tap again to sign in");
                        }
                    }
                }
            });
        }
    }


    public static String md5(String s) {
        try {
            // Create MD5 Hash
            MessageDigest digest = java.security.MessageDigest.getInstance("MD5");
            digest.update(s.getBytes());
            byte messageDigest[] = digest.digest();

            // Create Hex String
            StringBuffer hexString = new StringBuffer();
            for (int i=0; i<messageDigest.length; i++)
                hexString.append(Integer.toHexString(0xFF & messageDigest[i]));

            return hexString.toString();
        }catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return "";
    }
}
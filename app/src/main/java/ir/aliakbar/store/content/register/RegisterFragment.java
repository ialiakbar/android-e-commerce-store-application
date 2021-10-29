package ir.aliakbar.store.content.register;


import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.Navigation;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.login.LoginFragment;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

import static android.app.Activity.RESULT_OK;

public class RegisterFragment extends Fragment {

    Button signupBtn, pick_img;
    TextView username, email, fullName, password, cPassword, regLoginTv, regMsg, hiddTv;
    List<User> users;
    Repository repository;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        repository = Repository.getInstance(getContext());

        signupBtn = view.findViewById(R.id.signup_btn);
        username = view.findViewById(R.id.signup_username_input);
        fullName = view.findViewById(R.id.signup_name_input);
        email = view.findViewById(R.id.signup_email_input);
        password = view.findViewById(R.id.signup_password_input);
        cPassword = view.findViewById(R.id.signup_cpassword_input);
        regLoginTv = view.findViewById(R.id.reg_login_tv);
        regMsg = view.findViewById(R.id.reg_msg);
        pick_img = view.findViewById(R.id.reg_pick_img);
        hiddTv = view.findViewById(R.id.hidd_tv);


        pick_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent();
                i.setType("image/*");
                i.setAction(Intent.ACTION_OPEN_DOCUMENT);
                startActivityForResult(Intent.createChooser(i, "Select Picture"), 9000);
            }
        });



        regLoginTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_registerFragment_to_loginFragment);
            }
        });


        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(username.getText().toString().length() < 1) return;
                for(int i=0; i<users.size(); i++) {
                    if(users.get(i).username.equals(username.getText().toString())) {
                        Toast.makeText(getContext(), "Username invalid", Toast.LENGTH_LONG).show();
                        return;
                    }
                }
                String str = null;
                if(!hiddTv.getText().toString().equals(""))
                    str = hiddTv.getText().toString();

                if(password.getText().toString().equals(cPassword.getText().toString())) {
                    signup(username.getText().toString(), str, email.getText().toString(), fullName.getText().toString(), password.getText().toString(), getContext(), false);
                    Toast.makeText(getContext(),"Signup successfully...", Toast.LENGTH_LONG).show();
                    Navigation.findNavController(view).navigate(R.id.action_registerFragment_to_loginFragment);
                }
            }
        });


        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        updateUsersList();
    }

    public static void signup(String username, String imagePath, String email, String name, String password, Context context, boolean isGUser) {
        Repository.getInstance(context).insertUser(new RepositoryCallback<Void>() {
            @Override
            public void onComplete(Result<Void> result) {
                if(result instanceof Result.Success) {

                }
            }
        }, new User(username,name,email, imagePath, LoginFragment.md5(password), isGUser));
    }

    private void updateUsersList() {
        Repository.getInstance(getContext()).getUsers(new RepositoryCallback<List<User>>() {
            @Override
            public void onComplete(Result<List<User>> result) {
                if(result instanceof Result.Success)
                    users = ((Result.Success<List<User>>) result).data;
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 9000) {
                Uri selectedImageUri = data.getData();
                if (null != selectedImageUri) {
                    hiddTv.setText(selectedImageUri.toString());
                }
            }
        }
    }
}
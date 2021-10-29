package ir.aliakbar.store.content.help;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.login.LoginFragment;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class HelpFragment extends Fragment {

    View view;
    EditText username, email, password;
    TextView back2loginTv, resetMsgTv;
    Button resetBtn;
    Repository repository;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_help, container, false);

        username = view.findViewById(R.id.reset_username_et);
        email = view.findViewById(R.id.reset_email_et);
        password = view.findViewById(R.id.reset_password_et);
        resetBtn = view.findViewById(R.id.reset_btn);
        back2loginTv = view.findViewById(R.id.backToLogin);
        resetMsgTv = view.findViewById(R.id.reset_msg);



        repository = Repository.getInstance(getContext());

        back2loginTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_helpFragment_to_loginFragment);
            }
        });

        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                repository.getUserByUsername(username.getText().toString(), new RepositoryCallback<List<User>>() {
                    @Override
                    public void onComplete(Result<List<User>> result) {
                        List<User> users;
                        if(result instanceof Result.Success) {
                            users = ((Result.Success<List<User>>) result).data;
                            if(users.size() > 0) {
                                if(users.get(0).email.equals(email.getText().toString())) {
                                    repository.updatePassword(username.getText().toString(), email.getText().toString(), LoginFragment.md5(password.getText().toString()), new RepositoryCallback<Void>() {
                                        @Override
                                        public void onComplete(Result<Void> result) {
                                            if(result instanceof Result.Success) {
                                                resetMsgTv.setText("Password reset successfully! ");
                                                resetMsgTv.setTextColor(Color.GREEN);
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    }
                });
            }
        });

        return view;
    }
}

package ir.aliakbar.store.content.showUsers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class ShowUsersFragment extends Fragment {

    View view;

    RecyclerView recyclerView;

    List<User> users;

    Repository repository;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_show_users, container, false);

        repository = Repository.getInstance(getContext());

        recyclerView = view.findViewById(R.id.rv_show_users);

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();

        repository.getUsers(new RepositoryCallback<List<User>>() {
            @Override
            public void onComplete(Result<List<User>> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            users = ((Result.Success<List<User>>) result).data;
                            Toast.makeText(getContext(), Integer.toString(users.size()), Toast.LENGTH_SHORT).show();
                            recyclerView.setAdapter(new ShowUsersAdapter(users));
                            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                        }
                    });
                }
            }
        });
    }
}

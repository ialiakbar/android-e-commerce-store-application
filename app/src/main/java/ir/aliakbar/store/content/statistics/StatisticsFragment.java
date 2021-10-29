package ir.aliakbar.store.content.statistics;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.data.entites.User;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class StatisticsFragment extends Fragment {

    View view;
    TextView productNum, sumPrice, userNum, bestUser, totalLogin;
    Button showProducts, showUsers;

    Repository repository;


    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_statistics, container, false);

        productNum = view.findViewById(R.id.product_number_tv);
        sumPrice = view.findViewById(R.id.sum_products_price_tv);
        userNum = view.findViewById(R.id.users_number_tv);
        bestUser = view.findViewById(R.id.best_user_tv);
        totalLogin = view.findViewById(R.id.total_users_login_time_tv);
        showProducts = view.findViewById(R.id.go_to_home_btn);
        showUsers = view.findViewById(R.id.show_users_btn);

        repository = Repository.getInstance(getContext());

        showProducts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_statisticsFragment_to_homeFragment);
            }
        });

        showUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_statisticsFragment_to_showUsersFragment);
            }
        });

        repository.getProductsNum(new RepositoryCallback<Integer>() {
            @Override
            public void onComplete(Result<Integer> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            int n = ((Result.Success<Integer>) result).data;
                            productNum.setText(n + " Products");
                        }
                    });
                }
            }
        });

        repository.getPriceSum(new RepositoryCallback<Integer>() {
            @Override
            public void onComplete(Result<Integer> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            int sum = ((Result.Success<Integer>) result).data;
                            sumPrice.setText("Total price of products: " + sum);
                        }
                    });
                }
            }
        });

        repository.getUsersNum(new RepositoryCallback<Integer>() {
            @Override
            public void onComplete(Result<Integer> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            int n = ((Result.Success<Integer>) result).data;
                            userNum.setText(n + " users");
                        }
                    });
                }
            }
        });

        repository.getUsersLoginCount(new RepositoryCallback<Integer>() {
            @Override
            public void onComplete(Result<Integer> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            int count = ((Result.Success<Integer>) result).data;
                            totalLogin.setText("total login: " + count);
                        }
                    });
                }
            }
        });

        repository.getBestUser(new RepositoryCallback<List<User>>() {
            @Override
            public void onComplete(Result<List<User>> result) {
                if(result instanceof Result.Success) {
                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            List<User> users = ((Result.Success<List<User>>) result).data;
                            if(users.size() > 0) {
                                User user = users.get(0);
                                bestUser.setText("Best seller: " + user.username +" (" + user.productCount + " product)");
                            }
                        }
                    });
                }
            }
        });





        return view;
    }
}

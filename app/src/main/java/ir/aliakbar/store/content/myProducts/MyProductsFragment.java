package ir.aliakbar.store.content.myProducts;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.home.ProductsAdapter;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;


public class MyProductsFragment extends Fragment {

    View view;

    Repository repository;
    RecyclerView recyclerView;

    List<Product> products;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_my_products, container, false);

        repository = Repository.getInstance(getContext());
        recyclerView = view.findViewById(R.id.rv_my_products);

        products = new ArrayList<>();
        getMyProducts(repository.sharedPref.getInt("id", 100));
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));




        return view;
    }


    private void getMyProducts(int id) {
        repository.getMyProducts(id, new RepositoryCallback<List<Product>>() {
            @Override
            public void onComplete(Result<List<Product>> result) {
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(result instanceof Result.Success) {
                            products = ((Result.Success<List<Product>>) result).data;
                            recyclerView.setAdapter(new MyProductsAdapter(products));
                        } else {

                        }
                    }
                });
            }
        });
    }
}

package ir.aliakbar.store.content.home;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class HomeFragment extends Fragment {

    Repository repository;
    RecyclerView recyclerView;
    List<Product> products;
    ProductsAdapter productsAdapter;
    ImageView searchIcon;
    EditText searchBox;
    View view;


    int step = 1;
    int currentPosition = 0;
    boolean isLoading = false;




    FloatingActionButton fab_add, fab_refresh;
    Spinner home_spinner;

    Boolean b;

    NavigationView navigationView;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home, container, false);

        fab_add = view.findViewById(R.id.floating_action_button);
        fab_refresh = view.findViewById(R.id.floating_action_button2);

        repository = Repository.getInstance(getContext());

        recyclerView = view.findViewById(R.id.rv_home);
        searchBox = view.findViewById(R.id.search_box);
        searchIcon = view.findViewById(R.id.search_icon);
        home_spinner = view.findViewById(R.id.home_spinner);

        products = new ArrayList<>();
        productsAdapter = new ProductsAdapter(products);

        recyclerView.setAdapter(productsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        fab_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(view).navigate(R.id.action_homeFragment_to_insertProductFragment);
            }
        });

        home_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String str = home_spinner.getSelectedItem().toString();
                if(str.equals("Unsorted")) b = null;
                else if(str.equals("Highest price")) b = false;
                else  if(str.equals("Lowest price")) b = true;
                getProduct(searchBox.getText().toString(), 0, b);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        recyclerView.setOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull @NotNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if(recyclerView.getAdapter() != null) {
                    if(!isLoading) {
                        if(recyclerView.getAdapter().getItemCount() > 0) {
                            LinearLayoutManager llm = (LinearLayoutManager) recyclerView.getLayoutManager();
                            currentPosition = llm.findLastVisibleItemPosition();
                            if(currentPosition >= products.size() - 1) {
                                getProduct(searchBox.getText().toString(), products.size(), b);

                            }
                        }
                    }
                }

            }
            @Override
            public void onScrolled(@NonNull @NotNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
            }
        });


        searchIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(searchBox.getVisibility() == View.INVISIBLE) {
                    searchBox.setVisibility(View.VISIBLE);
                    searchIcon.setImageResource(R.drawable.ic_cancel_24);
                } else {
                    if(!searchBox.getText().toString().equals(""))
                        searchBox.setText("");
                    searchBox.setVisibility(View.INVISIBLE);
                    searchIcon.setImageResource(R.drawable.ic_search_24);
                }

            }
        });

        fab_refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getProduct(searchBox.getText().toString(), 0, b);
            }
        });


        searchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                getProduct(searchBox.getText().toString(), 0, b);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });


        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        b = null;
        getProduct("", 0, b);
    }

    private void getProduct(String str, int offset, Boolean isASC) {
        repository.getProducts(str, offset, isASC, new RepositoryCallback<List<Product>>() {
            @Override
            public void onComplete(Result<List<Product>> result) {
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(result instanceof Result.Success) {
                            if(offset == 0) {
                                products = ((Result.Success<List<Product>>) result).data;
                                recyclerView.setAdapter(new ProductsAdapter(products));
                            } else {
                                products.addAll(((Result.Success<List<Product>>) result).data);
                                recyclerView.setAdapter(new ProductsAdapter(products));
                                recyclerView.scrollToPosition(currentPosition);
                            }
                        } else {

                        }
                    }
                });
            }
        });
    }

}

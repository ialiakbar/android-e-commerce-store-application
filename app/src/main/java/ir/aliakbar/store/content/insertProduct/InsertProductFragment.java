package ir.aliakbar.store.content.insertProduct;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import org.jetbrains.annotations.NotNull;

import ir.aliakbar.store.R;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

import static android.app.Activity.RESULT_OK;

public class InsertProductFragment extends Fragment {

    View view;
    ImageView testImg;
    Button insertSaveBtn, pickImgBtn;
    TextView hiddenTv;
    EditText name, phone, price;
    Spinner spinner;


    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_insert_product, container, false);

        insertSaveBtn = view.findViewById(R.id.insert_save_btn);
        pickImgBtn = view.findViewById(R.id.pick_img_btn);
        hiddenTv = view.findViewById(R.id.hidden_img_tv);
        name = view.findViewById(R.id.product_name_et);
        phone = view.findViewById(R.id.product_phone_et);
        price = view.findViewById(R.id.product_price_et);
        spinner = view.findViewById(R.id.spinner);



        pickImgBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent();
                i.setType("image/*");
                i.setAction(Intent.ACTION_OPEN_DOCUMENT);
                startActivityForResult(Intent.createChooser(i, "Select Picture"), 2002);
            }
        });

        insertSaveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Product product = new Product(name.getText().toString(), spinner.getSelectedItem().toString(), hiddenTv.getText().toString(), phone.getText().toString(), Integer.parseInt(price.getText().toString()),
                                        Repository.getInstance(getContext()).sharedPref.getInt("id", -1),
                                        Repository.getInstance(getContext()).sharedPref.getString("username", ""), false);
                Repository.getInstance(getContext()).insertProduct(new RepositoryCallback<Void>() {
                    @Override
                    public void onComplete(Result<Void> result) {
                        if(result instanceof Result.Success) {
                            Repository.getInstance(getContext()).increaseProductCount(Repository.getInstance(getContext()).sharedPref.getInt("id", -1), new RepositoryCallback<Void>() {
                                @Override
                                public void onComplete(Result<Void> result) {
                                    if(result instanceof Result.Success) {
                                        getActivity().runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(getContext(), "Product added successfully!", Toast.LENGTH_SHORT).show();
                                                Navigation.findNavController(view).navigate(R.id.action_insertProductFragment_to_homeFragment);
                                            }
                                        });
                                    }
                                }
                            });
                        }
                            hiddenTv.setVisibility(View.VISIBLE);
                    }
                }, product);
            }
        });


        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 2002) {
                Uri selectedImageUri = data.getData();
                if (null != selectedImageUri) {
                    hiddenTv.setText(selectedImageUri.toString());
                }
            }
        }
    }
}

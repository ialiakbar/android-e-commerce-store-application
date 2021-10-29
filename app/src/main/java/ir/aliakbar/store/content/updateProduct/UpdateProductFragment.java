package ir.aliakbar.store.content.updateProduct;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.jetbrains.annotations.NotNull;

import ir.aliakbar.store.R;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

import static android.app.Activity.RESULT_OK;

public class UpdateProductFragment extends Fragment {


    View view;

    TextView name, phone, price, hidden_tv;

    Spinner group;

    Button saveBtn, pickImgBtn;


    int id;


    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_update_product, container, false);

        Bundle bundle = this.getArguments();

        name = view.findViewById(R.id.update_name_et);
        phone = view.findViewById(R.id.update_phone_et);
        group = view.findViewById(R.id.UpdateSpinner);
        price = view.findViewById(R.id.update_price_et);
        saveBtn = view.findViewById(R.id.update_save_btn);
        pickImgBtn = view.findViewById(R.id.update_pick_img_btn);
        hidden_tv = view.findViewById(R.id.update_hidden_img_tv);

        name.setText(bundle.getString("name"));
        phone.setText(bundle.getString("phone"));
        group.setPrompt(bundle.getString("group"));
        price.setText(Integer.toString(bundle.getInt("price")));
        hidden_tv.setText(bundle.getString("imagePath"));
        id = bundle.getInt("id");

        pickImgBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.setType("image/*");
                startActivityForResult(Intent.createChooser(intent, "Select Picture"), 1380);
            }
        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Repository.getInstance(getContext()).updateProduct(name.getText().toString(), phone.getText().toString(), group.getSelectedItem().toString(), hidden_tv.getText().toString(), Integer.parseInt(price.getText().toString()), id, new RepositoryCallback<Void>() {
                    @Override
                    public void onComplete(Result<Void> result) {
                        if(result instanceof Result.Success) {
                            getActivity().runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    hidden_tv.setText("Updated successfully...");
                                    hidden_tv.setVisibility(View.VISIBLE);
                                }
                            });
                        }
                    }
                });
            }
        });


        return view;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1380) {
                Uri selectedImageUri = data.getData();
                if (null != selectedImageUri) {
                    hidden_tv.setText(selectedImageUri.toString());
                }
            }
        }
    }
}

package ir.aliakbar.store.content.showProduct;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import ir.aliakbar.store.R;

public class ShowProductFragment extends Fragment {

    View view;
    String name, sellerName, phone, imagePath, group;
    int price;

    TextView name_tv, sellerName_tv, phone_tv, group_tv, price_tv;
    ImageView imageView;

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull @NotNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_show_product, container, false);


        name_tv = view.findViewById(R.id.show_name);
        sellerName_tv = view.findViewById(R.id.show_seller);
        phone_tv = view.findViewById(R.id.show_phone);
        imageView = view.findViewById(R.id.show_image);
        group_tv = view.findViewById(R.id.show_group);
        price_tv = view.findViewById(R.id.show_price);


        Bundle bundle = this.getArguments();
        if(bundle != null) {
            name = bundle.getString("name");
            sellerName =bundle.getString("sellerName");
            phone = bundle.getString("phone");
            imagePath = bundle.getString("imagePath");
            group = bundle.getString("group");
            price = bundle.getInt("price");

            name_tv.setText( "Name: " + name);
            sellerName_tv.setText("Seller username: @" + sellerName);
            phone_tv.setText("Phone: " + phone);
            Picasso.get().load(Uri.parse(imagePath)).into(imageView);
            group_tv.setText("Product Group: " + group);
            price_tv.setText("Price: $" + Integer.toString(price));

            phone_tv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent call = new Intent(Intent.ACTION_DIAL);
                    call.setData(Uri.parse("tel:" + phone));
                    startActivity(call);
                }
            });

        } else {

        }

        return view;
    }
}

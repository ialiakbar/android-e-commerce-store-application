package ir.aliakbar.store.content.myProducts;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.home.HomeFragment;
import ir.aliakbar.store.content.insertProduct.InsertProductFragment;
import ir.aliakbar.store.content.showProduct.ShowProductFragment;
import ir.aliakbar.store.content.updateProduct.UpdateProductFragment;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.repository.Repository;
import ir.aliakbar.store.data.repository.RepositoryCallback;
import ir.aliakbar.store.data.repository.Result;

public class MyProductsAdapter extends RecyclerView.Adapter<MyProductsAdapter.ViewHolder> {

    List<Product> mProducts;

    MyProductsAdapter(List<Product> products) {
        mProducts = products;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);
        View productView = inflater.inflate(R.layout.item_product, parent, false);
        ViewHolder viewHolder = new ViewHolder(productView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        Product product = mProducts.get(position);
        ImageView imageView = holder.imageView;
        TextView title_tv = holder.title_tv;
        TextView author_tv = holder.author_tv;
        Picasso.get().load(product.imagePath).into(imageView);
        title_tv.setText(product.name);
        author_tv.setText(Integer.toString(product.sellerId));


        Bundle bundle = new Bundle();
        bundle.putString("name", product.name);
        bundle.putString("sellerName", product.sellerUsername);
        bundle.putString("phone", product.phoneNum);
        bundle.putString("imagePath", product.imagePath);
        bundle.putString("group", product.group);
        bundle.putInt("price", product.price);
        bundle.putInt("id", product.id);


        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ShowProductFragment showProductFragment = new ShowProductFragment();

                showProductFragment.setArguments(bundle);
                AppCompatActivity activity = (AppCompatActivity) v.getContext();
                activity.getSupportFragmentManager().beginTransaction().replace(R.id.myProducts_fragment, showProductFragment).addToBackStack(null).commit();
            }
        });

        holder.buttonViewOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AppCompatActivity activity = (AppCompatActivity) view.getContext();
                //creating a popup menu
                PopupMenu popup = new PopupMenu(holder.author_tv.getContext(), holder.buttonViewOption);
                //inflating menu from xml resource
                popup.inflate(R.menu.popup_menu);
                //adding click listener
                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {

                        if(item.getItemId() == R.id.product_delete) {
                            Repository.getInstance(view.getContext()).deleteProduct(product.id, new RepositoryCallback<Void>() {
                                @Override
                                public void onComplete(Result<Void> result) {
                                    if(result instanceof Result.Success) {
                                        activity.runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                mProducts.remove(position);
                                                notifyDataSetChanged();
                                                Toast.makeText(view.getContext(), "DELETED!", Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    }
                                }
                            });
                            return true;
                        } else if(item.getItemId() == R.id.product_update) {
                            UpdateProductFragment updateProductFragment = new UpdateProductFragment();
                            updateProductFragment.setArguments(bundle);
                            activity.getSupportFragmentManager().beginTransaction().replace(R.id.myProducts_fragment, updateProductFragment).addToBackStack(null).commit();
                            return true;
                        }
                        return false;
                    }
                });
                //displaying the popup
                popup.show();

            }
        });

    }

    @Override
    public int getItemCount() {
        return mProducts.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView title_tv, author_tv, buttonViewOption;

        public ViewHolder(@NonNull @NotNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.product_imgv);
            title_tv = itemView.findViewById(R.id.title_tv);
            author_tv = itemView.findViewById(R.id.author_tv);
            buttonViewOption = itemView.findViewById(R.id.tvOptions);
        }
    }
}

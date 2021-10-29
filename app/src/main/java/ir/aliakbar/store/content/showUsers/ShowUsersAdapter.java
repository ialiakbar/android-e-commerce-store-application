package ir.aliakbar.store.content.showUsers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.content.home.ProductsAdapter;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.entites.User;

public class ShowUsersAdapter extends RecyclerView.Adapter<ShowUsersAdapter.ViewHolder> {

    List<User> mUsers;

    ShowUsersAdapter(List<User> users) {
        mUsers = users;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);
        View productView = inflater.inflate(R.layout.item_user, parent, false);
        ViewHolder viewHolder = new ViewHolder(productView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolder holder, int position) {
        User user = mUsers.get(position);
        ImageView imageView = holder.imageView;
        TextView name_tv = holder.name_tv;
        TextView username_tv = holder.username_tv;
        Picasso.get().load(user.imagePath).placeholder(R.drawable.ic_launcher_foreground).into(imageView);
        name_tv.setText(user.name);
        username_tv.setText(user.username);
    }

    @Override
    public int getItemCount() {
        return mUsers.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView name_tv, username_tv;

        public ViewHolder(@NonNull @NotNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.user_imgv);
            name_tv = itemView.findViewById(R.id.name_tv);
            username_tv = itemView.findViewById(R.id.username_tv);
        }
    }

}
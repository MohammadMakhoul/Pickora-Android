package com.example.project_1.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.project_1.R;
import com.example.project_1.model.Product;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends ArrayAdapter<Product> {
    public interface OnAddListener {
        void onAdd(Product product);
    }

    private final OnAddListener listener;

    public ProductAdapter(Context context, List<Product> products, OnAddListener listener) {
        super(context, 0, products);
        this.listener = listener;
    }

    @Override
    public View getView(int position, View recycledView, ViewGroup parent) {
        View view = recycledView;
        if (view == null) {
            view = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_product, parent, false);
        }

        Product product = getItem(position);
        ImageView image = view.findViewById(R.id.productImage);
        TextView name = view.findViewById(R.id.productName);
        TextView description = view.findViewById(R.id.productDescription);
        TextView price = view.findViewById(R.id.productPrice);
        Button addButton = view.findViewById(R.id.addButton);

        image.setImageResource(resolveImage(product.imageName));
        name.setText(product.name);
        description.setText(product.description);
        price.setText(String.format(Locale.US, "%,.2f JOD", product.price));
        addButton.setOnClickListener(button -> listener.onAdd(product));
        return view;
    }

    @SuppressLint("DiscouragedApi")
    private int resolveImage(String imageName) {
        // The JSON file stores the drawable resource name for each individual item.
        int imageId = getContext().getResources().getIdentifier(
                imageName, "drawable", getContext().getPackageName());
        return imageId == 0 ? R.drawable.app_icon : imageId;
    }
}

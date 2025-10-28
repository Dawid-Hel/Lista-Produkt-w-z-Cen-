package com.example.listaproduktowzcena;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.productViewHolder> {

    private List<List_Product> productList;
    public ProductAdapter(List<List_Product> productList){
        this.productList = productList;
    }

    @NonNull
    @Override
    public productViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_list_item_product, parent, false);
        return new productViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull productViewHolder holder, int position){
        List_Product currentProduct = productList.get(position);
        holder.product_name.setText(currentProduct.getName());
        holder.product_price.setText(currentProduct.getPrice().toString());
    }

    @Override
    public int getItemCount(){
        return productList.size();
    }



    public static class productViewHolder extends RecyclerView.ViewHolder {
        public TextView product_name;
        public TextView product_price;

        public productViewHolder(@NonNull View productView){
            super(productView);
            product_name = productView.findViewById(R.id.product_name);
            product_price = productView.findViewById(R.id.product_price);
        }
    }

}

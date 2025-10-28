package com.example.listaproduktowzcena;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView productRecycleView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        productRecycleView = findViewById(R.id.productRecycleView);

        List<List_Product> product = new ArrayList<>();
        product.add(new List_Product(9, "Mleko: "));
        product.add(new List_Product(7,"Masło: "));
        product.add(new List_Product(4, "Jogurt: "));
        product.add(new List_Product(1,"Jajka: "));
        product.add(new List_Product(5,"Sos :"));
        product.add(new List_Product(15,"Krem :"));
        product.add(new List_Product(20,"Papier :"));
        product.add(new List_Product(8,"Czekolada: "));
        product.add(new List_Product(4,"Jabłko: "));
        product.add(new List_Product(10,"Cukier: "));

        ProductAdapter adapter = new ProductAdapter(product);
        productRecycleView.setAdapter(adapter);
        productRecycleView.setLayoutManager(new LinearLayoutManager(this));
    }
}
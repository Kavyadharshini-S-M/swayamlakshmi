package com.example.swayamlakshmi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class MarketplaceFragment extends Fragment {

    private RecyclerView rvProducts;
    private ProductAdapter adapter;
    private List<Product> productList = new ArrayList<>();
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_marketplace, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        rvProducts = view.findViewById(R.id.rv_products);
        rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new ProductAdapter(productList);
        rvProducts.setAdapter(adapter);

        loadProducts();
    }

    private void loadProducts() {
        db.collection("products").get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    productList.clear();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        Product product = document.toObject(Product.class);
                        productList.add(product);
                    }
                    if (productList.isEmpty()) {
                        addSampleProducts();
                    } else {
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    private void addSampleProducts() {
        productList.add(new Product("p1", "Organic Honey", 250.0, "shg_001", "Pure forest honey collected by SHG members.", null));
        productList.add(new Product("p2", "Handwoven Basket", 450.0, "shg_002", "Durable and beautiful bamboo baskets.", null));
        productList.add(new Product("p3", "Mango Pickle", 120.0, "shg_001", "Traditional home-made spicy mango pickle.", null));
        productList.add(new Product("p4", "Cotton Saree", 1200.0, "shg_003", "Hand-loomed cotton saree with ethnic prints.", null));
        
        adapter.notifyDataSetChanged();
        
        // Save to Firestore
        for (Product p : productList) {
            db.collection("products").document(p.getProductId()).set(p);
        }
    }
}

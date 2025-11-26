package com.example.lab6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lvProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvProducts = findViewById(R.id.productList);

        // Генеруємо список товарів
        ArrayList<ProductItem> itemList = new ArrayList<>();
        itemList.add(new ProductItem("Картопля", "кг"));
        itemList.add(new ProductItem("Чай", "шт"));
        itemList.add(new ProductItem("Яйця", "шт"));
        itemList.add(new ProductItem("Молоко", "л"));
        itemList.add(new ProductItem("Макарони", "кг"));

        // Створюємо адаптер
        ProductListAdapter adapter = new ProductListAdapter(this, R.layout.list_item, itemList);

        // Підключаємо адаптер до ListView
        lvProducts.setAdapter(adapter);
    }
}

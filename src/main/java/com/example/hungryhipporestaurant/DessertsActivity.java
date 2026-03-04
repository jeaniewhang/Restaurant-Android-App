package com.example.hungryhipporestaurant;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class DessertsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desserts);

        ListView dessertsList = findViewById(R.id.list_view_desserts);
        Dish[] desserts = {
                new Dish("Raspberry and vanilla cheesecake", "A luxurious cheesecake layered with fresh raspberry and vanilla\n", 12),
                new Dish("Blackcurrant and durian cheesecake", "A luxurious cheesecake layered with fresh blackcurrant and durian\n", 12),
                new Dish("Currant and cider cake", "Rich cake made with fresh currant and cider\n", 12),
                new Dish("Mango and orange cake", "Rich cake made with dried mango and blood orange\n", 12),
                new Dish("Caramel and ginger cheesecake", "A luxurious cheesecake layered with caramel and spicy ginger\n", 12),
                new Dish("Blackberry and watermelon vegan pancake", "Fluffy vegan pancake filled with fresh blackberry and watermelon\n", 12),
                new Dish("Blackberry and sweetcorn vegan crepes", "Crispy vegan crepes filled with fresh blackberry and creamed sweetcorn\n", 12),
                new Dish("Polenta and pecan cupcakes", "Crumbly cupcakes made with polenta and pecan\n", 12),
                new Dish("Pumpkin and nutmeg cake", "Moist cake made with spiced pumpkin and nutmeg\n", 12),
        };

        ArrayAdapter<Dish> dishesAdapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, desserts);
        dessertsList.setAdapter(dishesAdapter);
    }

}

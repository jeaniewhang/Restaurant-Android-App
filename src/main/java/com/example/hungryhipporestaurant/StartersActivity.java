package com.example.hungryhipporestaurant;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StartersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_starters);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView startersList = findViewById(R.id.list_view_starters);

        Dish[] dishes = {
                new Dish("Polenta and lemon biscuits","Crumbly biscuits made with polenta and fresh lemon\n",15),
                new Dish("Egg and avocado uramaki","Fluffy crepes filled with milk chocolate and basmalti rice\n", 10),
                new Dish("Chicken and spinach crepes","Crispy crepes filled with corn-fed chicken and baby spinach\n", 10),
                new Dish("Pumpkin and tumeric curry", "Mild curry made with fresh pumpkin and tumeric\n", 11),
                new Dish("Sweet potato and daikon fritters", "Crispy fritters filled with fresh sweet potato and daikon\n", 13),
                new Dish("Beetroot and potato pie", "A shortcrust pasty case filled with fresh beetroot and new potato\n", 14),
                new Dish("Cheese and treacle biscuits", "Crumbly biscuits made with vintage cheese and dark treacle\n", 15),
                new Dish("Creole seasoning and pectin salad\n", "A crisp salad featuring creole seasoning and pectin\n", 12),
                new Dish("Donair and pineapple skewers", "Bamboo skewers loaded with donair and fresh pineapple\n", 13),
                new Dish("Blackcurrant and amaranth pudding", "A rich suet pudding made with fresh blackcurrant and amaranth\n", 16)

        };


        ArrayAdapter<Dish> dishesAdapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, dishes);
        startersList.setAdapter(dishesAdapter);

    }
}
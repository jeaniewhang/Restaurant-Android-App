package com.example.hungryhipporestaurant;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainCoursesActivity extends AppCompatActivity{
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_courses);

        ListView mainCoursesList = findViewById(R.id.list_view_main_courses);
        Dish[] mainCourses = {
                new Dish("Potato and nori soup", "Baby new potato and nori combined into smooth soup\n", 25),
                new Dish("Flaxseed oil and chinese cabbage salad", "Flaxseed oil and chinese cabbage served on a bed of lettuce\n", 25),
                new Dish("Stilton and puttanesca salad", "Stilton and puttanesca served on a bed of lettuce\n", 25),
                new Dish("Fregola and mushroom fusilli", "Fresh egg pasta in a sauce made from fregola and wild mushroom\n", 25),
                new Dish("Squash and pepper fusilli", "Fresh egg pasta in a sauce made from acorn squash and yellow pepper\n", 25),
                new Dish("Crayfish and chicken bagel", "A warm bagel filled with crayfish and free range chicken\n", 25),
                new Dish("Cauliflower and spinach stir fry", "Crunchy stir fry featuring fresh cauliflower and spinach\n", 25),
                new Dish("Olive and sweetcorn pasta","Fresh egg pasta in a sauce made from olive and baby sweetcorn\n",25),
                new Dish("Beef and asafoetida vindaloo","Spicy vindaloo made with beef and asafoetida\n",25),
                new Dish("Squash and dolcelatte pasta","Fresh egg pasta in a sauce made from fresh squash and dolcelatte\n",25)

        };

        ArrayAdapter<Dish> dishesAdapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, mainCourses);
        mainCoursesList.setAdapter(dishesAdapter);
    }


}

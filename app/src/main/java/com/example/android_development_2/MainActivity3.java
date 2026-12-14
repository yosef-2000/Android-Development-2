package com.example.android_development_2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.android_development_2.databinding.ActivityMain3Binding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class MainActivity3 extends AppCompatActivity {
    ActivityMain3Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMain3Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        ArrayList<String> tabs = new ArrayList<>();
        tabs.add("BMW");
        tabs.add("Mercedes");
        tabs.add("Audi");

        ArrayList<Fragment> fragments = new ArrayList<>();
        fragments.add(CarFragment.newInstance("BMW"));
        fragments.add(CarFragment.newInstance("Mercedes"));
        fragments.add(CarFragment.newInstance("Audi"));


        CarAdapter adapter = new CarAdapter(this, fragments);
        binding.VP2.setAdapter(adapter);

        new TabLayoutMediator(binding.Tl, binding.VP2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                tab.setText(tabs.get(position));
            }
        }).attach();


        binding.VP2.setCurrentItem(1, false);


    }
}
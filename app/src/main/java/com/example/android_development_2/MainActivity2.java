package com.example.android_development_2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.android_development_2.databinding.ActivityMain2Binding;

public class MainActivity2 extends AppCompatActivity implements OnFragmentListener {

    ActivityMain2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        getSupportFragmentManager().beginTransaction()
                .add(R.id.fragmentContainer2, new NameEditFragment()).commit();
    }


    @Override
    public void onEdit(String name) {
        NameViewfragment fragment = NameViewfragment.newInstance(name);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer1, fragment).commit();
    }
}
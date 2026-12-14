package com.example.android_development_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.android_development_2.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    String name;

    public FirstFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle b = getArguments();
        if (b!=null)
        name = b.getString("name");

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        FragmentFirstBinding binding =
                FragmentFirstBinding.inflate(inflater, container, false);
        if (name!=null)
        binding.FirstFragmentTv.setText(name);

        return binding.getRoot();
    }
}
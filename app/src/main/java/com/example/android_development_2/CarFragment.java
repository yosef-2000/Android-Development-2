package com.example.android_development_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.android_development_2.databinding.FragmentCarBinding;


public class CarFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_CAR_NAME = "carName";

    // TODO: Rename and change types of parameters
    private String carName;

    public CarFragment() {
        // Required empty public constructor
    }

    public static CarFragment newInstance(String carName) {
        CarFragment fragment = new CarFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CAR_NAME, carName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            carName = getArguments().getString(ARG_CAR_NAME);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        FragmentCarBinding binding = FragmentCarBinding.inflate(inflater, container, false);
        binding.carNameTv.setText(carName);
        return binding.getRoot();
    }
}
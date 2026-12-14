package com.example.android_development_2;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.android_development_2.databinding.FragmentNameBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link NameFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class NameFragment extends Fragment {


    private static final String ARG_NAME = "name";

    private String name;

    public NameFragment() {
        // Required empty public constructor
    }


    public static NameFragment newInstance(String name) {
        NameFragment fragment = new NameFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            name = getArguments().getString(ARG_NAME);

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        FragmentNameBinding binding=FragmentNameBinding.inflate(inflater,container,false);
        if (name !=null)
        binding.nameTv.setText(name);
        return binding.getRoot();
    }
}
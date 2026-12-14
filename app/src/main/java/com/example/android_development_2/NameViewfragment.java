package com.example.android_development_2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.android_development_2.databinding.FragmentNameViewfragmentBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link NameViewfragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class NameViewfragment extends Fragment {

    private static final String ARG_NAME = "name";

    // TODO: Rename and change types of parameters
    private String name;

    public NameViewfragment() {
        // Required empty public constructor
    }


    public static NameViewfragment newInstance(String name) {
        NameViewfragment fragment = new NameViewfragment();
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
        FragmentNameViewfragmentBinding binding = FragmentNameViewfragmentBinding
                .inflate(inflater, container, false);
        binding.nameTv.setText(name);
        return binding.getRoot();
    }
}
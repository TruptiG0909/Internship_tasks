package com.androidstudio.mediremind.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidstudio.mediremind.R;

public class Add_Medicine_Fragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_add__medicine_, container, false);
        Toast.makeText(getActivity(),"Add Medicine Opened",Toast.LENGTH_SHORT).show();
        return view;
    }
}
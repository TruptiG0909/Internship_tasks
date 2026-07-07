package com.androidstudio.musicplayer.Fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.androidstudio.musicplayer.HomeActivity;
import com.androidstudio.musicplayer.R;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    ImageSlider imageSlider;
    LinearLayout linearLayout_1,linearLayout_2,linearLayout_3,linearLayout_4,
            linearLayout_5,linearLayout_6,linearLayout_7,linearLayout_8,linearLayout_9;
    int videos[]=
            {
                    R.raw.video,
                    R.raw.video2,
                    R.raw.video3,
                    R.raw.video4,
                    R.raw.video5,
                    R.raw.video6,
                    R.raw.video7,
                    R.raw.video8,
                    R.raw.video9
            };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_home, container, false);

        linearLayout_1 =view.findViewById(R.id.linearLayout_1);
        linearLayout_2 =view.findViewById(R.id.linearLayout_2);
        linearLayout_3 =view.findViewById(R.id.linearLayout_3);
        linearLayout_4 =view.findViewById(R.id.linearLayout_4);
        linearLayout_5 =view.findViewById(R.id.linearLayout_5);
        linearLayout_6 =view.findViewById(R.id.linearLayout_6);
        linearLayout_7 =view.findViewById(R.id.linearLayout_7);
        linearLayout_8 =view.findViewById(R.id.linearLayout_8);
        linearLayout_9 =view.findViewById(R.id.linearLayout_9);

        imageSlider =view.findViewById(R.id.imsHomeSongs);
        ArrayList<SlideModel> slideModelArraylist = new ArrayList<>();



        slideModelArraylist.add(new SlideModel(R.drawable.song2_thumbnail,"", ScaleTypes.CENTER_CROP));
        slideModelArraylist.add(new SlideModel(R.drawable.song3_thumbnail,"", ScaleTypes.CENTER_CROP));

        slideModelArraylist.add(new SlideModel(R.drawable.song4_thumbnail,"", ScaleTypes.CENTER_CROP));

        slideModelArraylist.add(new SlideModel(R.drawable.song5_thumbnail,"", ScaleTypes.CENTER_CROP));

        slideModelArraylist.add(new SlideModel(R.drawable.song6_thumbnail,"", ScaleTypes.CENTER_CROP));


        imageSlider.setImageList(slideModelArraylist, ScaleTypes.CENTER_CROP);

        linearLayout_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(0);
            }
        });

        linearLayout_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(1);
            }
        });
        linearLayout_3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(2);
            }
        });
        linearLayout_4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(3);
            }
        });
        linearLayout_5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(4);
            }
        });
        linearLayout_6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(5);
            }
        });
        linearLayout_7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(6);
            }
        });
        linearLayout_8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(7);
            }
        });
        linearLayout_9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(8);
            }
        });

        return view;
    }
    public void openVideo(int index)
    {
        Bundle B=new Bundle();
        B.putInt("Video",videos[index]);

        SongVideoFragment fragment=new SongVideoFragment();
        fragment.setArguments(B);

        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.homeFrameLayout, fragment)
                .addToBackStack(null)
                .commit();
    }
}
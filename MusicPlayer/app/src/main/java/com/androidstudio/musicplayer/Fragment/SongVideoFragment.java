package com.androidstudio.musicplayer.Fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.VideoView;

import com.androidstudio.musicplayer.R;

public class SongVideoFragment extends Fragment {

    VideoView videoView;
    LinearLayout linearLayout_1SongVideo,linearLayout_2SongVideo,linearLayout_3SongVideo,
            linearLayout_4SongVideo,linearLayout_5SongVideo,linearLayout_6SongVideo,
            linearLayout_7SongVideo,linearLayout_8SongVideo,linearLayout_9SongVideo;

    int videos[]=
            {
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
                             Bundle savedInstanceState)
    {

        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_song_video, container, false);

        videoView =view.findViewById(R.id.vvSongVideo);
        linearLayout_1SongVideo =view.findViewById(R.id.linearLayout_1SongVideo);
        linearLayout_2SongVideo = view.findViewById(R.id.linearLayout_2SongVideo);
        linearLayout_3SongVideo = view.findViewById(R.id.linearLayout_3SongVideo);
        linearLayout_4SongVideo = view.findViewById(R.id.linearLayout_4SongVideo);
        linearLayout_5SongVideo = view.findViewById(R.id.linearLayout_5SongVideo);
        linearLayout_6SongVideo = view.findViewById(R.id.linearLayout_6SongVideo);
        linearLayout_7SongVideo = view.findViewById(R.id.linearLayout_7SongVideo);
        linearLayout_8SongVideo = view.findViewById(R.id.linearLayout_8SongVideo);
        linearLayout_9SongVideo = view.findViewById(R.id.linearLayout_9SongVideo);

        linearLayout_2SongVideo.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                openVideo(0);
            }
        });

        linearLayout_3SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(1);
            }
        });
        linearLayout_4SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(2);
            }
        });
        linearLayout_5SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(3);
            }
        });
        linearLayout_6SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(4);
            }
        });
        linearLayout_7SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(5);
            }
        });
        linearLayout_8SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(6);
            }
        });
        linearLayout_9SongVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                openVideo(7);
            }
        });

        //  first video play karega from bundle
        Bundle bundle = getArguments();

        if(bundle != null) {
            int videoRes = bundle.getInt("Video");
            playVideo(videoRes);
        };

        return view;
    }
private void openVideo(int index) {
    playVideo(videos[index]);
}

private void playVideo(int videoRes) {
    String videoPath = "android.resource://"
            + requireActivity().getPackageName()
            + "/" + videoRes;

    MediaController mediaController =
            new MediaController(requireActivity());

    videoView.setVideoPath(videoPath);

    videoView.setOnPreparedListener(mp -> {
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);
        mediaController.show(0);
        videoView.start();
    });

   }

}
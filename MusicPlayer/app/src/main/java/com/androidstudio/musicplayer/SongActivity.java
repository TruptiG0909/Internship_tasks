package com.androidstudio.musicplayer;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SongActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    TextView tvSongName, tvSongStartTime, tvSongEndTime;
    ImageView ivSongThumbnail, ivPlayPreviousSong, ivForward, ivPlaySong, ivBackward, ivPlayNextSong;
    SeekBar sbSongTimeLine;
    private static int CurrentIndex = 0;

    LinearLayout llListItem1,llListItem2,llListItem3,llListItem4,llListItem5,
            llListItem6,llListItem7,llListItem8,llListItem9,llListItem10;
    Handler h = new Handler();

    private final int songs[] =
            {
                    R.raw.doraemon_title_song,
                    R.raw.ganga_ke_kinare,
                    R.raw.bandeya,
                    R.raw.hawayein,
                    R.raw.aabaad_barbaad,
                    R.raw.qaafiranaa,
                    R.raw.ishq_di_baajiyaan,
                    R.raw.namo_namo,
                    R.raw.jaikal_mahakal,
                    R.raw.bhar_do_jholi_meri
            };

    private final String songname[] =
            {
                    "Doreamon theme",
                    "Ganga ke kinare",
                    "Bandeya",
                    "Hawayein",
                    "Aabaad - Barbaad",
                    "Qaafiraana",
                    "Ishq Di Baajiyaa",
                    "Namo Namo Shankaraa",
                    "Jaikaal Mahakaal",
                    "Bhar do Jholi Meri"
            };

    private final int songthumbnail[] =
            {
                    R.drawable.song1_thumbnail,
                    R.drawable.song2_thumbnail,
                    R.drawable.song3_thumbnail,
                    R.drawable.song4_thumbnail,
                    R.drawable.song5_thumbnail,
                    R.drawable.song6_thumbnail,
                    R.drawable.song7_thumbnail,
                    R.drawable.song8_thumnail,
                    R.drawable.song9_thumbnail,
                    R.drawable.song10_thumbnail
            };

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_song);

        tvSongName = findViewById(R.id.tvSongName);
        tvSongStartTime = findViewById(R.id.tvSongStartTime);
        tvSongEndTime = findViewById(R.id.tvSongEndTime);

        ivPlayNextSong = findViewById(R.id.ivPlayNextSong);
        ivSongThumbnail = findViewById(R.id.ivSongThumbnail);
        ivPlayPreviousSong = findViewById(R.id.ivPlayPreviousSong);
        ivForward = findViewById(R.id.ivForward);
        ivPlaySong = findViewById(R.id.ivPlaySong);
        ivBackward = findViewById(R.id.ivBackward);

        sbSongTimeLine = findViewById(R.id.sbSongTimeLine);

        llListItem1=findViewById(R.id.llListItem1);
        llListItem2 =findViewById(R.id.llListItem2);
        llListItem3 =findViewById(R.id.llListItem3);
        llListItem4 =findViewById(R.id.llListItem4);
        llListItem5=findViewById(R.id.llListItem5);
        llListItem6 =findViewById(R.id.llListItem6);
        llListItem7 =findViewById(R.id.llListItem7);
        llListItem8 =findViewById(R.id.llListItem8);
        llListItem9 =findViewById(R.id.llListItem9);
        llListItem10 =findViewById(R.id.llListItem10);

        loadSong();

        llListItem1.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(0);
            }
        });

        llListItem2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(1);
            }
        });

        llListItem3.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(2);
            }
        });

        llListItem4.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(3);
            }
        });

        llListItem5.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(4);
            }
        });

        llListItem6.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(5);
            }
        });

        llListItem7.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(6);
            }
        });

        llListItem8.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(7);
            }
        });

        llListItem9.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(8);
            }
        });

        llListItem10.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                playSelectedSong(9);
            }
        });




        ivPlaySong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if (mediaPlayer.isPlaying())
                {
                    mediaPlayer.pause();
                    ivPlaySong.setImageResource(R.drawable.play_icon);
                } else
                {
                    mediaPlayer.start();
                    ivPlaySong.setImageResource(R.drawable.outline_pause_circle_24);
                    h.post(updateProgress);
                }
            }
        });

        ivPlayNextSong.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                CurrentIndex++;
                if (CurrentIndex >= songs.length)
                {
                    CurrentIndex = 0;
                }
                loadSong();
            }
        });
        ivPlayPreviousSong.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                CurrentIndex--;
                if (CurrentIndex < 0)
                {
                    CurrentIndex = songs.length - 1;
                }
                loadSong();
            }
        });
        ivForward.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                int position = mediaPlayer.getCurrentPosition() + 5000;

                if (position < mediaPlayer.getDuration())
                {
                    mediaPlayer.seekTo(position);
                } else
                {
                    Toast.makeText(SongActivity.this, "Song cannot be forward", Toast.LENGTH_SHORT).show();
                }
            }
        });
        ivBackward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                int position = mediaPlayer.getCurrentPosition() - 5000;
                if (position > 0)
                {
                    mediaPlayer.seekTo(position);
                } else
                {
                    Toast.makeText(SongActivity.this, "cannot backward", Toast.LENGTH_SHORT).show();
                }
            }
        });

        sbSongTimeLine.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser)
            {
                if (fromUser)
                {
                    mediaPlayer.seekTo(progress);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
    private void loadSong()
    {
        if (mediaPlayer != null)
        {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(SongActivity.this, songs[CurrentIndex]);

        ivPlaySong.setImageResource(R.drawable.outline_pause_circle_24);
        h.post(updateProgress);

        tvSongName.setText(songname[CurrentIndex]);
        ivSongThumbnail.setImageResource(songthumbnail[CurrentIndex]);

        sbSongTimeLine.setMax(mediaPlayer.getDuration());

        tvSongStartTime.setText("0.00");
        tvSongEndTime.setText( formatTime ( mediaPlayer.getDuration()));
        // gets time in milli seconds
        // 1 sec =1000 ms, 60000 ms =60 sec, 60sec =1 minute

        mediaPlayer.start();
        ivPlaySong.setImageResource(R.drawable.outline_pause_circle_24);
        h.post(updateProgress);

        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer)
            {
                CurrentIndex++;

                if(CurrentIndex >= songs.length)
                {
                    CurrentIndex = 0;
                }
                loadSong();
            }
        });
    }

    private String formatTime ( int time) // int time is in milli seconds
    {
        int minutes = (time / 1000) / 60;
        int seconds = (time / 1000) % 60;

        return minutes + ":" + String.format("%02d", seconds);
    }

    private final Runnable updateProgress = new Runnable()
    {
        @Override
        public void run()
        {
            int current = mediaPlayer.getCurrentPosition();

            sbSongTimeLine.setProgress(current);
            tvSongStartTime.setText(formatTime(current));
            h.postDelayed(this, 1000);

        }
    };
    @Override
    public void onDestroy ()
    {
        super.onDestroy();
        h.removeCallbacks(updateProgress);

        if (mediaPlayer != null)
        {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    private void playSelectedSong(int index)
    {
        CurrentIndex = index;
        loadSong();
        if (mediaPlayer != null)
        {
            mediaPlayer.stop();
            mediaPlayer.release();
        }

        tvSongName.setText(songname[CurrentIndex]);
        ivSongThumbnail.setImageResource(songthumbnail[CurrentIndex]);

        mediaPlayer = MediaPlayer.create(SongActivity.this, songs[CurrentIndex]);
        mediaPlayer.start();

        ivPlaySong.setImageResource(R.drawable.outline_pause_circle_24);
        h.post(updateProgress);

        sbSongTimeLine.setMax(mediaPlayer.getDuration());

        tvSongStartTime.setText("0.00");
        tvSongEndTime.setText(formatTime(mediaPlayer.getDuration()));

        mediaPlayer.setOnCompletionListener(mp -> {
            CurrentIndex++;

            if(CurrentIndex >= songs.length)
            {
                CurrentIndex = 0;
            }

            loadSong();
        });


    }

}
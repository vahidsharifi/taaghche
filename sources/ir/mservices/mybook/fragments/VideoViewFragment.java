package ir.mservices.mybook.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.internal.AssetHelper;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.ma0;
import defpackage.qt3;
import defpackage.rt3;
import defpackage.wd1;
import defpackage.zc2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.videoPlayer.PlayerControlView;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class VideoViewFragment extends wd1 implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener {
    public static final /* synthetic */ int m = 0;

    @Optional
    @InjectView(R.id.videoDialogActionBar)
    public View actionBar;

    @Optional
    @InjectView(R.id.videoDialogContainer)
    public View containerView;

    @Optional
    @InjectView(R.id.videoDialogCoverImage)
    public ImageView coverImage;
    public View g;
    public String h;
    public String i;
    public boolean j;
    public int k = 0;
    public a l;

    @Optional
    @InjectView(R.id.playerControlView)
    public PlayerControlView playerControlView;

    @Optional
    @InjectView(R.id.videoDialogProgressHolder)
    public View progressHolder;

    @Optional
    @InjectView(R.id.videoDialogActionBarTitle)
    public TextView titleText;

    @Optional
    @InjectView(R.id.videoView)
    public VideoView videoPlayer;

    public class a extends zc2 {
        public a(Context context) {
            super(context);
        }
    }

    public class b implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                VideoViewFragment.this.dismiss();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoViewFragment videoViewFragment = VideoViewFragment.this;
            int i = VideoViewFragment.m;
            FragmentActivity fragmentActivity = videoViewFragment.a;
            ((MservicesActivity) fragmentActivity).X(true, fragmentActivity.getResources().getString(R.string.loading), new a());
            VideoViewFragment videoViewFragment2 = VideoViewFragment.this;
            videoViewFragment2.getClass();
            PlayerControlView playerControlView = new PlayerControlView(videoViewFragment2.a, null);
            videoViewFragment2.playerControlView = playerControlView;
            playerControlView.setOnVisibilityChangedListener(new qt3(videoViewFragment2));
            Uri uri = Uri.parse(videoViewFragment2.h);
            videoViewFragment2.videoPlayer.setOnPreparedListener(videoViewFragment2);
            videoViewFragment2.videoPlayer.setOnErrorListener(videoViewFragment2);
            videoViewFragment2.videoPlayer.setOnCompletionListener(videoViewFragment2);
            videoViewFragment2.videoPlayer.setKeepScreenOn(true);
            videoViewFragment2.videoPlayer.setMediaController(videoViewFragment2.playerControlView.getMediaControllerWrapper());
            videoViewFragment2.videoPlayer.setVideoURI(uri);
        }
    }

    public class c implements MediaPlayer.OnInfoListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            if (i == 3) {
                PlayerControlView playerControlView = VideoViewFragment.this.playerControlView;
                if (playerControlView != null) {
                    playerControlView.e();
                }
                VideoViewFragment.this.progressHolder.setVisibility(8);
                VideoViewFragment.this.u2();
                return true;
            }
            if (i != 701) {
                if (i != 702) {
                    return false;
                }
                VideoViewFragment.this.u2();
                return true;
            }
            VideoViewFragment videoViewFragment = VideoViewFragment.this;
            FragmentActivity fragmentActivity = videoViewFragment.a;
            if (fragmentActivity instanceof MservicesActivity) {
                ((MservicesActivity) fragmentActivity).X(true, null, new rt3(videoViewFragment));
            }
            return true;
        }
    }

    @OnClick({R.id.videoDialogLeftArrow})
    @Optional
    public void onBackClicked() {
        dismiss();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        VideoView videoView = this.videoPlayer;
        if (videoView != null && videoView.canPause()) {
            this.videoPlayer.pause();
            this.videoPlayer.seekTo(0);
        }
        PlayerControlView playerControlView = this.playerControlView;
        if (playerControlView != null) {
            playerControlView.e();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h = arguments.getString("VIDEO_URL");
            arguments.getString("COVER_URL");
            this.i = arguments.getString("TITLE_STR");
        }
        this.l = new a(this.a);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(getActivity(), android.R.style.Theme.Translucent.NoTitleBar);
        try {
            dialog.getWindow().setSoftInputMode(3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fragment_video_view, (ViewGroup) null);
        this.g = viewInflate;
        ButterKnife.inject(this, viewInflate);
        if (ma0.m(this.i)) {
            this.titleText.setText(this.i);
        }
        return this.g;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        u2();
        dismiss();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        this.j = false;
        VideoView videoView = this.videoPlayer;
        if (videoView != null && videoView.isPlaying() && this.videoPlayer.canPause()) {
            this.j = true;
            this.videoPlayer.pause();
            this.k = this.videoPlayer.getCurrentPosition();
        }
        PlayerControlView playerControlView = this.playerControlView;
        if (playerControlView != null) {
            playerControlView.c();
        }
        super.onPause();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.videoPlayer.start();
        this.videoPlayer.seekTo(Math.max(this.k - 1500, 0));
        mediaPlayer.setOnInfoListener(new c());
    }

    @Override // defpackage.s42, androidx.fragment.app.Fragment
    public final void onResume() {
        PlayerControlView playerControlView = this.playerControlView;
        if (playerControlView != null && this.j) {
            playerControlView.d();
        }
        super.onResume();
    }

    @OnClick({R.id.videoDialogShareBtn})
    @Optional
    public void onShareClicked() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", this.h);
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        FragmentActivity fragmentActivity = this.a;
        fragmentActivity.startActivity(Intent.createChooser(intent, fragmentActivity.getResources().getString(R.string.share)));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        this.l.enable();
        this.progressHolder.setVisibility(0);
        this.g.post(new b());
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        this.l.disable();
        VideoView videoView = this.videoPlayer;
        if (videoView != null) {
            videoView.stopPlayback();
        }
        u2();
        this.a.setRequestedOrientation(2);
        super.onStop();
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getString(R.string.video_player_page);
    }
}

package ir.mservices.mybook.fragments;

import android.view.View;
import android.widget.ImageView;
import android.widget.VideoView;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.videoPlayer.PlayerControlView;

/* JADX INFO: loaded from: classes2.dex */
public class VideoViewFragment$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ VideoViewFragment a;

        public a(VideoViewFragment videoViewFragment) {
            this.a = videoViewFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onBackClicked();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ VideoViewFragment a;

        public b(VideoViewFragment videoViewFragment) {
            this.a = videoViewFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onShareClicked();
        }
    }

    public static void inject(ButterKnife.Finder finder, VideoViewFragment videoViewFragment, Object obj) {
        videoViewFragment.containerView = finder.findOptionalView(obj, R.id.videoDialogContainer);
        videoViewFragment.videoPlayer = (VideoView) finder.findOptionalView(obj, R.id.videoView);
        videoViewFragment.playerControlView = (PlayerControlView) finder.findOptionalView(obj, R.id.playerControlView);
        videoViewFragment.actionBar = finder.findOptionalView(obj, R.id.videoDialogActionBar);
        videoViewFragment.coverImage = (ImageView) finder.findOptionalView(obj, R.id.videoDialogCoverImage);
        videoViewFragment.titleText = (TextView) finder.findOptionalView(obj, R.id.videoDialogActionBarTitle);
        videoViewFragment.progressHolder = finder.findOptionalView(obj, R.id.videoDialogProgressHolder);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.videoDialogLeftArrow);
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new a(videoViewFragment));
        }
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.videoDialogShareBtn);
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new b(videoViewFragment));
        }
    }

    public static void reset(VideoViewFragment videoViewFragment) {
        videoViewFragment.containerView = null;
        videoViewFragment.videoPlayer = null;
        videoViewFragment.playerControlView = null;
        videoViewFragment.actionBar = null;
        videoViewFragment.coverImage = null;
        videoViewFragment.titleText = null;
        videoViewFragment.progressHolder = null;
    }
}

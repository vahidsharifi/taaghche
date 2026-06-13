package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.videoPlayer.PlayerControlView;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogFragmentVideoViewBinding implements ViewBinding {

    @NonNull
    public final PlayerControlView playerControlView;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final FrameLayout videoDialogActionBar;

    @NonNull
    public final TextView videoDialogActionBarTitle;

    @NonNull
    public final FrameLayout videoDialogContainer;

    @NonNull
    public final ImageView videoDialogCoverImage;

    @NonNull
    public final ImageView videoDialogLeftArrow;

    @NonNull
    public final View videoDialogProgressHolder;

    @NonNull
    public final ImageView videoDialogShareBtn;

    @NonNull
    public final VideoView videoView;

    private DialogFragmentVideoViewBinding(@NonNull FrameLayout frameLayout, @NonNull PlayerControlView playerControlView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull FrameLayout frameLayout3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull View view, @NonNull ImageView imageView3, @NonNull VideoView videoView) {
        this.rootView = frameLayout;
        this.playerControlView = playerControlView;
        this.videoDialogActionBar = frameLayout2;
        this.videoDialogActionBarTitle = textView;
        this.videoDialogContainer = frameLayout3;
        this.videoDialogCoverImage = imageView;
        this.videoDialogLeftArrow = imageView2;
        this.videoDialogProgressHolder = view;
        this.videoDialogShareBtn = imageView3;
        this.videoView = videoView;
    }

    @NonNull
    public static DialogFragmentVideoViewBinding bind(@NonNull View view) {
        int i = R.id.playerControlView;
        PlayerControlView playerControlView = (PlayerControlView) ViewBindings.findChildViewById(view, R.id.playerControlView);
        if (playerControlView != null) {
            i = R.id.videoDialogActionBar;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.videoDialogActionBar);
            if (frameLayout != null) {
                i = R.id.videoDialogActionBarTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.videoDialogActionBarTitle);
                if (textView != null) {
                    FrameLayout frameLayout2 = (FrameLayout) view;
                    i = R.id.videoDialogCoverImage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.videoDialogCoverImage);
                    if (imageView != null) {
                        i = R.id.videoDialogLeftArrow;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.videoDialogLeftArrow);
                        if (imageView2 != null) {
                            i = R.id.videoDialogProgressHolder;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.videoDialogProgressHolder);
                            if (viewFindChildViewById != null) {
                                i = R.id.videoDialogShareBtn;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.videoDialogShareBtn);
                                if (imageView3 != null) {
                                    i = R.id.videoView;
                                    VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, R.id.videoView);
                                    if (videoView != null) {
                                        return new DialogFragmentVideoViewBinding(frameLayout2, playerControlView, frameLayout, textView, frameLayout2, imageView, imageView2, viewFindChildViewById, imageView3, videoView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogFragmentVideoViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogFragmentVideoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fragment_video_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}

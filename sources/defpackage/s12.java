package defpackage;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import ir.mservices.presentation.components.videoPlayer.PlayerControlView;

/* JADX INFO: loaded from: classes3.dex */
public final class s12 extends MediaController {
    public final PlayerControlView a;

    public s12(PlayerControlView playerControlView) {
        super(playerControlView.getContext());
        this.a = playerControlView;
    }

    @Override // android.widget.MediaController, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.widget.MediaController, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.a.getAccessibilityClassName();
    }

    public PlayerControlView getPlayerControlView() {
        return this.a;
    }

    @Override // android.widget.MediaController
    public final void hide() {
        PlayerControlView playerControlView = this.a;
        if (playerControlView.b) {
            return;
        }
        playerControlView.c();
    }

    @Override // android.widget.MediaController
    public final boolean isShowing() {
        return this.a.d;
    }

    @Override // android.widget.MediaController, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    @Override // android.widget.MediaController, android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        return this.a.onTrackballEvent(motionEvent);
    }

    @Override // android.widget.MediaController
    public void setAnchorView(View view) {
        View rootView = view;
        while (!(rootView instanceof ViewGroup)) {
            rootView = view.getRootView();
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PlayerControlView playerControlView = this.a;
        playerControlView.getClass();
        viewGroup.removeView(playerControlView);
        if (!(viewGroup instanceof RelativeLayout)) {
            viewGroup.addView(playerControlView, new FrameLayout.LayoutParams(-1, -2, 80));
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        viewGroup.addView(playerControlView, layoutParams);
    }

    @Override // android.widget.MediaController, android.view.View
    public void setEnabled(boolean z) {
        this.a.setEnabled(z);
    }

    @Override // android.widget.MediaController
    public void setMediaPlayer(MediaController.MediaPlayerControl mediaPlayerControl) {
        this.a.setPlayer(mediaPlayerControl);
    }

    @Override // android.widget.MediaController
    public final void setPrevNextListeners(View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        this.a.setNextListener(onClickListener);
        this.a.setPrevListener(onClickListener2);
    }

    @Override // android.widget.MediaController
    public final void show() {
        this.a.d();
    }

    @Override // android.widget.MediaController
    public final void show(int i) {
        this.a.e();
    }
}

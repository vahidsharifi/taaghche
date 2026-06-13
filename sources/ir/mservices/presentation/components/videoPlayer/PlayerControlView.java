package ir.mservices.presentation.components.videoPlayer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import defpackage.os3;
import defpackage.qt3;
import defpackage.s12;
import defpackage.tf3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerControlView extends FrameLayout {
    public static final /* synthetic */ int n = 0;
    public final e a;
    public boolean b;
    public MediaController.MediaPlayerControl c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public View.OnClickListener i;
    public View.OnClickListener j;
    public d k;
    public a l;
    public b m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaController.MediaPlayerControl mediaPlayerControl;
            PlayerControlView playerControlView = PlayerControlView.this;
            int i = PlayerControlView.n;
            int iH = playerControlView.h();
            PlayerControlView playerControlView2 = PlayerControlView.this;
            if (playerControlView2.e || !playerControlView2.d || (mediaPlayerControl = playerControlView2.c) == null || !mediaPlayerControl.isPlaying()) {
                return;
            }
            PlayerControlView playerControlView3 = PlayerControlView.this;
            playerControlView3.postDelayed(playerControlView3.l, 1000 - (iH % 1000));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerControlView.this.c();
        }
    }

    public final class c implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener;
            PlayerControlView playerControlView = PlayerControlView.this;
            MediaController.MediaPlayerControl mediaPlayerControl = playerControlView.c;
            if (mediaPlayerControl == null) {
                return;
            }
            e eVar = playerControlView.a;
            if (view == eVar.d) {
                playerControlView.b();
            } else if (view == eVar.f) {
                int currentPosition = mediaPlayerControl.getCurrentPosition();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.c.seekTo(currentPosition - playerControlView2.f);
                PlayerControlView.this.h();
            } else if (view == eVar.e) {
                int currentPosition2 = mediaPlayerControl.getCurrentPosition();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.c.seekTo(currentPosition2 + playerControlView3.g);
                PlayerControlView.this.h();
            } else if (view == eVar.h) {
                View.OnClickListener onClickListener2 = playerControlView.j;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            } else if (view == eVar.g && (onClickListener = playerControlView.i) != null) {
                onClickListener.onClick(view);
            }
            PlayerControlView.this.d();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            MediaController.MediaPlayerControl mediaPlayerControl;
            if (!z || (mediaPlayerControl = PlayerControlView.this.c) == null) {
                return;
            }
            int duration = (int) ((((long) mediaPlayerControl.getDuration()) * ((long) i)) / 1000);
            PlayerControlView.this.c.seekTo(duration);
            PlayerControlView.this.a.c.setText(tf3.b(os3.b(duration)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            PlayerControlView.this.e();
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.e = true;
            playerControlView.removeCallbacks(playerControlView.m);
            PlayerControlView playerControlView2 = PlayerControlView.this;
            playerControlView2.removeCallbacks(playerControlView2.l);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.e = false;
            playerControlView.e();
            PlayerControlView playerControlView2 = PlayerControlView.this;
            playerControlView2.post(playerControlView2.l);
        }
    }

    public interface d {
    }

    public static final class e {
        public final SeekBar a;
        public final TextView b;
        public final TextView c;
        public final PausePlayButton d;
        public final ImageButton e;
        public final ImageButton f;
        public final ImageButton g;
        public final ImageButton h;

        public e(View view) {
            this.d = (PausePlayButton) view.findViewById(R.id.pause_play);
            this.e = (ImageButton) view.findViewById(R.id.fast_forward);
            this.f = (ImageButton) view.findViewById(R.id.fast_rewind);
            this.g = (ImageButton) view.findViewById(R.id.skip_next);
            this.h = (ImageButton) view.findViewById(R.id.skip_previous);
            this.a = (SeekBar) view.findViewById(R.id.seek_bar);
            this.b = (TextView) view.findViewById(R.id.total_time_text);
            this.c = (TextView) view.findViewById(R.id.current_time_text);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        MediaController.MediaPlayerControl mediaPlayerControl = this.c;
        if (mediaPlayerControl == null) {
            return;
        }
        if (!mediaPlayerControl.canPause()) {
            this.a.d.setEnabled(false);
        }
        if (!this.c.canSeekBackward()) {
            this.a.f.setEnabled(false);
        }
        if (!this.c.canSeekForward()) {
            this.a.e.setEnabled(false);
        }
        if (this.c.canSeekBackward() || this.c.canSeekForward()) {
            return;
        }
        this.a.a.setEnabled(false);
    }

    public final void b() {
        MediaController.MediaPlayerControl mediaPlayerControl = this.c;
        if (mediaPlayerControl == null) {
            return;
        }
        if (mediaPlayerControl.isPlaying()) {
            this.c.pause();
        } else {
            this.c.start();
        }
        g();
    }

    public final void c() {
        this.d = false;
        d dVar = this.k;
        if (dVar != null) {
            ((qt3) dVar).a.actionBar.setVisibility(8);
        }
        removeCallbacks(this.m);
        removeCallbacks(this.l);
        setVisibility(8);
    }

    public final void d() {
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.c == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean z = keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 0;
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4) {
            if (this.b) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (z) {
                c();
            }
            return true;
        }
        if (keyCode != 27) {
            if (keyCode != 62 && keyCode != 79) {
                if (keyCode != 82 && keyCode != 164 && keyCode != 24 && keyCode != 25) {
                    if (keyCode != 85) {
                        if (keyCode != 86) {
                            if (keyCode == 89) {
                                if (this.c.canSeekForward()) {
                                    this.c.seekTo(this.f);
                                    d();
                                }
                                return true;
                            }
                            if (keyCode == 90) {
                                if (this.c.canSeekForward()) {
                                    this.c.seekTo(this.g);
                                    d();
                                }
                                return true;
                            }
                            if (keyCode == 126) {
                                if (z && !this.c.isPlaying()) {
                                    this.c.start();
                                    d();
                                }
                                return true;
                            }
                            if (keyCode != 127) {
                                d();
                                return super.dispatchKeyEvent(keyEvent);
                            }
                        }
                        if (z && this.c.isPlaying()) {
                            this.c.pause();
                            d();
                        }
                        return true;
                    }
                }
            }
            if (z) {
                b();
                d();
                this.a.d.requestFocus();
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        this.d = true;
        d dVar = this.k;
        if (dVar != null) {
            ((qt3) dVar).a.actionBar.setVisibility(0);
        }
        setVisibility(0);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setDescendantFocusability(262144);
        requestFocus();
        h();
        this.a.d.requestFocus();
        a();
        g();
        removeCallbacks(this.l);
        post(this.l);
        removeCallbacks(this.m);
    }

    public final Drawable f(Drawable drawable) {
        int color = ContextCompat.getColor(getContext(), android.R.color.white);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842919, -16842908, android.R.attr.state_enabled}, drawable);
        stateListDrawable.addState(new int[]{-16842919, android.R.attr.state_focused}, os3.a(drawable, color, 0.7f));
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, os3.a(drawable, color, 0.6f));
        stateListDrawable.addState(new int[]{-16842910}, os3.a(drawable, color, 0.4f));
        return stateListDrawable;
    }

    public final void g() {
        MediaController.MediaPlayerControl mediaPlayerControl = this.c;
        if (mediaPlayerControl == null) {
            return;
        }
        PausePlayButton pausePlayButton = this.a.d;
        if (mediaPlayerControl.isPlaying()) {
            pausePlayButton.setImageDrawable(pausePlayButton.b);
        } else {
            pausePlayButton.setImageDrawable(pausePlayButton.a);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return PlayerControlView.class.getName();
    }

    public MediaController getMediaControllerWrapper() {
        return new s12(this);
    }

    public e getViewHolder() {
        return this.a;
    }

    public final int h() {
        if (this.e || this.c == null) {
            return 0;
        }
        g();
        int currentPosition = this.c.getCurrentPosition();
        int duration = this.c.getDuration();
        if (duration > 0) {
            this.a.a.setProgress((int) ((((long) currentPosition) * 1000) / ((long) duration)));
        }
        this.a.a.setSecondaryProgress(this.c.getBufferPercentage() * 10);
        this.a.c.setText(tf3.b(os3.b(currentPosition)));
        this.a.b.setText(tf3.b(os3.b(duration)));
        return currentPosition;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.l);
        removeCallbacks(this.m);
    }

    public void setAlwaysShow(boolean z) {
        this.b = z;
        if (z) {
            removeCallbacks(this.m);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.a.d.setEnabled(z);
        this.a.e.setEnabled(z);
        this.a.f.setEnabled(z);
        this.a.g.setEnabled(z && this.i != null);
        this.a.h.setEnabled(z && this.j != null);
        this.a.a.setEnabled(z);
        a();
        super.setEnabled(z);
    }

    public void setFastForwardMs(int i) {
        this.g = i;
    }

    public void setFastRewindMs(int i) {
        this.f = i;
    }

    public void setNextListener(@Nullable View.OnClickListener onClickListener) {
        this.i = onClickListener;
        this.a.g.setVisibility(onClickListener == null ? 4 : 0);
    }

    public void setOnVisibilityChangedListener(d dVar) {
        this.k = dVar;
    }

    public void setPlayer(MediaController.MediaPlayerControl mediaPlayerControl) {
        this.c = mediaPlayerControl;
        g();
    }

    public void setPrevListener(@Nullable View.OnClickListener onClickListener) {
        this.j = onClickListener;
        this.a.h.setVisibility(onClickListener == null ? 4 : 0);
    }

    public void setShowTimeoutMs(int i) {
        this.h = i;
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new a();
        this.m = new b();
        View.inflate(getContext(), R.layout.player_control_view, this);
        e eVar = new e(this);
        this.a = eVar;
        this.f = 15000;
        this.g = 15000;
        this.h = 3000;
        if (isInEditMode()) {
            return;
        }
        c cVar = new c();
        eVar.d.setOnClickListener(cVar);
        eVar.e.setOnClickListener(cVar);
        eVar.f.setOnClickListener(cVar);
        eVar.h.setOnClickListener(cVar);
        eVar.g.setOnClickListener(cVar);
        eVar.a.setOnSeekBarChangeListener(cVar);
        eVar.a.setMax(1000);
        PausePlayButton pausePlayButton = eVar.d;
        pausePlayButton.setPauseDrawable(f(pausePlayButton.getPauseDrawable()));
        PausePlayButton pausePlayButton2 = eVar.d;
        pausePlayButton2.setPlayDrawable(f(pausePlayButton2.getPlayDrawable()));
        ImageButton imageButton = eVar.e;
        imageButton.setImageDrawable(f(imageButton.getDrawable()));
        ImageButton imageButton2 = eVar.f;
        imageButton2.setImageDrawable(f(imageButton2.getDrawable()));
        ImageButton imageButton3 = eVar.g;
        imageButton3.setImageDrawable(f(imageButton3.getDrawable()));
        ImageButton imageButton4 = eVar.h;
        imageButton4.setImageDrawable(f(imageButton4.getDrawable()));
        eVar.g.setVisibility(4);
        eVar.h.setVisibility(4);
        c();
    }
}

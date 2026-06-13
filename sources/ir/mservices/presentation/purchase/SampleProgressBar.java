package ir.mservices.presentation.purchase;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.bj;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class SampleProgressBar extends bj {
    public int V;
    public View W;
    public TextView a0;
    public ImageView b0;
    public ProgressBar c0;
    public LProgressWheel d0;
    public ImageView e0;
    public ImageView f0;

    public SampleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void c() {
        this.d0.setVisibility(8);
        this.c0.setVisibility(0);
        this.e0.setVisibility(8);
        this.f0.setVisibility(0);
        this.W.setVisibility(8);
        this.V = 3;
    }

    @Override // defpackage.bj
    public int getState() {
        return this.V;
    }

    @Override // defpackage.bj
    public final void q() {
        w();
        this.c0.setProgress(0);
    }

    @Override // defpackage.bj
    public final void s(Context context) {
        this.d0 = (LProgressWheel) bj.U.inflate(R.layout.loading_small_white, (ViewGroup) this, false);
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(16.0f, context), qk2.c(16.0f, context));
        ((FrameLayout.LayoutParams) dVar).gravity = 17;
        this.d0.setLayoutParams(dVar);
        this.d0.setBarColor(getResources().getColor(R.color.green));
        this.c0 = (ProgressBar) bj.U.inflate(R.layout.download_btn_wheel_progress, (ViewGroup) null);
        FrameLayout.d dVar2 = new FrameLayout.d(qk2.c(23.0f, context), qk2.c(23.0f, context));
        ((FrameLayout.LayoutParams) dVar2).gravity = 17;
        this.c0.setLayoutParams(dVar2);
        this.c0.setProgressDrawable(ContextCompat.getDrawable(context, R.drawable.design_download_btn_progresswheel_green));
        this.e0 = new ImageView(context);
        this.f0 = new ImageView(context);
        this.e0.setLayoutParams(dVar2);
        this.f0.setLayoutParams(dVar2);
        this.e0.setImageResource(R.drawable.ic_library_puse_green);
        this.e0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f0.setImageResource(R.drawable.ic_library_play_green);
        this.f0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        View viewInflate = bj.U.inflate(R.layout.layout_sample_btn, (ViewGroup) null);
        this.W = viewInflate;
        this.a0 = (TextView) viewInflate.findViewById(R.id.title);
        this.b0 = (ImageView) this.W.findViewById(R.id.icon);
        addView(this.W);
        addView(this.c0);
        addView(this.d0);
        addView(this.f0);
        addView(this.e0);
        w();
        int color = ContextCompat.getColor(context, R.color.green);
        this.a0.setTextColor(color);
        this.b0.setColorFilter(color);
        this.e0.setColorFilter(color);
        this.f0.setColorFilter(color);
        this.d0.setBarColor(color);
    }

    @Override // defpackage.bj
    public void setProgress(int i) {
        this.c0.setProgress(i);
        u();
    }

    @Override // defpackage.bj
    public final void t() {
        w();
        this.a0.setText(SpannableStringBuilder.valueOf(getResources().getString(R.string.read_sample)));
        this.b0.setVisibility(8);
    }

    @Override // defpackage.bj
    public final void u() {
        this.d0.setVisibility(8);
        this.c0.setVisibility(0);
        this.e0.setVisibility(0);
        this.f0.setVisibility(8);
        this.W.setVisibility(8);
        this.V = 2;
    }

    @Override // defpackage.bj
    public final void v() {
        c();
        this.V = 5;
    }

    @Override // defpackage.bj
    public final void w() {
        this.c0.setVisibility(8);
        this.d0.setVisibility(8);
        this.e0.setVisibility(8);
        this.f0.setVisibility(8);
        this.W.setVisibility(0);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void x() {
        this.c0.setVisibility(8);
        this.d0.setVisibility(0);
        this.e0.setVisibility(8);
        this.f0.setVisibility(8);
        this.W.setVisibility(8);
        this.V = 1;
    }

    public SampleProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = 0;
    }
}

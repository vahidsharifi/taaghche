package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nm extends bj {
    public int V;
    public BookCoverImageView W;
    public LProgressWheel a0;
    public ProgressBar b0;
    public ImageView c0;
    public ImageView d0;

    public nm(Context context) {
        super(context);
        this.V = 0;
    }

    public abstract void A();

    public abstract void B();

    @Override // defpackage.bj
    public final void c() {
        y();
        this.b0.setVisibility(0);
        this.a0.setVisibility(8);
        this.c0.setVisibility(8);
        this.d0.setVisibility(0);
        this.V = 3;
    }

    @Override // defpackage.bj
    public int getState() {
        return this.V;
    }

    @Override // carbon.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A();
    }

    @Override // carbon.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // defpackage.bj
    public final void q() {
        w();
    }

    @Override // defpackage.bj
    public final void s(Context context) {
        this.W = new BookCoverImageView(context);
        this.b0 = (ProgressBar) LayoutInflater.from(context).inflate(R.layout.wheel_progress, (ViewGroup) null);
        this.a0 = new LProgressWheel(context);
        this.c0 = new ImageView(context);
        this.d0 = new ImageView(context);
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(20.0f, context), qk2.c(20.0f, context));
        ((FrameLayout.LayoutParams) dVar).gravity = 17;
        this.a0.setBarColor(-1);
        this.a0.setBarWidth(qk2.c(1.0f, context));
        this.a0.setLayoutParams(dVar);
        this.a0.setIndeterminate(true);
        FrameLayout.d dVar2 = new FrameLayout.d(qk2.c(50.0f, context), qk2.c(50.0f, context));
        ((FrameLayout.LayoutParams) dVar2).gravity = 17;
        this.c0.setLayoutParams(dVar2);
        this.d0.setLayoutParams(dVar2);
        this.c0.setImageResource(R.drawable.ic_library_puse);
        this.c0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.d0.setImageResource(R.drawable.ic_library_play);
        this.d0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        FrameLayout.d dVar3 = new FrameLayout.d(qk2.c(48.0f, context), qk2.c(48.0f, context));
        ((FrameLayout.LayoutParams) dVar3).gravity = 17;
        this.b0.setLayoutParams(dVar3);
        this.W.setLayoutParams(new FrameLayout.d(-1, -1));
        this.W.getClass();
        this.W.setElevation(0.0f);
        setElevation(qk2.c(8.0f, context));
        addView(this.W);
        addView(this.b0);
        addView(this.a0);
        addView(this.c0);
        addView(this.d0);
        w();
    }

    public void setOffLabel(String str) {
        this.W.setOffLabel(str);
    }

    @Override // defpackage.bj
    public void setProgress(int i) {
        ProgressBar progressBar = this.b0;
        double d = i;
        Double.isNaN(d);
        progressBar.setProgress((int) (d * 3.6d));
        u();
    }

    @Override // defpackage.bj
    public final void t() {
        w();
    }

    @Override // defpackage.bj
    public final void u() {
        y();
        this.a0.setVisibility(8);
        this.d0.setVisibility(8);
        this.b0.setVisibility(0);
        this.c0.setVisibility(0);
        this.V = 2;
    }

    @Override // defpackage.bj
    public final void v() {
        c();
        this.V = 5;
    }

    @Override // defpackage.bj
    public final void w() {
        this.W.t();
        this.b0.setVisibility(8);
        this.a0.setVisibility(8);
        this.c0.setVisibility(8);
        this.d0.setVisibility(8);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void x() {
        y();
        this.b0.setVisibility(8);
        this.c0.setVisibility(8);
        this.d0.setVisibility(8);
        this.a0.setVisibility(0);
        this.V = 1;
    }

    public final void y() {
        this.W.f0.setVisibility(0);
    }

    public final void z() {
        this.W.w();
    }

    public nm(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
    }

    public nm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = 0;
    }
}

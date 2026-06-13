package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class te extends BookCoverImageView implements zf {
    public LProgressWheel o0;

    public te(Context context) {
        super(context);
        G(context);
    }

    public final void G(Context context) {
        setAudioBookCover(true);
        this.o0 = new LProgressWheel(context);
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(20.0f, context), qk2.c(20.0f, context));
        ((FrameLayout.LayoutParams) dVar).gravity = 17;
        this.o0.setBarColor(-1);
        this.o0.setBarWidth(qk2.c(1.0f, context));
        this.o0.setLayoutParams(dVar);
        this.o0.setIndeterminate(true);
        addView(this.o0);
    }

    public abstract void H();

    public abstract void I();

    @Override // defpackage.zf
    public final void a() {
        v();
        ew2<Drawable> ew2VarM = qk2.f(this.U).m(Integer.valueOf(R.drawable.ic_player_pause));
        ew2VarM.C(new mm(this));
        ew2VarM.B(this.d0);
        t();
        this.o0.setVisibility(8);
    }

    @Override // defpackage.zf
    public final void c() {
        u();
        B();
        t();
        this.o0.setVisibility(8);
    }

    @Override // defpackage.zf
    public final void d(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, int i) {
        c();
    }

    @Override // defpackage.zf
    public final void e(boolean z, boolean z2) {
        u();
        v();
        this.f0.setVisibility(0);
        this.o0.setVisibility(0);
    }

    @Override // carbon.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H();
    }

    @Override // carbon.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        I();
    }

    public void setBuyTitle(String str) {
    }

    public te(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        G(context);
    }

    public te(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        G(context);
    }
}

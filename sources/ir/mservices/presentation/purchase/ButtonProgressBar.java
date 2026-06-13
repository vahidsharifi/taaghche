package ir.mservices.presentation.purchase;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.bj;
import defpackage.mc;
import defpackage.qk2;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class ButtonProgressBar extends bj {
    public int V;
    public final Context W;
    public View a0;
    public TextView b0;
    public TextView c0;
    public TextView d0;
    public TextView e0;
    public ProgressBar f0;
    public LProgressWheel g0;
    public ImageView h0;
    public ImageView i0;
    public View j0;
    public ImageView k0;
    public TextView l0;
    public int m0;

    public ButtonProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
        this.m0 = 0;
        this.W = context;
    }

    private void setOldPrice(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder == null || spannableStringBuilder.length() <= 0) {
            this.c0.setVisibility(8);
        } else {
            this.c0.setVisibility(0);
            this.c0.setTextNormally(spannableStringBuilder);
        }
        this.d0.setVisibility(0);
        this.e0.setVisibility(0);
    }

    @Override // defpackage.bj
    public final void c() {
        this.g0.setVisibility(8);
        this.f0.setVisibility(0);
        this.h0.setVisibility(8);
        this.i0.setVisibility(0);
        this.a0.setVisibility(8);
        this.V = 3;
    }

    @Override // defpackage.bj
    public int getState() {
        return this.V;
    }

    @Override // defpackage.bj
    public final void q() {
        w();
        this.f0.setProgress(0);
    }

    @Override // defpackage.bj
    public final void s(Context context) {
        this.g0 = (LProgressWheel) bj.U.inflate(R.layout.loading_small_white, (ViewGroup) this, false);
        FrameLayout.d dVar = new FrameLayout.d(qk2.c(16.0f, context), qk2.c(16.0f, context));
        ((FrameLayout.LayoutParams) dVar).gravity = 17;
        this.g0.setLayoutParams(dVar);
        this.f0 = (ProgressBar) LayoutInflater.from(context).inflate(R.layout.download_btn_wheel_progress, (ViewGroup) null);
        FrameLayout.d dVar2 = new FrameLayout.d(qk2.c(23.0f, context), qk2.c(23.0f, context));
        ((FrameLayout.LayoutParams) dVar2).gravity = 17;
        this.f0.setLayoutParams(dVar2);
        this.h0 = new ImageView(context);
        this.i0 = new ImageView(context);
        this.h0.setLayoutParams(dVar2);
        this.i0.setLayoutParams(dVar2);
        this.h0.setImageResource(R.drawable.ic_library_puse);
        this.h0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.i0.setImageResource(R.drawable.ic_library_play);
        this.i0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        View viewInflate = bj.U.inflate(R.layout.layout_buy_book_btn, (ViewGroup) null);
        this.a0 = viewInflate;
        this.b0 = (TextView) viewInflate.findViewById(R.id.currentPrice);
        TextView textView = (TextView) this.a0.findViewById(R.id.oldPrice);
        this.c0 = textView;
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        this.d0 = (TextView) this.a0.findViewById(R.id.titleKey);
        this.e0 = (TextView) this.a0.findViewById(R.id.titleDivider);
        this.j0 = this.a0.findViewById(R.id.subscriptionPanel);
        this.k0 = (ImageView) this.a0.findViewById(R.id.subscriptionImg);
        this.l0 = (TextView) this.a0.findViewById(R.id.subscriptionTitle);
        setForegroundGravity(17);
        FrameLayout.d dVar3 = new FrameLayout.d(-1, -1);
        ((FrameLayout.LayoutParams) dVar3).gravity = 17;
        addView(this.a0, dVar3);
        addView(this.f0);
        addView(this.g0);
        addView(this.i0);
        addView(this.h0);
        w();
    }

    @Override // defpackage.bj
    public void setProgress(int i) {
        this.f0.setProgress(i);
        u();
    }

    public void setTextColor(int i) {
        this.b0.setTextColor(i);
    }

    @Override // defpackage.bj
    public final void t() {
        if (this.m0 == 2) {
            return;
        }
        w();
    }

    @Override // defpackage.bj
    public final void u() {
        this.g0.setVisibility(8);
        this.f0.setVisibility(0);
        this.h0.setVisibility(0);
        this.i0.setVisibility(8);
        this.a0.setVisibility(4);
        this.V = 2;
    }

    @Override // defpackage.bj
    public final void v() {
        c();
        this.V = 5;
    }

    @Override // defpackage.bj
    public final void w() {
        this.f0.setVisibility(8);
        this.g0.setVisibility(8);
        this.h0.setVisibility(8);
        this.i0.setVisibility(8);
        this.a0.setVisibility(0);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void x() {
        this.f0.setVisibility(8);
        this.g0.setVisibility(0);
        this.h0.setVisibility(8);
        this.i0.setVisibility(8);
        this.a0.setVisibility(4);
        this.V = 1;
    }

    public final void y(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, int i) {
        if (spannableStringBuilder == null) {
            return;
        }
        this.m0 = i;
        this.b0.setTextNormally(spannableStringBuilder);
        this.l0.setTextNormally(spannableStringBuilder);
        if (i == 1) {
            setOldPrice(spannableStringBuilder2);
            return;
        }
        if (i == 0) {
            z();
            return;
        }
        if (i == 2) {
            setOldPrice(spannableStringBuilder2);
            mc mcVarB = qk3.b();
            this.d0.setTextColor(mcVarB.z0(this.W));
            this.e0.setTextColor(mcVarB.z0(this.W));
            this.c0.setTextColor(mcVarB.z0(this.W));
            this.b0.setTextColor(mcVarB.z0(this.W));
            this.g0.setBarColor(mcVarB.z0(this.W));
            this.f0.setProgressDrawable(ContextCompat.getDrawable(this.W, R.drawable.design_download_btn_progresswheel_green));
            return;
        }
        if (i == 3) {
            FrameLayout.d dVar = new FrameLayout.d(qk2.c(12.0f, this.W), qk2.c(12.0f, this.W));
            ((FrameLayout.LayoutParams) dVar).gravity = 17;
            this.g0.setLayoutParams(dVar);
            z();
            this.b0.setTextSize(0, getResources().getDimension(R.dimen.text_size_small));
            this.b0.getLayoutParams().height = -2;
            return;
        }
        if (i == 4) {
            this.d0.setVisibility(8);
            this.e0.setVisibility(8);
            this.c0.setVisibility(8);
            this.b0.setVisibility(8);
            this.j0.setVisibility(0);
            this.l0.setVisibility(0);
            this.l0.setTextColor(ContextCompat.getColor(this.W, R.color.white));
            this.l0.setTextSize(0, this.W.getResources().getDimension(R.dimen.text_size_medium));
            this.k0.setVisibility(0);
            qk2.f(this.W).m(Integer.valueOf(R.drawable.ic_infinity_new)).B(this.k0);
            this.k0.setColorFilter(ContextCompat.getColor(this.W, R.color.white));
            this.k0.getLayoutParams().height = qk2.c(24.0f, this.W);
            this.k0.getLayoutParams().width = qk2.c(24.0f, this.W);
            setBackground(ContextCompat.getDrawable(this.W, R.drawable.design_bookdetails_fill_infinity));
            this.g0.setBarColor(ContextCompat.getColor(this.W, R.color.white));
            return;
        }
        if (i == 5) {
            setOldPrice(spannableStringBuilder2);
            setBackground(qk3.b().l1(this.W));
            this.d0.setTextColor(ContextCompat.getColor(this.W, R.color.green));
            this.e0.setTextColor(ContextCompat.getColor(this.W, R.color.green));
            this.c0.setTextColor(ContextCompat.getColor(this.W, R.color.green));
            this.b0.setTextColor(ContextCompat.getColor(this.W, R.color.green));
            this.g0.setBarColor(ContextCompat.getColor(this.W, R.color.green));
            this.f0.setProgressDrawable(ContextCompat.getDrawable(this.W, R.drawable.design_download_btn_progresswheel_green));
            return;
        }
        if (i == 6) {
            this.d0.setVisibility(8);
            this.e0.setVisibility(8);
            this.c0.setVisibility(8);
            this.b0.setVisibility(8);
            this.j0.setVisibility(0);
            this.l0.setVisibility(0);
            this.l0.setTextColor(ContextCompat.getColor(this.W, R.color.dark_orange));
            this.l0.setTextSize(0, this.W.getResources().getDimension(R.dimen.text_size_medium));
            this.k0.setVisibility(0);
            qk2.f(this.W).m(Integer.valueOf(R.drawable.ic_infinity_new)).B(this.k0);
            this.k0.setColorFilter(ContextCompat.getColor(this.W, R.color.dark_orange));
            this.k0.getLayoutParams().height = qk2.c(24.0f, this.W);
            this.k0.getLayoutParams().width = qk2.c(24.0f, this.W);
            setBackground(ContextCompat.getDrawable(this.W, R.drawable.design_bookdetails_stroke_infinity));
            this.g0.setBarColor(ContextCompat.getColor(this.W, R.color.dark_orange));
            return;
        }
        if (i == 7) {
            setOldPrice(spannableStringBuilder2);
            setBackground(ContextCompat.getDrawable(this.W, R.drawable.design_bookdetails));
            int color = ContextCompat.getColor(this.W, R.color.white);
            this.d0.setTextColor(color);
            this.e0.setTextColor(color);
            this.c0.setTextColor(ContextCompat.getColor(this.W, R.color.text_light_secondary));
            this.b0.setTextColor(color);
            this.g0.setBarColor(color);
            this.f0.setProgressDrawable(ContextCompat.getDrawable(this.W, R.drawable.design_download_btn_progresswheel_white));
            return;
        }
        if (i == 8) {
            setOldPrice(spannableStringBuilder2);
            setBackground(ContextCompat.getDrawable(this.W, R.drawable.design_bookdetails));
            int color2 = ContextCompat.getColor(this.W, R.color.white);
            this.d0.setTextColor(color2);
            this.e0.setTextColor(color2);
            this.c0.setTextColor(ContextCompat.getColor(this.W, R.color.text_light_secondary));
            this.b0.setTextColor(color2);
            this.g0.setBarColor(color2);
            this.f0.setProgressDrawable(ContextCompat.getDrawable(this.W, R.drawable.design_download_btn_progresswheel_white));
            return;
        }
        if (i == 9) {
            this.d0.setVisibility(8);
            this.e0.setVisibility(8);
            this.c0.setVisibility(8);
            this.b0.setVisibility(8);
            this.j0.setVisibility(0);
            this.l0.setVisibility(0);
            this.l0.setTextSize(0, this.W.getResources().getDimension(R.dimen.text_size_medium));
            this.l0.setTextColor(ContextCompat.getColor(this.W, R.color.dark_orange));
            this.k0.setVisibility(0);
            qk2.f(this.W).m(Integer.valueOf(R.drawable.ic_lock)).B(this.k0);
            this.k0.setColorFilter(ContextCompat.getColor(this.W, R.color.dark_orange));
            this.k0.getLayoutParams().height = qk2.c(24.0f, this.W);
            this.k0.getLayoutParams().width = qk2.c(24.0f, this.W);
            setBackground(ContextCompat.getDrawable(this.W, R.drawable.design_bookdetails_stroke_infinity));
            this.g0.setBarColor(ContextCompat.getColor(this.W, R.color.dark_orange));
        }
    }

    public final void z() {
        this.d0.setVisibility(8);
        this.e0.setVisibility(8);
        this.c0.setVisibility(8);
        this.b0.setVisibility(0);
    }

    public ButtonProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = 0;
        this.m0 = 0;
        this.W = context;
    }
}

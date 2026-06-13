package ir.mservices.presentation.purchase;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import defpackage.kb;
import defpackage.ti;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class SampleAudioProgressBar extends ti {
    public int b;
    public LProgressWheel c;
    public ProgressBar d;
    public View e;
    public TextView f;
    public ImageView g;

    public SampleAudioProgressBar(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
    }

    public void a() {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        getTitle().setText(getContext().getResources().getString(R.string.pause));
        getIcon().setImageResource(R.drawable.ic_stop_new);
        this.b = 3;
    }

    @Override // defpackage.ti
    public final void b() {
        addView(getTextAndIconPanel());
        addView(getDownloadProgress());
        addView(getWaitingProgress());
    }

    public void c() {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        this.b = 2;
        getTitle().setText(getContext().getResources().getString(R.string.sample));
        getIcon().setImageResource(R.drawable.ic_play_sample_new);
    }

    public void d(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, int i) {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        getTitle().setText(getContext().getResources().getString(R.string.sample));
        getIcon().setImageResource(R.drawable.ic_play_sample_new);
        this.b = 0;
    }

    public void e(boolean z, boolean z2) {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(0);
        getTextAndIconPanel().setVisibility(8);
        this.b = 1;
    }

    @Override // defpackage.ti
    @SuppressLint({"InflateParams"})
    public final void f(Context context, FrameLayout.LayoutParams layoutParams) {
        View viewInflate = getLayoutInflater().inflate(R.layout.download_btn_wheel_progress, (ViewGroup) null, false);
        kb.d(viewInflate, "null cannot be cast to non-null type android.widget.ProgressBar");
        ProgressBar progressBar = (ProgressBar) viewInflate;
        setDownloadProgress(progressBar);
        progressBar.setLayoutParams(layoutParams);
        progressBar.setProgressDrawable(ContextCompat.getDrawable(context, R.drawable.design_download_btn_progresswheel_green));
    }

    @Override // defpackage.ti
    @SuppressLint({"InflateParams"})
    public final void g(Context context, FrameLayout.LayoutParams layoutParams) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_audio_sample_btn, (ViewGroup) null, false);
        kb.e(viewInflate, "layoutInflater.inflate(R…_sample_btn, null, false)");
        setTextAndIconPanel(viewInflate);
        View viewFindViewById = getTextAndIconPanel().findViewById(R.id.title);
        kb.e(viewFindViewById, "textAndIconPanel.findViewById(R.id.title)");
        setTitle((TextView) viewFindViewById);
        View viewFindViewById2 = getTextAndIconPanel().findViewById(R.id.icon);
        kb.e(viewFindViewById2, "textAndIconPanel.findViewById(R.id.icon)");
        setIcon((ImageView) viewFindViewById2);
    }

    public final ProgressBar getDownloadProgress() {
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            return progressBar;
        }
        kb.m("downloadProgress");
        throw null;
    }

    public final ImageView getIcon() {
        ImageView imageView = this.g;
        if (imageView != null) {
            return imageView;
        }
        kb.m("icon");
        throw null;
    }

    public final int getState() {
        return this.b;
    }

    public final View getTextAndIconPanel() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        kb.m("textAndIconPanel");
        throw null;
    }

    public final TextView getTitle() {
        TextView textView = this.f;
        if (textView != null) {
            return textView;
        }
        kb.m("title");
        throw null;
    }

    public final LProgressWheel getWaitingProgress() {
        LProgressWheel lProgressWheel = this.c;
        if (lProgressWheel != null) {
            return lProgressWheel;
        }
        kb.m("waitingProgress");
        throw null;
    }

    @Override // defpackage.ti
    @SuppressLint({"InflateParams"})
    public final void h(Context context, FrameLayout.LayoutParams layoutParams) {
        View viewInflate = getLayoutInflater().inflate(R.layout.loading_small_white, (ViewGroup) null, false);
        kb.d(viewInflate, "null cannot be cast to non-null type ir.mservices.presentation.LProgressWheel");
        LProgressWheel lProgressWheel = (LProgressWheel) viewInflate;
        setWaitingProgress(lProgressWheel);
        lProgressWheel.setLayoutParams(layoutParams);
        lProgressWheel.setBarColor(ContextCompat.getColor(context, R.color.green));
    }

    @Override // defpackage.ti
    public void setBuyTitle(String str) {
    }

    public final void setDownloadProgress(ProgressBar progressBar) {
        kb.f(progressBar, "<set-?>");
        this.d = progressBar;
    }

    public final void setIcon(ImageView imageView) {
        kb.f(imageView, "<set-?>");
        this.g = imageView;
    }

    public final void setState(int i) {
        this.b = i;
    }

    public final void setTextAndIconPanel(View view) {
        kb.f(view, "<set-?>");
        this.e = view;
    }

    public final void setTitle(TextView textView) {
        kb.f(textView, "<set-?>");
        this.f = textView;
    }

    public final void setWaitingProgress(LProgressWheel lProgressWheel) {
        kb.f(lProgressWheel, "<set-?>");
        this.c = lProgressWheel;
    }

    public SampleAudioProgressBar(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
    }
}

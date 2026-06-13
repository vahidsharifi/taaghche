package ir.mservices.presentation.purchase;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import defpackage.kb;
import defpackage.qk2;
import ir.mservices.mybook.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class InfinityAudioProgressBar extends SampleAudioProgressBar {
    public InfinityAudioProgressBar(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
    }

    @Override // ir.mservices.presentation.purchase.SampleAudioProgressBar, defpackage.zf
    public final void a() {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        getTitle().setText(getContext().getResources().getString(R.string.pause));
        getTitle().setTextColor(ContextCompat.getColor(getContext(), R.color.white));
        qk2.f(getContext()).m(Integer.valueOf(R.drawable.ic_stop_new)).B(getIcon());
        getIcon().setColorFilter(ContextCompat.getColor(getContext(), R.color.white));
        getIcon().getLayoutParams().height = qk2.c(18.0f, getContext());
        getIcon().getLayoutParams().width = qk2.c(18.0f, getContext());
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_fill_infinity));
        setState(3);
    }

    @Override // ir.mservices.presentation.purchase.SampleAudioProgressBar, defpackage.zf
    public final void c() {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        getTitle().setText(getContext().getResources().getString(R.string.play_from_infinity));
        getTitle().setTextColor(ContextCompat.getColor(getContext(), R.color.white));
        qk2.f(getContext()).m(Integer.valueOf(R.drawable.ic_play_infinity)).B(getIcon());
        getIcon().setColorFilter(ContextCompat.getColor(getContext(), R.color.white));
        getIcon().getLayoutParams().height = qk2.c(24.0f, getContext());
        getIcon().getLayoutParams().width = qk2.c(24.0f, getContext());
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_fill_infinity));
        setState(2);
    }

    @Override // ir.mservices.presentation.purchase.SampleAudioProgressBar, defpackage.zf
    public final void d(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, int i) {
        getDownloadProgress().setVisibility(8);
        getWaitingProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(0);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_play_infinity);
        if (i == 0) {
            getTitle().setSpannableStringBuilder(spannableStringBuilder);
            getTitle().setTextColor(ContextCompat.getColor(getContext(), R.color.white));
            getTitle().setTextSize(0, getContext().getResources().getDimension(R.dimen.text_size_medium));
            qk2.f(getContext()).m(numValueOf).B(getIcon());
            getIcon().setColorFilter(ContextCompat.getColor(getContext(), R.color.white));
            getIcon().getLayoutParams().height = qk2.c(24.0f, getContext());
            getIcon().getLayoutParams().width = qk2.c(24.0f, getContext());
            setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_fill_infinity));
        } else if (i == 1) {
            getTitle().setSpannableStringBuilder(spannableStringBuilder);
            getTitle().setTextColor(ContextCompat.getColor(getContext(), R.color.dark_orange));
            getTitle().setTextSize(0, getContext().getResources().getDimension(R.dimen.text_size_medium));
            qk2.f(getContext()).m(numValueOf).B(getIcon());
            getIcon().setColorFilter(ContextCompat.getColor(getContext(), R.color.dark_orange));
            getIcon().getLayoutParams().height = qk2.c(24.0f, getContext());
            getIcon().getLayoutParams().width = qk2.c(24.0f, getContext());
            setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_stroke_infinity));
        } else if (i == 2) {
            getTitle().setText(getContext().getResources().getString(R.string.download_from_infinity));
            getTitle().setTextColor(ContextCompat.getColor(getContext(), R.color.dark_orange));
            getTitle().setTextSize(0, getContext().getResources().getDimension(R.dimen.text_size_medium));
            qk2.f(getContext()).m(Integer.valueOf(R.drawable.ic_lock)).B(getIcon());
            getIcon().setColorFilter(ContextCompat.getColor(getContext(), R.color.dark_orange));
            getIcon().getLayoutParams().height = qk2.c(24.0f, getContext());
            getIcon().getLayoutParams().width = qk2.c(24.0f, getContext());
            setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_stroke_infinity));
        }
        setState(0);
    }

    @Override // ir.mservices.presentation.purchase.SampleAudioProgressBar, defpackage.zf
    public final void e(boolean z, boolean z2) {
        getDownloadProgress().setVisibility(8);
        getTextAndIconPanel().setVisibility(8);
        if (z) {
            setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_fill_infinity));
            getWaitingProgress().setBarColor(ContextCompat.getColor(getContext(), R.color.white));
        } else {
            setBackground(ContextCompat.getDrawable(getContext(), R.drawable.design_bookdetails_stroke_infinity));
            getWaitingProgress().setBarColor(ContextCompat.getColor(getContext(), R.color.dark_orange));
        }
        getWaitingProgress().setVisibility(0);
        setState(1);
    }

    @Override // ir.mservices.presentation.purchase.SampleAudioProgressBar, defpackage.ti
    public void setBuyTitle(String str) {
    }

    public InfinityAudioProgressBar(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
    }
}

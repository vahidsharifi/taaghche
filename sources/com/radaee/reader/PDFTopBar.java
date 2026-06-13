package com.radaee.reader;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class PDFTopBar {
    private RelativeLayout m_parent;
    private View m_view;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            PDFTopBar.this.m_view.setVisibility(0);
        }
    }

    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            PDFTopBar.this.m_view.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public PDFTopBar(RelativeLayout relativeLayout, int i) {
        this.m_parent = null;
        this.m_view = null;
        this.m_view = LayoutInflater.from(relativeLayout.getContext()).inflate(i, (ViewGroup) null);
        this.m_parent = relativeLayout;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(14);
        this.m_parent.addView(this.m_view, layoutParams);
        this.m_view.setVisibility(4);
    }

    public final int BarGetHeight() {
        return this.m_view.getHeight();
    }

    public final View BarGetView() {
        return this.m_view;
    }

    public final void BarHide() {
        this.m_view.clearAnimation();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.m_view.getHeight());
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new b());
        this.m_view.startAnimation(translateAnimation);
    }

    public final void BarShow() {
        this.m_view.clearAnimation();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -this.m_view.getHeight(), 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setAnimationListener(new a());
        this.m_view.startAnimation(translateAnimation);
    }

    public final void BarSwitch(PDFTopBar pDFTopBar) {
        if (pDFTopBar != null) {
            this.m_view.setVisibility(4);
            pDFTopBar.m_view.setVisibility(0);
        }
    }
}

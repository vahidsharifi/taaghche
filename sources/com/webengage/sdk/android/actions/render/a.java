package com.webengage.sdk.android.actions.render;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static Animation a(String str, Animation.AnimationListener animationListener, long j) {
        Animation alphaAnimation;
        if ("TOP_IN".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, -1.0f, 2, 0.0f);
        } else if ("TOP_OUT".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, -1.0f);
        } else if ("BOTTOM_IN".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 1.0f, 2, 0.0f);
        } else if ("BOTTOM_OUT".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, 1.0f);
        } else if ("LEFT_IN".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, -1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        } else if ("LEFT_OUT".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
        } else if ("RIGHT_IN".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        } else if ("RIGHT_OUT".equals(str)) {
            alphaAnimation = new TranslateAnimation(2, 0.0f, 2, 1.0f, 2, 0.0f, 2, 0.0f);
        } else if ("FADE_IN".equals(str)) {
            alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        } else {
            if (!"FADE_OUT".equals(str)) {
                return null;
            }
            alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        }
        alphaAnimation.setDuration(j);
        alphaAnimation.setAnimationListener(animationListener);
        return alphaAnimation;
    }
}

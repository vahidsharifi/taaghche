package defpackage;

import android.animation.ValueAnimator;
import ir.mservices.presentation.components.otp.OtpView;

/* JADX INFO: loaded from: classes3.dex */
public final class md2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ OtpView a;

    public md2(OtpView otpView) {
        this.a = otpView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        OtpView otpView = this.a;
        otpView.h.setTextSize(otpView.getTextSize() * fFloatValue);
        this.a.h.setAlpha((int) (255.0f * fFloatValue));
        this.a.postInvalidate();
    }
}

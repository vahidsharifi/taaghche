package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public final class pp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public pp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static pp1 a(@NonNull View view) {
        int i = R.id.flPlayPauseContainer;
        if (((FrameLayout) ViewBindings.findChildViewById(view, R.id.flPlayPauseContainer)) != null) {
            i = R.id.imgAutoTurnOff;
            if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgAutoTurnOff)) != null) {
                i = R.id.imgNext15Secs;
                if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgNext15Secs)) != null) {
                    i = R.id.imgPlayPause;
                    if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgPlayPause)) != null) {
                        i = R.id.imgPlaybackSpeed;
                        if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgPlaybackSpeed)) != null) {
                            i = R.id.imgPrev15Secs;
                            if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgPrev15Secs)) != null) {
                                i = R.id.llAutoTurnOffContainer;
                                if (((LinearLayout) ViewBindings.findChildViewById(view, R.id.llAutoTurnOffContainer)) != null) {
                                    i = R.id.llPlaybackSpeedContainer;
                                    if (((LinearLayout) ViewBindings.findChildViewById(view, R.id.llPlaybackSpeedContainer)) != null) {
                                        i = R.id.prgControllerLoading;
                                        if (((LProgressWheel) ViewBindings.findChildViewById(view, R.id.prgControllerLoading)) != null) {
                                            i = R.id.txtAutoTurnOff;
                                            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtAutoTurnOff)) != null) {
                                                i = R.id.txtPlaybackSpeed;
                                                if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtPlaybackSpeed)) != null) {
                                                    return new pp1((ConstraintLayout) view);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}

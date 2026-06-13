package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class rp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public rp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static rp1 a(@NonNull View view) {
        int i = R.id.sbPlayerControllerSeekBar;
        if (((AppCompatSeekBar) ViewBindings.findChildViewById(view, R.id.sbPlayerControllerSeekBar)) != null) {
            i = R.id.txtSeekbarCurrentTime;
            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarCurrentTime)) != null) {
                i = R.id.txtSeekbarDurationTime;
                if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarDurationTime)) != null) {
                    i = R.id.txtSeekbarRemainingTime;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarRemainingTime)) != null) {
                        i = R.id.txtSeekbarRemainingTimeSpeed;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarRemainingTimeSpeed)) != null) {
                            i = R.id.txtSeekbarRemainingTimeText;
                            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarRemainingTimeText)) != null) {
                                return new rp1((ConstraintLayout) view);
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

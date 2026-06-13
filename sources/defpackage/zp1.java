package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class zp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public zp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static zp1 a(@NonNull View view) {
        int i = R.id.imgSeekbarDetails;
        if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgSeekbarDetails)) != null) {
            i = R.id.txtSeekbarDetailsText;
            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtSeekbarDetailsText)) != null) {
                return new zp1((ConstraintLayout) view);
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

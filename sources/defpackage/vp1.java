package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.purchase.AudioButtonView;

/* JADX INFO: loaded from: classes3.dex */
public final class vp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public vp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static vp1 a(@NonNull View view) {
        if (((AudioButtonView) ViewBindings.findChildViewById(view, R.id.btnIndexBuyFullVersion)) != null) {
            return new vp1((ConstraintLayout) view);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.btnIndexBuyFullVersion)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}

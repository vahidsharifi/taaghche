package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class yp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @Nullable
    public final View b;

    @Nullable
    public final View c;

    public yp1(@NonNull ConstraintLayout constraintLayout, @Nullable View view, @Nullable View view2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = view2;
    }

    @NonNull
    public static yp1 a(@NonNull View view) {
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btmIndexBuyFullVersion);
        if (viewFindChildViewById != null) {
            vp1.a(viewFindChildViewById);
        }
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutIndexMetadataContainer);
        if (viewFindChildViewById2 != null) {
            tp1.a(viewFindChildViewById2);
        }
        return new yp1((ConstraintLayout) view, ViewBindings.findChildViewById(view, R.id.vIndexSampleLineBottom), ViewBindings.findChildViewById(view, R.id.vIndexSampleLineTop));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}

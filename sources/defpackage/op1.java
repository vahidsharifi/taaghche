package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class op1 implements ViewBinding {

    @NonNull
    public final AppBarLayout a;

    public op1(@NonNull AppBarLayout appBarLayout) {
        this.a = appBarLayout;
    }

    @NonNull
    public static op1 a(@NonNull View view) {
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.toolbarLayout);
        if (viewFindChildViewById == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.toolbarLayout)));
        }
        int i = R.id.imgArrowDown;
        if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.imgArrowDown)) != null) {
            i = R.id.imgToolbarMore;
            if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.imgToolbarMore)) != null) {
                i = R.id.txtToolbarTitle;
                if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtToolbarTitle)) != null) {
                    return new op1((AppBarLayout) view);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}

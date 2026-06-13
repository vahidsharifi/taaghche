package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class up1 implements ViewBinding {

    @NonNull
    public final AppBarLayout a;

    public up1(@NonNull AppBarLayout appBarLayout) {
        this.a = appBarLayout;
    }

    @NonNull
    public static up1 a(@NonNull View view) {
        int i = R.id.tbPlayerIndexToolbar;
        if (((Toolbar) ViewBindings.findChildViewById(view, R.id.tbPlayerIndexToolbar)) != null) {
            i = R.id.toolbarLayout;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.toolbarLayout);
            if (viewFindChildViewById != null) {
                int i2 = R.id.imgIndexBack;
                if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.imgIndexBack)) != null) {
                    i2 = R.id.txtIndexBookTitle;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtIndexBookTitle)) != null) {
                        return new up1((AppBarLayout) view);
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i2)));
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

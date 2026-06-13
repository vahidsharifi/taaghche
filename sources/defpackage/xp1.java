package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.components.progress.CircularProgressBar;

/* JADX INFO: loaded from: classes3.dex */
public final class xp1 implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    public xp1(@NonNull FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    @NonNull
    public static xp1 a(@NonNull View view) {
        int i = R.id.imgIndexProgressCross;
        if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgIndexProgressCross)) != null) {
            i = R.id.prgIndexDownloadProgress;
            if (((CircularProgressBar) ViewBindings.findChildViewById(view, R.id.prgIndexDownloadProgress)) != null) {
                return new xp1((FrameLayout) view);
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

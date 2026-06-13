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

/* JADX INFO: loaded from: classes3.dex */
public final class wp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public wp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static wp1 a(@NonNull View view) {
        int i = R.id.flIndexDownloadAllContainer;
        if (((FrameLayout) ViewBindings.findChildViewById(view, R.id.flIndexDownloadAllContainer)) != null) {
            i = R.id.imgAudioBook;
            if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgAudioBook)) != null) {
                i = R.id.imgIndexDownloadAll;
                if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgIndexDownloadAll)) != null) {
                    i = R.id.indexDownloadAllProgress;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.indexDownloadAllProgress);
                    if (viewFindChildViewById != null) {
                        xp1.a(viewFindChildViewById);
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        if (((LinearLayout) ViewBindings.findChildViewById(view, R.id.llDownloadAll)) == null) {
                            i = R.id.llDownloadAll;
                        } else if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtDownloadAll)) == null) {
                            i = R.id.txtDownloadAll;
                        } else if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexDownloadSize)) == null) {
                            i = R.id.txtIndexDownloadSize;
                        } else if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexRemainingDuration)) == null) {
                            i = R.id.txtIndexRemainingDuration;
                        } else {
                            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexSeparator)) != null) {
                                return new wp1(constraintLayout);
                            }
                            i = R.id.txtIndexSeparator;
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

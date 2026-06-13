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
public final class tp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public tp1(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static tp1 a(@NonNull View view) {
        int i = R.id.imgAuthorsIcon;
        if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgAuthorsIcon)) != null) {
            i = R.id.imgNarratorsIcon;
            if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgNarratorsIcon)) != null) {
                i = R.id.imgRemainingTimeIcon;
                if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgRemainingTimeIcon)) != null) {
                    i = R.id.txtAuthorNames;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtAuthorNames)) != null) {
                        i = R.id.txtIndexDownloadSizeSample;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexDownloadSizeSample)) != null) {
                            i = R.id.txtIndexSampleSeparator;
                            if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexSampleSeparator)) != null) {
                                i = R.id.txtIndexTotalDurationSample;
                                if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtIndexTotalDurationSample)) != null) {
                                    i = R.id.txtNarratorNames;
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtNarratorNames)) != null) {
                                        return new tp1((ConstraintLayout) view);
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

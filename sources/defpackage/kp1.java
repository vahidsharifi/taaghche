package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class kp1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final View b;

    public kp1(@NonNull ConstraintLayout constraintLayout, @NonNull View view) {
        this.a = constraintLayout;
        this.b = view;
    }

    @NonNull
    public static kp1 a(@NonNull View view) {
        int i = R.id.imgBottomSheetHeaderCover;
        if (((BookCoverImageView) ViewBindings.findChildViewById(view, R.id.imgBottomSheetHeaderCover)) != null) {
            i = R.id.imgBtmSheetHeaderArrow;
            if (((AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgBtmSheetHeaderArrow)) != null) {
                i = R.id.imgLine;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.imgLine);
                if (viewFindChildViewById != null) {
                    i = R.id.txtBottomSheetHeaderInfo;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtBottomSheetHeaderInfo)) != null) {
                        i = R.id.txtBottomSheetHeaderTitle;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtBottomSheetHeaderTitle)) != null) {
                            return new kp1((ConstraintLayout) view, viewFindChildViewById);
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

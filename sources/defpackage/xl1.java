package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public final class xl1 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final View b;

    public xl1(@NonNull ConstraintLayout constraintLayout, @NonNull View view) {
        this.a = constraintLayout;
        this.b = view;
    }

    @NonNull
    public static xl1 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_player_index, viewGroup, false);
        int i = R.id.flIndexRowDownloadContainer;
        if (((FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.flIndexRowDownloadContainer)) != null) {
            i = R.id.imgIndexRowDownload;
            if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgIndexRowDownload)) != null) {
                i = R.id.imgIndexRowPlayPause;
                if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgIndexRowPlayPause)) != null) {
                    i = R.id.imgIndexRowTimeOutline;
                    if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgIndexRowTimeOutline)) != null) {
                        i = R.id.layoutIndexRowDownloadProgress;
                        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutIndexRowDownloadProgress);
                        if (viewFindChildViewById != null) {
                            xp1.a(viewFindChildViewById);
                            i = R.id.prgIndexRowLoading;
                            if (((LProgressWheel) ViewBindings.findChildViewById(viewInflate, R.id.prgIndexRowLoading)) != null) {
                                i = R.id.txtIndexRowDuration;
                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtIndexRowDuration)) != null) {
                                    i = R.id.txtIndexRowNum;
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtIndexRowNum)) != null) {
                                        i = R.id.txtIndexRowSize;
                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtIndexRowSize)) != null) {
                                            i = R.id.txtIndexRowTitle;
                                            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtIndexRowTitle)) != null) {
                                                i = R.id.vIndexRowBottomLine;
                                                View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, R.id.vIndexRowBottomLine);
                                                if (viewFindChildViewById2 != null) {
                                                    return new xl1((ConstraintLayout) viewInflate, viewFindChildViewById2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}

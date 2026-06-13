package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;

/* JADX INFO: loaded from: classes3.dex */
public final class cv3 implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    public cv3(@NonNull ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    @NonNull
    public static cv3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.view_player_bottom_panel, viewGroup, false);
        int i = R.id.flBtmPanelPlayPauseContainer;
        if (((FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.flBtmPanelPlayPauseContainer)) != null) {
            i = R.id.imgBtmPanelCancel;
            if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgBtmPanelCancel)) != null) {
                i = R.id.imgBtmPanelCover;
                if (((BookCoverImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgBtmPanelCover)) != null) {
                    i = R.id.imgBtmPanelPlayPause;
                    if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgBtmPanelPlayPause)) != null) {
                        i = R.id.llBtmPanelMetadata;
                        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, R.id.llBtmPanelMetadata)) != null) {
                            i = R.id.prgBtmPanelLoading;
                            if (((LProgressWheel) ViewBindings.findChildViewById(viewInflate, R.id.prgBtmPanelLoading)) != null) {
                                i = R.id.prgBtmPanelProgress;
                                if (((ProgressBar) ViewBindings.findChildViewById(viewInflate, R.id.prgBtmPanelProgress)) != null) {
                                    i = R.id.txtBtmPanelSubtitle;
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtBtmPanelSubtitle)) != null) {
                                        i = R.id.txtBtmPanelTitle;
                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtBtmPanelTitle)) != null) {
                                            return new cv3((ConstraintLayout) viewInflate);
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

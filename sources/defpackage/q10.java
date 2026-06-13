package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentCheckInPrizeBinding;

/* JADX INFO: loaded from: classes2.dex */
public class q10 extends pa1 {
    public static final /* synthetic */ int j = 0;
    public rt0 g;
    public t10 h;
    public FragmentCheckInPrizeBinding i;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i.rootImage.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.i.imgCheckInPrize.getLayoutParams();
        if (configuration.orientation == 1) {
            layoutParams2.width = qk2.c(196.0f, this.a);
            layoutParams2.height = qk2.c(196.0f, this.a);
            layoutParams.topMargin = this.a.getResources().getDimensionPixelOffset(R.dimen.new_large_padding);
            layoutParams.bottomMargin = this.a.getResources().getDimensionPixelOffset(R.dimen.new_large_padding);
        } else {
            layoutParams2.width = qk2.c(196.0f, this.a);
            layoutParams2.height = qk2.c(196.0f, this.a);
            layoutParams.topMargin = this.a.getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
            layoutParams.bottomMargin = this.a.getResources().getDimensionPixelOffset(R.dimen.new_small_padding);
        }
        this.i.rootImage.setLayoutParams(layoutParams);
        this.i.imgCheckInPrize.setLayoutParams(layoutParams2);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h = (t10) arguments.getSerializable("bundle_check_in_prize");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.i = FragmentCheckInPrizeBinding.inflate(layoutInflater);
        t10 t10Var = this.h;
        if (t10Var != null) {
            if (t10Var.imageUri != null) {
                ew2<Bitmap> ew2VarB = qk2.f(this.a).b();
                ew2VarB.K = ma0.f(this.h.imageUri, 0, qk2.c(100.0f, this.a));
                ew2VarB.M = true;
                ew2VarB.z(new p10(this));
            }
            if (!ma0.m(this.h.title)) {
                this.i.txtTitle.setText(this.h.title);
            }
            if (!ma0.m(this.h.message)) {
                this.i.txtDescription.setHtmlText(Html.fromHtml(this.h.message));
            }
            if (ma0.m(this.h.buttonText) || this.h.getDestination().type == 0) {
                this.i.purchase.setVisibility(8);
            } else {
                this.i.purchase.setVisibility(0);
                this.i.purchase.setText(this.h.buttonText);
            }
            if (ma0.m(this.h.coupon)) {
                this.i.copy.setVisibility(8);
            } else {
                this.i.copy.setVisibility(0);
            }
            int i = 2;
            this.i.imgBack.setOnClickListener(new sq1(this, i));
            this.i.copy.setOnClickListener(new vq1(this, i));
            this.i.purchase.setOnClickListener(new jm3(this, i));
        }
        return this.i.getRoot();
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return null;
    }
}

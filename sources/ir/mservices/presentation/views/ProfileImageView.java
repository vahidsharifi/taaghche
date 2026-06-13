package ir.mservices.presentation.views;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.qk2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class ProfileImageView extends FrameLayout {
    public CircleImageView U;
    public ImageView V;
    public ProgressBar W;

    public ProfileImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U = new CircleImageView(context, attributeSet);
        q(context);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setCornerRadius(getHeight() / 2);
    }

    public final void q(Context context) {
        setElevation(qk2.c(9.0f, getContext()));
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(ViewOutlineProvider.PADDED_BOUNDS);
        }
        this.V = new ImageView(context);
        this.W = new ProgressBar(context);
        this.U.setLayoutParams(new FrameLayout.d(-1, -1));
        this.U.setBackgroundColor(-1);
        this.V.setLayoutParams(new FrameLayout.d(-1, -1));
        this.V.setVisibility(4);
        this.V.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.profile_error_cover));
        FrameLayout.d dVar = new FrameLayout.d(-1, -1);
        dVar.setMargins(8, 8, 8, 8);
        this.W.setLayoutParams(dVar);
        this.W.setVisibility(4);
        setForeground(ContextCompat.getDrawable(getContext(), R.drawable.design_circle_overlay_foreground_light));
        addView(this.U);
        addView(this.V);
        addView(this.W);
    }

    public final void r(String str, int i, String str2, boolean z, boolean z2) {
        this.U.b(str, "", i, str2, z, z2, false, null);
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
        this.U.setTag(obj);
    }

    public ProfileImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.U = new CircleImageView(context, attributeSet, i);
        q(context);
    }
}

package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zo1 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public Context U;
    public ImageView V;
    public TextView W;
    public android.widget.FrameLayout a0;
    public android.widget.FrameLayout b0;
    public android.widget.FrameLayout c0;
    public View d0;

    public zo1(Context context) {
        super(context);
        q(context);
    }

    public final void q(Context context) {
        this.U = context;
        setLayoutParams(new FrameLayout.d(-1, -2));
        setMinimumHeight(getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        setBackgroundColor(ContextCompat.getColor(context, R.color.background_color));
        this.V = new ImageView(context);
        FrameLayout.d dVar = new FrameLayout.d(getResources().getDimensionPixelSize(R.dimen.action_bar_height), getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        ((FrameLayout.LayoutParams) dVar).gravity = 5;
        dVar.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.new_large_padding) - qk2.c(20.0f, context), 0);
        this.V.setLayoutParams(dVar);
        this.V.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.V.setImageResource(R.drawable.ic_line_arrow_left_black);
        this.V.setRotationY(180.0f);
        this.V.setContentDescription(getResources().getString(R.string.return_back));
        this.V.setPadding(qk2.c(20.0f, context), qk2.c(20.0f, context), qk2.c(20.0f, context), qk2.c(20.0f, context));
        this.V.setBackground(ContextCompat.getDrawable(context, R.drawable.design_action_bar_item_background));
        this.V.setOnClickListener(new yy(this, 12));
        this.W = (TextView) LayoutInflater.from(context).inflate(R.layout.item_action_bar_title, (ViewGroup) null, false);
        this.b0 = new android.widget.FrameLayout(context);
        FrameLayout.d dVar2 = new FrameLayout.d(-2, -1);
        ((FrameLayout.LayoutParams) dVar2).gravity = 5;
        this.b0.setLayoutParams(dVar2);
        this.a0 = new android.widget.FrameLayout(context);
        FrameLayout.d dVar3 = new FrameLayout.d(-2, -1);
        ((FrameLayout.LayoutParams) dVar3).gravity = 3;
        this.a0.setLayoutParams(dVar3);
        this.c0 = new android.widget.FrameLayout(context);
        FrameLayout.d dVar4 = new FrameLayout.d(-1, -2);
        dVar4.setMargins(0, getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0, 0);
        ((FrameLayout.LayoutParams) dVar4).gravity = 80;
        this.c0.setLayoutParams(dVar4);
        this.d0 = new View(context);
        FrameLayout.d dVar5 = new FrameLayout.d(-1, context.getResources().getDimensionPixelSize(R.dimen.height_divider));
        ((FrameLayout.LayoutParams) dVar5).gravity = 80;
        this.d0.setLayoutParams(dVar5);
        this.d0.setBackgroundColor(ContextCompat.getColor(context, R.color.divider));
        addView(this.V);
        addView(this.W);
        addView(this.b0);
        addView(this.a0);
        addView(this.c0);
        addView(this.d0);
    }

    public abstract void r(View view, int i);

    public final void s(CharSequence charSequence, int i) {
        if (this.W.getText() != null && charSequence != null && charSequence.toString().contains("html")) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(350L);
            this.W.startAnimation(alphaAnimation);
            if (Build.VERSION.SDK_INT > 24) {
                this.W.setText(Html.fromHtml(charSequence.toString(), 63));
            } else {
                this.W.setText(Html.fromHtml(charSequence.toString()));
            }
        } else if (this.W.getText() == null || this.W.getText().toString().equalsIgnoreCase("")) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(350L);
            this.W.startAnimation(alphaAnimation2);
            this.W.setText(charSequence);
        } else if (charSequence == null || charSequence.toString().equalsIgnoreCase("")) {
            this.W.setText("");
        } else {
            this.W.startAnimation(new AlphaAnimation(1.0f, 1.0f));
            this.W.setText(charSequence);
        }
        if (i == 17) {
            this.W.setGravity(17);
            this.b0.setVisibility(0);
            this.a0.setVisibility(0);
            ((FrameLayout.d) this.W.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0, getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0);
            return;
        }
        if (i == 5) {
            this.W.setGravity(21);
            this.b0.setVisibility(8);
            this.a0.setVisibility(0);
            ((FrameLayout.d) this.W.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0, getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0);
            return;
        }
        if (i == 3) {
            this.W.setGravity(19);
            this.b0.setVisibility(0);
            this.a0.setVisibility(8);
            ((FrameLayout.d) this.W.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0, getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0);
        }
    }

    public void setCustomView(View view) {
        this.V.setVisibility(8);
        this.a0.setVisibility(8);
        this.W.setVisibility(8);
        this.b0.setVisibility(0);
        this.b0.getLayoutParams().width = -1;
        this.b0.addView(view);
    }

    public void setLineVisibility(boolean z) {
        if (z) {
            this.d0.setVisibility(0);
        } else {
            this.d0.setVisibility(8);
        }
    }

    public zo1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        q(context);
    }
}

package ir.mservices.presentation.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.qk2;
import defpackage.ty;
import defpackage.x10;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CheckInActionbar extends FrameLayout {
    public ImageView U;
    public TextView V;
    public ImageView W;
    public android.widget.FrameLayout a0;
    public android.widget.FrameLayout b0;
    public android.widget.FrameLayout c0;
    public android.widget.FrameLayout d0;
    public View e0;
    public a f0;

    public interface a {
        void a();

        void b();

        void c();
    }

    public CheckInActionbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setElevation(4.0f);
        FrameLayout.d dVar = new FrameLayout.d(-1, -2);
        dVar.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.new_small_padding));
        setLayoutParams(dVar);
        setMinimumHeight(getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        setBackgroundColor(ContextCompat.getColor(context, R.color.background_color));
        this.U = new ImageView(context);
        FrameLayout.d dVar2 = new FrameLayout.d(getResources().getDimensionPixelSize(R.dimen.action_bar_height), getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        ((FrameLayout.LayoutParams) dVar2).gravity = 5;
        dVar2.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.new_large_padding) - qk2.c(20.0f, context), 0);
        this.U.setLayoutParams(dVar2);
        this.U.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.U.setImageResource(R.drawable.ic_line_arrow_left_black);
        this.U.setRotationY(180.0f);
        this.U.setContentDescription(getResources().getString(R.string.return_back));
        this.U.setPadding(qk2.c(20.0f, context), qk2.c(20.0f, context), qk2.c(20.0f, context), qk2.c(20.0f, context));
        this.U.setBackground(getResources().getDrawable(R.drawable.design_action_bar_item_background));
        this.V = new TextView(context, true);
        FrameLayout.d dVar3 = new FrameLayout.d(-2, getResources().getDimensionPixelSize(R.dimen.action_bar_height));
        this.V.setMaxLines(1);
        this.V.setGravity(17);
        this.V.setTextSize(0, getResources().getDimension(R.dimen.text_size_large));
        this.V.setTextColor(ContextCompat.getColor(context, R.color.text_dark));
        ((FrameLayout.LayoutParams) dVar3).gravity = 21;
        this.V.setText("کنج\u200e\u200cکاو");
        this.V.setLayoutParams(dVar3);
        this.W = new ImageView(context);
        FrameLayout.d dVar4 = new FrameLayout.d(qk2.c(12.0f, context), qk2.c(12.0f, context));
        ((FrameLayout.LayoutParams) dVar4).gravity = 19;
        this.W.setBackground(ContextCompat.getDrawable(context, R.drawable.ic_intro));
        this.W.setLayoutParams(dVar4);
        this.b0 = new android.widget.FrameLayout(context);
        FrameLayout.d dVar5 = new FrameLayout.d(-2, -1);
        ((FrameLayout.LayoutParams) dVar5).gravity = 5;
        this.b0.setLayoutParams(dVar5);
        this.b0.addView(this.U);
        this.b0.setOnClickListener(new x10(this, 7));
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
        this.a0 = frameLayout;
        frameLayout.setVisibility(8);
        FrameLayout.d dVar6 = new FrameLayout.d(-2, -1);
        ((FrameLayout.LayoutParams) dVar6).gravity = 3;
        this.a0.setLayoutParams(dVar6);
        this.a0.setOnClickListener(new ir.mservices.presentation.actionbar.a(this));
        android.widget.FrameLayout frameLayout2 = this.a0;
        TextView textView = new TextView(context);
        FrameLayout.d dVar7 = new FrameLayout.d(-2, qk2.c(24.0f, context));
        dVar7.setMargins((int) getResources().getDimension(R.dimen.new_small_padding), 0, 0, 0);
        ((FrameLayout.LayoutParams) dVar7).gravity = 8388627;
        textView.setLayoutParams(dVar7);
        textView.setText("فهرست کنج\u200cها");
        textView.setTextColor(-1);
        textView.setTextSize(0, getResources().getDimension(R.dimen.text_size_micro));
        textView.setBackground(getResources().getDrawable(R.drawable.design_check_in_list));
        textView.setGravity(17);
        textView.setPadding((int) getResources().getDimension(R.dimen.new_small_padding), 0, (int) getResources().getDimension(R.dimen.new_small_padding), 0);
        frameLayout2.addView(textView);
        this.c0 = new android.widget.FrameLayout(context);
        FrameLayout.d dVar8 = new FrameLayout.d(-1, -2);
        dVar8.setMargins(0, getResources().getDimensionPixelSize(R.dimen.action_bar_height), 0, 0);
        ((FrameLayout.LayoutParams) dVar8).gravity = 80;
        this.c0.setLayoutParams(dVar8);
        this.e0 = new View(context);
        FrameLayout.d dVar9 = new FrameLayout.d(-1, context.getResources().getDimensionPixelSize(R.dimen.height_divider));
        ((FrameLayout.LayoutParams) dVar9).gravity = 80;
        this.e0.setLayoutParams(dVar9);
        this.e0.setBackgroundColor(ContextCompat.getColor(context, R.color.divider));
        android.widget.FrameLayout frameLayout3 = new android.widget.FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setMinimumWidth(qk2.c(66.0f, context));
        FrameLayout.d dVar10 = new FrameLayout.d(-2, -2);
        ((FrameLayout.LayoutParams) dVar10).gravity = 17;
        this.d0.setLayoutParams(dVar10);
        this.d0.setOnClickListener(new ty(this, 10));
        this.d0.addView(this.V);
        this.d0.addView(this.W);
        addView(this.d0);
        addView(this.a0);
        addView(this.b0);
        addView(this.c0);
    }

    public void setLineVisibility(boolean z) {
        if (z) {
            this.e0.setVisibility(0);
        } else {
            this.e0.setVisibility(8);
        }
    }

    public void setOnItemListener(a aVar) {
        this.f0 = aVar;
    }
}

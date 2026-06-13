package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import carbon.widget.FrameLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class s53 extends PopupWindow {
    public final Context a;
    public final View b;
    public FrameLayout c;
    public TextView d;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            s53.super.dismiss();
        }
    }

    public s53(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.carbon_seekbar_bubble, (ViewGroup) null, false));
        View contentView = getContentView();
        this.b = contentView;
        this.d = (TextView) contentView.findViewById(R.id.carbon_label);
        this.c = (FrameLayout) contentView.findViewById(R.id.carbon_bubble);
        this.a = context;
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(android.R.color.transparent)));
        setTouchable(false);
        setFocusable(false);
        setOutsideTouchable(false);
        setAnimationStyle(0);
        setClippingEnabled(false);
    }

    public final void b(View view) {
        showAtLocation(view, 8388659, 0, 0);
        WindowManager windowManager = (WindowManager) this.a.getSystemService("window");
        this.b.measure(View.MeasureSpec.makeMeasureSpec(windowManager.getDefaultDisplay().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        super.update(windowManager.getDefaultDisplay().getWidth(), this.b.getMeasuredHeight());
        this.c.h(0);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        this.c.h(4);
        Animator animator = this.c.getAnimator();
        if (animator != null) {
            animator.addListener(new a());
        }
    }

    @Override // android.widget.PopupWindow
    public final void update(int i, int i2) {
        update(0, i2, ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay().getWidth(), this.b.getMeasuredHeight());
        this.c.setTranslationX(i);
    }
}

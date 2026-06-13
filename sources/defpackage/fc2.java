package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import carbon.widget.ImageView;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fc2 implements View.OnTouchListener {
    public final Context a;
    public final boolean b = true;
    public final GestureDetector c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;

    public final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Animation animationLoadAnimation;
            yh2 yh2Var = (yh2) fc2.this;
            yh2Var.i.Q2(null, null, "driving", null);
            xh2 xh2Var = yh2Var.i;
            lp1 lp1Var = xh2Var.A;
            kb.c(lp1Var);
            lp1Var.d.animate().scaleX(1.6f).scaleY(1.6f).setDuration(150L);
            bi2 bi2Var = new bi2(xh2Var, null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(150L, bi2Var, null), 3);
            lp1 lp1Var2 = xh2Var.A;
            kb.c(lp1Var2);
            ImageView imageView = lp1Var2.g;
            AudioPlayerActivity audioPlayerActivity = xh2Var.i;
            kb.c(audioPlayerActivity);
            imageView.setBackground(ContextCompat.getDrawable(audioPlayerActivity, R.drawable.bg_driving_control_tap_selected));
            lp1 lp1Var3 = xh2Var.A;
            kb.c(lp1Var3);
            View[] viewArr = {lp1Var3.g};
            View view = viewArr[0];
            Context context = view != null ? view.getContext() : null;
            if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) != null) {
                animationLoadAnimation.setFillAfter(true);
                for (int i = 0; i < 1; i++) {
                    View view2 = viewArr[i];
                    if (view2 != null) {
                        view2.startAnimation(animationLoadAnimation);
                    }
                }
            }
            lp1 lp1Var4 = xh2Var.A;
            kb.c(lp1Var4);
            lp1Var4.g.animate().alpha(0.2f).setDuration(200L);
            ci2 ci2Var = new ci2(xh2Var, null);
            fi0 fi0Var2 = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(200L, ci2Var, null), 3);
            di2 di2Var = new di2(xh2Var, null);
            fi0 fi0Var3 = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(400L, di2Var, null), 3);
            return true;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[t6.c(4).length];
            iArr[2] = 1;
            iArr[3] = 2;
            iArr[0] = 3;
            iArr[1] = 4;
            a = iArr;
        }
    }

    public fc2(Context context) {
        this.a = context;
        this.c = new GestureDetector(context, new a());
    }

    public final void a() {
        this.d = 0.0f;
        this.f = 0.0f;
        this.e = 0.0f;
        this.g = false;
        this.h = false;
    }

    public abstract FrameLayout b();

    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}

package defpackage;

import android.view.animation.ScaleAnimation;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fa implements AppBarLayout.g {
    public int a = 2;

    @Override // com.google.android.material.appbar.AppBarLayout.b
    public final void a(AppBarLayout appBarLayout, int i) {
        String.format("%d", Integer.valueOf(i));
        if (Math.abs(i) - appBarLayout.getTotalScrollRange() == 0) {
            if (this.a != 2) {
                b(2);
            }
            this.a = 2;
        } else {
            if (this.a != 1) {
                b(1);
            }
            this.a = 1;
        }
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        v0 v0Var = ((w0) this).b;
        v0Var.A = 0;
        if (Math.abs(i) < totalScrollRange && Math.abs(i) > totalScrollRange - 400) {
            if (v0Var.D && v0Var.s.imageCapture.getVisibility() == 0) {
                v0Var.D = false;
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setFillAfter(true);
                scaleAnimation.setDuration(100L);
                scaleAnimation.setAnimationListener(new x0(v0Var));
                v0Var.s.imageCapture.startAnimation(scaleAnimation);
                return;
            }
            return;
        }
        if (Math.abs(i) >= totalScrollRange - 400 || Math.abs(i) < 0 || v0Var.D || v0Var.s.imageCapture.getVisibility() != 4) {
            return;
        }
        v0Var.D = true;
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation2.setDuration(200L);
        scaleAnimation2.setAnimationListener(new y0(v0Var));
        v0Var.s.imageCapture.startAnimation(scaleAnimation2);
    }

    public abstract void b(int i);
}

package defpackage;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class lj3 extends ViewOutlineProvider {
    public final /* synthetic */ kj3 a;

    public lj3(kj3 kj3Var) {
        this.a = kj3Var;
    }

    @Override // android.view.ViewOutlineProvider
    @TargetApi(21)
    public final void getOutline(View view, Outline outline) {
        kj3 kj3Var = this.a;
        int[] iArr = kj3Var.W;
        if (iArr == null) {
            return;
        }
        float f = iArr[0];
        float f2 = kj3Var.U;
        outline.setOval((int) (f - f2), (int) (iArr[1] - f2), (int) (iArr[0] + f2), (int) (iArr[1] + f2));
        outline.setAlpha(this.a.a0 / 255.0f);
        if (Build.VERSION.SDK_INT >= 22) {
            outline.offset(0, this.a.m);
        }
    }
}

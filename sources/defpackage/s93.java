package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s93 extends gj {
    public final j90 x;

    public s93(kx1 kx1Var, hp1 hp1Var) {
        super(kx1Var, hp1Var);
        j90 j90Var = new j90(kx1Var, this, new p93("__container", hp1Var.a, false));
        this.x = j90Var;
        j90Var.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // defpackage.gj, defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        this.x.c(rectF, this.m, z);
    }

    @Override // defpackage.gj
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.x.g(canvas, matrix, i);
    }

    @Override // defpackage.gj
    public final void o(ho1 ho1Var, int i, List<ho1> list, ho1 ho1Var2) {
        this.x.f(ho1Var, i, list, ho1Var2);
    }
}

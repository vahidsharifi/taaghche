package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import defpackage.w93;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v93 extends w93.f {
    public final /* synthetic */ List b;
    public final /* synthetic */ Matrix c;

    public v93(List list, Matrix matrix) {
        this.b = list;
        this.c = matrix;
    }

    @Override // w93.f
    public final void a(Matrix matrix, d93 d93Var, int i, Canvas canvas) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((w93.f) it.next()).a(this.c, d93Var, i, canvas);
        }
    }
}

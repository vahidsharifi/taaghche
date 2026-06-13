package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t7 implements z7<PointF, PointF> {
    public final l7 a;
    public final l7 b;

    public t7(l7 l7Var, l7 l7Var2) {
        this.a = l7Var;
        this.b = l7Var2;
    }

    @Override // defpackage.z7
    public final ej<PointF, PointF> a() {
        return new ud3(this.a.a(), this.b.a());
    }

    @Override // defpackage.z7
    public final List<oo1<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.z7
    public final boolean c() {
        return this.a.c() && this.b.c();
    }
}

package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l93 {
    public final List<gc0> a;
    public PointF b;
    public boolean c;

    public l93(PointF pointF, boolean z, List<gc0> list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<gc0>] */
    public final String toString() {
        StringBuilder sbA = p12.a("ShapeData{numCurves=");
        sbA.append(this.a.size());
        sbA.append("closed=");
        return p0.b(sbA, this.c, '}');
    }

    public l93() {
        this.a = new ArrayList();
    }
}

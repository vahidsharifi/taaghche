package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import defpackage.oc2;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class sc2 implements fo1 {
    public final ArrayMap<oc2<?>, Object> b = new xt();

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.b.size(); i++) {
            oc2<?> oc2VarKeyAt = this.b.keyAt(i);
            Object objValueAt = this.b.valueAt(i);
            oc2.b<?> bVar = oc2VarKeyAt.b;
            if (oc2VarKeyAt.d == null) {
                oc2VarKeyAt.d = oc2VarKeyAt.c.getBytes(fo1.a);
            }
            bVar.a(oc2VarKeyAt.d, objValueAt, messageDigest);
        }
    }

    @Nullable
    public final <T> T c(@NonNull oc2<T> oc2Var) {
        return this.b.containsKey(oc2Var) ? (T) this.b.get(oc2Var) : oc2Var.a;
    }

    public final void d(@NonNull sc2 sc2Var) {
        this.b.putAll((SimpleArrayMap<? extends oc2<?>, ? extends Object>) sc2Var.b);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (obj instanceof sc2) {
            return this.b.equals(((sc2) obj).b);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.collection.ArrayMap<oc2<?>, java.lang.Object>, xt] */
    @Override // defpackage.fo1
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Options{values=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}

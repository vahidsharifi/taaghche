package defpackage;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class br0 implements fo1 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class<?> e;
    public final Class<?> f;
    public final fo1 g;
    public final Map<Class<?>, yn3<?>> h;
    public final sc2 i;
    public int j;

    public br0(Object obj, fo1 fo1Var, int i, int i2, Map<Class<?>, yn3<?>> map, Class<?> cls, Class<?> cls2, sc2 sc2Var) {
        jk2.f(obj);
        this.b = obj;
        if (fo1Var == null) {
            throw new NullPointerException("Signature must not be null");
        }
        this.g = fo1Var;
        this.c = i;
        this.d = i2;
        jk2.f(map);
        this.h = map;
        if (cls == null) {
            throw new NullPointerException("Resource class must not be null");
        }
        this.e = cls;
        if (cls2 == null) {
            throw new NullPointerException("Transcode class must not be null");
        }
        this.f = cls2;
        jk2.f(sc2Var);
        this.i = sc2Var;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (!(obj instanceof br0)) {
            return false;
        }
        br0 br0Var = (br0) obj;
        return this.b.equals(br0Var.b) && this.g.equals(br0Var.g) && this.d == br0Var.d && this.c == br0Var.c && this.h.equals(br0Var.h) && this.e.equals(br0Var.e) && this.f.equals(br0Var.f) && this.i.equals(br0Var.i);
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.i.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EngineKey{model=");
        sbA.append(this.b);
        sbA.append(", width=");
        sbA.append(this.c);
        sbA.append(", height=");
        sbA.append(this.d);
        sbA.append(", resourceClass=");
        sbA.append(this.e);
        sbA.append(", transcodeClass=");
        sbA.append(this.f);
        sbA.append(", signature=");
        sbA.append(this.g);
        sbA.append(", hashCode=");
        sbA.append(this.j);
        sbA.append(", transformations=");
        sbA.append(this.h);
        sbA.append(", options=");
        sbA.append(this.i);
        sbA.append('}');
        return sbA.toString();
    }
}

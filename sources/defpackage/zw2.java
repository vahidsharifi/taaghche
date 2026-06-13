package defpackage;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class zw2 implements fo1 {
    public static final xx1<Class<?>, byte[]> j = new xx1<>(50);
    public final kd b;
    public final fo1 c;
    public final fo1 d;
    public final int e;
    public final int f;
    public final Class<?> g;
    public final sc2 h;
    public final yn3<?> i;

    public zw2(kd kdVar, fo1 fo1Var, fo1 fo1Var2, int i, int i2, yn3<?> yn3Var, Class<?> cls, sc2 sc2Var) {
        this.b = kdVar;
        this.c = fo1Var;
        this.d = fo1Var2;
        this.e = i;
        this.f = i2;
        this.i = yn3Var;
        this.g = cls;
        this.h = sc2Var;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.g();
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        yn3<?> yn3Var = this.i;
        if (yn3Var != null) {
            yn3Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        xx1<Class<?>, byte[]> xx1Var = j;
        byte[] bArrA = xx1Var.a(this.g);
        if (bArrA == null) {
            bArrA = this.g.getName().getBytes(fo1.a);
            xx1Var.d(this.g, bArrA);
        }
        messageDigest.update(bArrA);
        this.b.e(bArr);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (!(obj instanceof zw2)) {
            return false;
        }
        zw2 zw2Var = (zw2) obj;
        return this.f == zw2Var.f && this.e == zw2Var.e && ns3.b(this.i, zw2Var.i) && this.g.equals(zw2Var.g) && this.c.equals(zw2Var.c) && this.d.equals(zw2Var.d) && this.h.equals(zw2Var.h);
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        yn3<?> yn3Var = this.i;
        if (yn3Var != null) {
            iHashCode = (iHashCode * 31) + yn3Var.hashCode();
        }
        return this.h.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ResourceCacheKey{sourceKey=");
        sbA.append(this.c);
        sbA.append(", signature=");
        sbA.append(this.d);
        sbA.append(", width=");
        sbA.append(this.e);
        sbA.append(", height=");
        sbA.append(this.f);
        sbA.append(", decodedResourceClass=");
        sbA.append(this.g);
        sbA.append(", transformation='");
        sbA.append(this.i);
        sbA.append('\'');
        sbA.append(", options=");
        sbA.append(this.h);
        sbA.append('}');
        return sbA.toString();
    }
}

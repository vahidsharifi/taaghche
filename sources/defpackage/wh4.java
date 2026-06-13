package defpackage;

import com.google.android.gms.internal.clearcut.zzfs;
import com.google.android.gms.internal.clearcut.zzfv;
import com.google.android.gms.internal.clearcut.zzfz;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wh4 implements Cloneable {
    public zzfv<?, ?> a;
    public Object b;
    public List<Object> c = new ArrayList();

    public final byte[] b() {
        d();
        byte[] bArr = new byte[0];
        zzfs.zzg(bArr);
        c();
        return bArr;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<java.lang.Object>] */
    public final void c() {
        if (this.b != null) {
            throw new NoSuchMethodError();
        }
        Iterator it = this.c.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object clone() {
        Object objClone;
        wh4 wh4Var = new wh4();
        try {
            wh4Var.a = this.a;
            List<Object> list = this.c;
            if (list == null) {
                wh4Var.c = null;
            } else {
                wh4Var.c.addAll(list);
            }
            Object obj = this.b;
            if (obj != null) {
                if (obj instanceof zzfz) {
                    objClone = (zzfz) ((zzfz) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        wh4Var.b = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof zzfz[]) {
                        zzfz[] zzfzVarArr = (zzfz[]) obj;
                        zzfz[] zzfzVarArr2 = new zzfz[zzfzVarArr.length];
                        wh4Var.b = zzfzVarArr2;
                        while (i < zzfzVarArr.length) {
                            zzfzVarArr2[i] = (zzfz) zzfzVarArr[i].clone();
                            i++;
                        }
                    }
                }
                wh4Var.b = objClone;
            }
            return wh4Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<java.lang.Object>] */
    public final void d() {
        if (this.b != null) {
            throw new NoSuchMethodError();
        }
        Iterator it = this.c.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }

    public final boolean equals(Object obj) {
        List<Object> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wh4)) {
            return false;
        }
        wh4 wh4Var = (wh4) obj;
        if (this.b != null && wh4Var.b != null) {
            zzfv<?, ?> zzfvVar = this.a;
            if (zzfvVar != wh4Var.a) {
                return false;
            }
            zzfvVar.getClass();
            throw null;
        }
        List<Object> list2 = this.c;
        if (list2 != null && (list = wh4Var.c) != null) {
            return list2.equals(list);
        }
        try {
            return Arrays.equals(b(), wh4Var.b());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(b()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}

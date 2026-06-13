package defpackage;

import defpackage.ot1;
import java.io.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class on1 extends ln1 {
    public static final Object z;
    public Object[] q;
    public int r;
    public String[] s;
    public int[] y;

    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    static {
        new a();
        z = new Object();
    }

    private String V() {
        StringBuilder sbA = p12.a(" at path ");
        sbA.append(getPath());
        return sbA.toString();
    }

    @Override // defpackage.ln1
    public final void E() {
        p0(4);
        r0();
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.ln1
    public final boolean N() {
        int iI0 = i0();
        return (iI0 == 4 || iI0 == 2) ? false : true;
    }

    @Override // defpackage.ln1
    public final boolean X() {
        p0(8);
        boolean zF = ((kn1) r0()).f();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zF;
    }

    @Override // defpackage.ln1
    public final double Z() {
        int iI0 = i0();
        if (iI0 != 7 && iI0 != 6) {
            StringBuilder sbA = p12.a("Expected ");
            sbA.append(b7.d(7));
            sbA.append(" but was ");
            sbA.append(b7.d(iI0));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        kn1 kn1Var = (kn1) q0();
        double dDoubleValue = kn1Var.a instanceof Number ? kn1Var.g().doubleValue() : Double.parseDouble(kn1Var.e());
        if (!this.b && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dDoubleValue;
    }

    @Override // defpackage.ln1
    public final void a() {
        p0(1);
        s0(((fn1) q0()).iterator());
        this.y[this.r - 1] = 0;
    }

    @Override // defpackage.ln1
    public final int a0() {
        int iI0 = i0();
        if (iI0 != 7 && iI0 != 6) {
            StringBuilder sbA = p12.a("Expected ");
            sbA.append(b7.d(7));
            sbA.append(" but was ");
            sbA.append(b7.d(iI0));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        kn1 kn1Var = (kn1) q0();
        int iIntValue = kn1Var.a instanceof Number ? kn1Var.g().intValue() : Integer.parseInt(kn1Var.e());
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // defpackage.ln1
    public final void b() {
        p0(3);
        s0(new ot1.b.a((ot1.b) ((jn1) q0()).j()));
    }

    @Override // defpackage.ln1
    public final long b0() {
        int iI0 = i0();
        if (iI0 != 7 && iI0 != 6) {
            StringBuilder sbA = p12.a("Expected ");
            sbA.append(b7.d(7));
            sbA.append(" but was ");
            sbA.append(b7.d(iI0));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        long jD = ((kn1) q0()).d();
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jD;
    }

    @Override // defpackage.ln1
    public final String c0() {
        p0(5);
        Map.Entry entry = (Map.Entry) ((Iterator) q0()).next();
        String str = (String) entry.getKey();
        this.s[this.r - 1] = str;
        s0(entry.getValue());
        return str;
    }

    @Override // defpackage.ln1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q = new Object[]{z};
        this.r = 1;
    }

    @Override // defpackage.ln1
    public final void e0() {
        p0(9);
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.ln1
    public final String g0() {
        int iI0 = i0();
        if (iI0 != 6 && iI0 != 7) {
            StringBuilder sbA = p12.a("Expected ");
            sbA.append(b7.d(6));
            sbA.append(" but was ");
            sbA.append(b7.d(iI0));
            sbA.append(V());
            throw new IllegalStateException(sbA.toString());
        }
        String strE = ((kn1) r0()).e();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strE;
    }

    @Override // defpackage.ln1
    public final String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.r) {
            Object[] objArr = this.q;
            if (objArr[i] instanceof fn1) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.y[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof jn1) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.s;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // defpackage.ln1
    public final int i0() {
        if (this.r == 0) {
            return 10;
        }
        Object objQ0 = q0();
        if (objQ0 instanceof Iterator) {
            boolean z2 = this.q[this.r - 2] instanceof jn1;
            Iterator it = (Iterator) objQ0;
            if (!it.hasNext()) {
                return z2 ? 4 : 2;
            }
            if (z2) {
                return 5;
            }
            s0(it.next());
            return i0();
        }
        if (objQ0 instanceof jn1) {
            return 3;
        }
        if (objQ0 instanceof fn1) {
            return 1;
        }
        if (!(objQ0 instanceof kn1)) {
            if (objQ0 instanceof in1) {
                return 9;
            }
            if (objQ0 == z) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Serializable serializable = ((kn1) objQ0).a;
        if (serializable instanceof String) {
            return 6;
        }
        if (serializable instanceof Boolean) {
            return 8;
        }
        if (serializable instanceof Number) {
            return 7;
        }
        throw new AssertionError();
    }

    @Override // defpackage.ln1
    public final void n0() {
        if (i0() == 5) {
            c0();
            this.s[this.r - 2] = "null";
        } else {
            r0();
            int i = this.r;
            if (i > 0) {
                this.s[i - 1] = "null";
            }
        }
        int i2 = this.r;
        if (i2 > 0) {
            int[] iArr = this.y;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    public final void p0(int i) {
        if (i0() == i) {
            return;
        }
        StringBuilder sbA = p12.a("Expected ");
        sbA.append(b7.d(i));
        sbA.append(" but was ");
        sbA.append(b7.d(i0()));
        sbA.append(V());
        throw new IllegalStateException(sbA.toString());
    }

    public final Object q0() {
        return this.q[this.r - 1];
    }

    public final Object r0() {
        Object[] objArr = this.q;
        int i = this.r - 1;
        this.r = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void s0(Object obj) {
        int i = this.r;
        Object[] objArr = this.q;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.q = Arrays.copyOf(objArr, i2);
            this.y = Arrays.copyOf(this.y, i2);
            this.s = (String[]) Arrays.copyOf(this.s, i2);
        }
        Object[] objArr2 = this.q;
        int i3 = this.r;
        this.r = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // defpackage.ln1
    public final String toString() {
        return on1.class.getSimpleName();
    }

    @Override // defpackage.ln1
    public final void y() {
        p0(2);
        r0();
        r0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }
}

package defpackage;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pn1 extends rn1 {
    public static final a o = new a();
    public static final kn1 p = new kn1("closed");
    public final List<hn1> l;
    public String m;
    public hn1 n;

    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public pn1() {
        super(o);
        this.l = new ArrayList();
        this.n = in1.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.rn1
    public final rn1 E() {
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(i0() instanceof jn1)) {
            throw new IllegalStateException();
        }
        this.l.remove(r0.size() - 1);
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.rn1
    public final rn1 I(String str) {
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(i0() instanceof jn1)) {
            throw new IllegalStateException();
        }
        this.m = str;
        return this;
    }

    @Override // defpackage.rn1
    public final rn1 R() {
        j0(in1.a);
        return this;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.rn1
    public final rn1 b() {
        fn1 fn1Var = new fn1();
        j0(fn1Var);
        this.l.add(fn1Var);
        return this;
    }

    @Override // defpackage.rn1
    public final rn1 b0(long j) {
        j0(new kn1(Long.valueOf(j)));
        return this;
    }

    @Override // defpackage.rn1
    public final rn1 c0(Boolean bool) {
        if (bool == null) {
            j0(in1.a);
            return this;
        }
        j0(new kn1(bool));
        return this;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.rn1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.l.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.l.add(p);
    }

    @Override // defpackage.rn1
    public final rn1 d0(Number number) {
        if (number == null) {
            j0(in1.a);
            return this;
        }
        if (!this.f) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        j0(new kn1(number));
        return this;
    }

    @Override // defpackage.rn1
    public final rn1 e0(String str) {
        if (str == null) {
            j0(in1.a);
            return this;
        }
        j0(new kn1(str));
        return this;
    }

    @Override // defpackage.rn1
    public final rn1 f0(boolean z) {
        j0(new kn1(Boolean.valueOf(z)));
        return this;
    }

    @Override // defpackage.rn1, java.io.Flushable
    public final void flush() {
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.rn1
    public final rn1 g() {
        jn1 jn1Var = new jn1();
        j0(jn1Var);
        this.l.add(jn1Var);
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    public final hn1 h0() {
        if (this.l.isEmpty()) {
            return this.n;
        }
        StringBuilder sbA = p12.a("Expected one JSON element but was ");
        sbA.append(this.l);
        throw new IllegalStateException(sbA.toString());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    public final hn1 i0() {
        return (hn1) this.l.get(r0.size() - 1);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<hn1>] */
    public final void j0(hn1 hn1Var) {
        if (this.m != null) {
            if (!(hn1Var instanceof in1) || this.i) {
                ((jn1) i0()).f(this.m, hn1Var);
            }
            this.m = null;
            return;
        }
        if (this.l.isEmpty()) {
            this.n = hn1Var;
            return;
        }
        hn1 hn1VarI0 = i0();
        if (!(hn1VarI0 instanceof fn1)) {
            throw new IllegalStateException();
        }
        ((fn1) hn1VarI0).a.add(hn1Var);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.rn1
    public final rn1 y() {
        if (this.l.isEmpty() || this.m != null) {
            throw new IllegalStateException();
        }
        if (!(i0() instanceof fn1)) {
            throw new IllegalStateException();
        }
        this.l.remove(r0.size() - 1);
        return this;
    }
}

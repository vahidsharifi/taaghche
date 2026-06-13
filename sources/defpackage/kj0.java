package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class kj0 implements y73<jj1> {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final m41<CharSequence, Integer, qe2<Integer, Integer>> d;

    public static final class a implements Iterator<jj1>, xn1 {
        public int a = -1;
        public int b;
        public int c;
        public jj1 d;
        public int e;

        public a() {
            int iE = oa0.e(kj0.this.b, kj0.this.a.length());
            this.b = iE;
            this.c = iE;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() {
            /*
                r7 = this;
                int r0 = r7.c
                r1 = 0
                if (r0 >= 0) goto Lc
                r7.a = r1
                r0 = 0
                r7.d = r0
                goto L82
            Lc:
                kj0 r2 = defpackage.kj0.this
                int r3 = r2.c
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1b
                int r6 = r7.e
                int r6 = r6 + r5
                r7.e = r6
                if (r6 >= r3) goto L23
            L1b:
                java.lang.CharSequence r2 = r2.a
                int r2 = r2.length()
                if (r0 <= r2) goto L37
            L23:
                jj1 r0 = new jj1
                int r1 = r7.b
                kj0 r2 = defpackage.kj0.this
                java.lang.CharSequence r2 = r2.a
                int r2 = defpackage.eg3.z(r2)
                r0.<init>(r1, r2)
                r7.d = r0
                r7.c = r4
                goto L80
            L37:
                kj0 r0 = defpackage.kj0.this
                m41<java.lang.CharSequence, java.lang.Integer, qe2<java.lang.Integer, java.lang.Integer>> r2 = r0.d
                java.lang.CharSequence r0 = r0.a
                int r3 = r7.c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r2.mo4invoke(r0, r3)
                qe2 r0 = (defpackage.qe2) r0
                if (r0 != 0) goto L5f
                jj1 r0 = new jj1
                int r1 = r7.b
                kj0 r2 = defpackage.kj0.this
                java.lang.CharSequence r2 = r2.a
                int r2 = defpackage.eg3.z(r2)
                r0.<init>(r1, r2)
                r7.d = r0
                r7.c = r4
                goto L80
            L5f:
                A r2 = r0.a
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                B r0 = r0.b
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.b
                jj1 r3 = defpackage.oa0.i(r3, r2)
                r7.d = r3
                int r2 = r2 + r0
                r7.b = r2
                if (r0 != 0) goto L7d
                r1 = 1
            L7d:
                int r2 = r2 + r1
                r7.c = r2
            L80:
                r7.a = r5
            L82:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kj0.a.a():void");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public final jj1 next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            jj1 jj1Var = this.d;
            kb.d(jj1Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return jj1Var;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kj0(CharSequence charSequence, int i, int i2, m41<? super CharSequence, ? super Integer, qe2<Integer, Integer>> m41Var) {
        kb.f(charSequence, "input");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = m41Var;
    }

    @Override // defpackage.y73
    public final Iterator<jj1> iterator() {
        return new a();
    }
}

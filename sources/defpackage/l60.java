package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l60 {
    public static final a a = new a();
    public static final b b = new b(-1);
    public static final b c = new b(1);

    public class a extends l60 {
        @Override // defpackage.l60
        public final l60 a(int i, int i2) {
            return g(i < i2 ? -1 : i > i2 ? 1 : 0);
        }

        @Override // defpackage.l60
        public final l60 b(long j, long j2) {
            return g(j < j2 ? -1 : j > j2 ? 1 : 0);
        }

        @Override // defpackage.l60
        public final <T> l60 c(T t, T t2, Comparator<T> comparator) {
            return g(comparator.compare(t, t2));
        }

        @Override // defpackage.l60
        public final l60 d(boolean z, boolean z2) {
            return g(z == z2 ? 0 : z ? 1 : -1);
        }

        @Override // defpackage.l60
        public final l60 e(boolean z, boolean z2) {
            return g(z2 == z ? 0 : z2 ? 1 : -1);
        }

        @Override // defpackage.l60
        public final int f() {
            return 0;
        }

        public final l60 g(int i) {
            return i < 0 ? l60.b : i > 0 ? l60.c : l60.a;
        }
    }

    public static final class b extends l60 {
        public final int d;

        public b(int i) {
            this.d = i;
        }

        @Override // defpackage.l60
        public final l60 a(int i, int i2) {
            return this;
        }

        @Override // defpackage.l60
        public final l60 b(long j, long j2) {
            return this;
        }

        @Override // defpackage.l60
        public final <T> l60 c(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // defpackage.l60
        public final l60 d(boolean z, boolean z2) {
            return this;
        }

        @Override // defpackage.l60
        public final l60 e(boolean z, boolean z2) {
            return this;
        }

        @Override // defpackage.l60
        public final int f() {
            return this.d;
        }
    }

    public abstract l60 a(int i, int i2);

    public abstract l60 b(long j, long j2);

    public abstract <T> l60 c(T t, T t2, Comparator<T> comparator);

    public abstract l60 d(boolean z, boolean z2);

    public abstract l60 e(boolean z, boolean z2);

    public abstract int f();
}

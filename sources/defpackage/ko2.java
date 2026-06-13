package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ko2 {
    public static final a a = new a();
    public static final ko2 b = og2.a.b();

    public static final class a extends ko2 implements Serializable {

        /* JADX INFO: renamed from: ko2$a$a, reason: collision with other inner class name */
        public static final class C0157a implements Serializable {
            public static final C0157a a = new C0157a();

            private final Object readResolve() {
                return ko2.a;
            }
        }

        private final Object writeReplace() {
            return C0157a.a;
        }

        @Override // defpackage.ko2
        public final int a() {
            return ko2.b.a();
        }

        @Override // defpackage.ko2
        public final int b(int i) {
            return ko2.b.b(i);
        }
    }

    public abstract int a();

    public abstract int b(int i);
}

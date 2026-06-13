package defpackage;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class s32<A, B> {
    public final xx1<a<A>, B> a = new r32();

    @VisibleForTesting
    public static final class a<A> {
        public static final Queue<a<?>> d;
        public int a;
        public int b;
        public A c;

        static {
            char[] cArr = ns3.a;
            d = new ArrayDeque(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayDeque, java.util.Queue<s32$a<?>>] */
        public static a a(Object obj) {
            a aVar;
            ?? r0 = d;
            synchronized (r0) {
                aVar = (a) r0.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.c = obj;
            aVar.b = 0;
            aVar.a = 0;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.a == aVar.a && this.c.equals(aVar.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + (((this.a * 31) + this.b) * 31);
        }
    }
}

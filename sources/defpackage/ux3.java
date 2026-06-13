package defpackage;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0761un;
import com.yandex.metrica.impl.ob.InterfaceExecutorC0786vn;
import com.yandex.metrica.impl.ob.Y;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ux3 {

    @NonNull
    public final InterfaceExecutorC0786vn a;
    public final Set<b> b;

    public interface a {
        void a();

        void b();
    }

    public class b {

        @NonNull
        public final InterfaceExecutorC0786vn a;

        @NonNull
        public final a b;
        public final long c;
        public boolean d = true;
        public final a e = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.b.a();
            }
        }

        public b(@NonNull a aVar, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, long j) {
            this.b = aVar;
            this.a = interfaceExecutorC0786vn;
            this.c = j;
        }
    }

    public ux3() {
        C0761un c0761unB = Y.g().d().b();
        this.b = new HashSet();
        this.a = c0761unB;
    }
}

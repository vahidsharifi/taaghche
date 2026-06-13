package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.N6;

/* JADX INFO: loaded from: classes2.dex */
public class L6 {

    @NonNull
    private final InterfaceExecutorC0786vn a;

    @NonNull
    private final H6 b;

    public class a implements Runnable {
        public final /* synthetic */ b a;

        public a(L6 l6, b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                N6.a aVar = (N6.a) this.a;
                N6.this.c.a();
                N6 n6 = N6.this;
                O6 o6 = aVar.a;
                n6.getClass();
                if (o6 != null) {
                    o6.a();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public interface b {
    }

    public L6(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull H6 h6) {
        this.a = interfaceExecutorC0786vn;
        this.b = h6;
    }

    public void a(long j, @NonNull b bVar) {
        ((C0761un) this.a).a(new a(this, bVar), j);
    }

    public void a(long j, boolean z) {
        this.b.a(j, z);
    }

    public void a() {
        this.b.a();
    }
}

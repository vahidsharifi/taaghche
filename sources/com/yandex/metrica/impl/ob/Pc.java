package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Pc extends AbstractC0880zc {

    public class a implements Rc {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Rc
        public long a() {
            return Pc.this.a.c(0L);
        }

        @Override // com.yandex.metrica.impl.ob.Rc
        public void a(long j) {
            Pc.this.a.h(j);
        }
    }

    public Pc(@NonNull C0577nd c0577nd, @NonNull L9 l9) {
        this(c0577nd, l9, new C0239a2());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0880zc
    @NonNull
    public Rc a() {
        return new a();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0880zc
    @NonNull
    public String b() {
        return "gps";
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0880zc
    @NonNull
    public String c() {
        return "gps";
    }

    @VisibleForTesting
    public Pc(@NonNull C0577nd c0577nd, @NonNull L9 l9, @NonNull C0239a2 c0239a2) {
        super(c0577nd, l9, c0239a2);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0880zc
    @NonNull
    public InterfaceC0478je a(@NonNull C0454ie c0454ie) {
        return this.c.c(c0454ie);
    }
}

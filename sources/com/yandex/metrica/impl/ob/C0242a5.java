package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.InterfaceC0468j4;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0242a5<T, C extends InterfaceC0468j4> {
    private final AbstractC0370f5<T> a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a5$a */
    public interface a<T> {
        boolean a(T t, C0489k0 c0489k0);
    }

    public C0242a5(AbstractC0370f5<T> abstractC0370f5, C c) {
        this.a = abstractC0370f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean a(@NonNull C0489k0 c0489k0, @NonNull a<T> aVar) {
        Iterator<Object> it = this.a.a(c0489k0.n()).a().iterator();
        while (it.hasNext()) {
            if (aVar.a(it.next(), c0489k0)) {
                return true;
            }
        }
        return false;
    }
}

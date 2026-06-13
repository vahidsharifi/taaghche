package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class J4 {
    private final HashMap<String, C0667r4> a = new HashMap<>();
    private final HashMap<String, Z3> b = new HashMap<>();
    private final Context c;

    public J4(@NonNull Context context) {
        this.c = context.getApplicationContext();
    }

    @Nullable
    public synchronized C0667r4 a(@NonNull C0293c4 c0293c4) {
        return this.a.get(c0293c4.toString());
    }

    @NonNull
    public synchronized C0667r4 b(@NonNull C0293c4 c0293c4, @NonNull X3 x3, @NonNull InterfaceC0419h4<C0667r4> interfaceC0419h4) {
        return (C0667r4) a(c0293c4, x3, interfaceC0419h4, this.a);
    }

    @NonNull
    public synchronized Z3 a(@NonNull C0293c4 c0293c4, @NonNull X3 x3, @NonNull InterfaceC0419h4<Z3> interfaceC0419h4) {
        return (Z3) a(c0293c4, x3, interfaceC0419h4, this.b);
    }

    @NonNull
    private <T extends InterfaceC0518l4> T a(@NonNull C0293c4 c0293c4, @NonNull X3 x3, @NonNull InterfaceC0419h4<T> interfaceC0419h4, @NonNull Map<String, T> map) {
        T t = map.get(c0293c4.toString());
        if (t == null) {
            T t2 = (T) interfaceC0419h4.a(this.c, c0293c4, x3);
            map.put(c0293c4.toString(), t2);
            return t2;
        }
        t.a(x3);
        return t;
    }
}

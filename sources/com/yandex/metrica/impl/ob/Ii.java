package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0581nh;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Ii {
    private final C0312cn<String, Oi> a = new C0312cn<>();
    private final HashMap<String, Vi> b = new HashMap<>();
    private Ti c = null;
    private final Si d = new a();

    public class a implements Si {
        public a() {
        }
    }

    public static final class b {
        public static final Ii a = new Ii();
    }

    public static final Ii a() {
        return b.a;
    }

    public Vi a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull C0581nh.b bVar) {
        Vi vi = this.b.get(c0293c4.b());
        boolean z = true;
        if (vi == null) {
            synchronized (this.b) {
                vi = this.b.get(c0293c4.b());
                if (vi == null) {
                    Vi vi2 = new Vi(context, c0293c4.b(), bVar, this.d);
                    this.b.put(c0293c4.b(), vi2);
                    vi = vi2;
                    z = false;
                }
            }
        }
        if (z) {
            vi.a(bVar);
        }
        return vi;
    }

    public void a(@NonNull C0293c4 c0293c4, @NonNull Oi oi) {
        synchronized (this.b) {
            this.a.a(c0293c4.b(), oi);
            Ti ti = this.c;
            if (ti != null) {
                oi.a(ti);
            }
        }
    }
}

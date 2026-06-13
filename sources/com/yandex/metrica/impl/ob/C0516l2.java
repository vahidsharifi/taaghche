package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0516l2 implements X0 {

    @NonNull
    private Context a;

    @NonNull
    private U3 b;

    @NonNull
    private C0566n2 c;

    @NonNull
    private Handler d;

    @NonNull
    private Li e;
    private Map<String, W0> f;
    private final xo<String> g;
    private final List<String> h;

    public C0516l2(@NonNull Context context, @NonNull U3 u3, @NonNull C0566n2 c0566n2, @NonNull Handler handler, @NonNull Li li) {
        HashMap map = new HashMap();
        this.f = map;
        this.g = new uo(new zo(map));
        this.h = Arrays.asList("20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72");
        this.a = context;
        this.b = u3;
        this.c = c0566n2;
        this.d = handler;
        this.e = li;
    }

    @NonNull
    @WorkerThread
    public C0689s1 a(@NonNull com.yandex.metrica.b bVar, boolean z, @NonNull I9 i9) {
        this.g.a(bVar.apiKey);
        Context context = this.a;
        U3 u3 = this.b;
        C0689s1 c0689s1 = new C0689s1(context, u3, bVar, this.c, new R7(context, u3), this.e, new S2(this, "20799a27-fa80-4b36-b2db-0f8141f24180"), new S2(this, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), i9, new Fg(), Y.g(), new K0(context));
        a(c0689s1);
        if (z) {
            c0689s1.i.c(c0689s1.b);
        }
        Map<String, String> map = bVar.h;
        if (!U2.b(map)) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key)) {
                    c0689s1.i.a(key, value, c0689s1.b);
                } else if (c0689s1.c.c()) {
                    c0689s1.c.c("Invalid App Environment (key,value) pair: (%s,%s).", key, value);
                }
            }
        }
        c0689s1.a(bVar.errorEnvironment);
        c0689s1.f();
        this.c.a(c0689s1);
        this.f.put(bVar.apiKey, c0689s1);
        return c0689s1;
    }

    @Override // com.yandex.metrica.impl.ob.X0
    @NonNull
    public synchronized W0 b(@NonNull com.yandex.metrica.a aVar) {
        W0 w0;
        W0 w02 = this.f.get(aVar.apiKey);
        w0 = w02;
        if (w02 == null) {
            if (!this.h.contains(aVar.apiKey)) {
                this.e.g();
            }
            C0739u1 c0739u1 = new C0739u1(this.a, this.b, aVar, this.c);
            a(c0739u1);
            c0739u1.f();
            this.f.put(aVar.apiKey, c0739u1);
            w0 = c0739u1;
        }
        return w0;
    }

    @Override // com.yandex.metrica.impl.ob.Y0
    @NonNull
    public X0 b() {
        return this;
    }

    public synchronized void c(@NonNull com.yandex.metrica.a aVar) {
        if (this.f.containsKey(aVar.apiKey)) {
            Lm lmB = Cm.b(aVar.apiKey);
            if (lmB.c()) {
                lmB.c("Reporter with apiKey=%s already exists.", aVar.apiKey);
            }
        } else {
            b(aVar);
            U2.a(aVar.apiKey);
        }
    }

    @Override // com.yandex.metrica.impl.ob.X0
    @NonNull
    public synchronized InterfaceC0264b1 a(@NonNull com.yandex.metrica.b bVar) {
        W0 w0;
        W0 w02 = this.f.get(bVar.apiKey);
        w0 = w02;
        if (w02 == null) {
            C0514l0 c0514l0 = new C0514l0(this.a, this.b, bVar, this.c);
            a(c0514l0);
            c0514l0.a(bVar.errorEnvironment);
            c0514l0.f();
            w0 = c0514l0;
        }
        return w0;
    }

    private void a(@NonNull J j) {
        j.a(new C0515l1(this.d, j));
        j.b.a(this.e);
    }
}

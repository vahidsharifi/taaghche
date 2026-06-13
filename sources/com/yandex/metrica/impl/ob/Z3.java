package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.X3;
import io.adtrace.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Z3 implements InterfaceC0468j4, Oi, InterfaceC0518l4 {

    @NonNull
    private final Context a;

    @NonNull
    private final C0293c4 b;

    @NonNull
    private final Ii c;

    @NonNull
    private final Vi d;

    @NonNull
    private final C0792w4 e;

    @NonNull
    private final C0427hc f;

    @NonNull
    private final C0445i5<AbstractC0420h5, Z3> g;

    @NonNull
    private final Q2<Z3> h;

    @NonNull
    private final C0319d4 j;

    @Nullable
    private C0605og k;

    @NonNull
    private final V l;

    @NonNull
    private final Zg m;

    @NonNull
    private List<C0366f1> i = new ArrayList();
    private final Object n = new Object();

    public class a implements Hg {
        public final /* synthetic */ ResultReceiver a;

        public a(Z3 z3, ResultReceiver resultReceiver) {
            this.a = resultReceiver;
        }

        @Override // com.yandex.metrica.impl.ob.Hg
        public void a(@Nullable Ig ig) {
            ResultReceiver resultReceiver = this.a;
            int i = Jg.b;
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                bundle.putByteArray(Constants.REFERRER, ig == null ? null : ig.a());
                resultReceiver.send(1, bundle);
            }
        }
    }

    @VisibleForTesting
    public Z3(@NonNull Context context, @NonNull Ii ii, @NonNull C0293c4 c0293c4, @NonNull X3 x3, @NonNull C0792w4 c0792w4, @NonNull Xg xg, @NonNull C0319d4 c0319d4, @NonNull C0267b4 c0267b4, @NonNull W w, @NonNull C0427hc c0427hc, @NonNull Zg zg) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = c0293c4;
        this.c = ii;
        this.e = c0792w4;
        this.j = c0319d4;
        this.g = c0267b4.a(this);
        Vi viA = ii.a(applicationContext, c0293c4, x3.a);
        this.d = viA;
        this.f = c0427hc;
        c0427hc.a(applicationContext, viA.c());
        this.l = w.a(viA, c0427hc, applicationContext);
        this.h = c0267b4.a(this, viA);
        this.m = zg;
        ii.a(c0293c4, this);
    }

    public void a(@NonNull X3.a aVar) {
        this.e.a(aVar);
    }

    public synchronized void b(@NonNull H4 h4) {
        this.j.b(h4);
    }

    public synchronized void a(@NonNull H4 h4) {
        this.j.a(h4);
        h4.a(this.l.a(Bm.a(this.d.c().w())));
    }

    @NonNull
    public Context b() {
        return this.a;
    }

    public void a(@NonNull C0489k0 c0489k0, @NonNull H4 h4) {
        this.g.a(c0489k0, h4);
    }

    @NonNull
    public X3.a a() {
        return this.e.a();
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public void a(@NonNull Ti ti) {
        this.f.a(ti);
        synchronized (this.n) {
            Iterator<E4> it = this.j.a().iterator();
            while (it.hasNext()) {
                ((T) it.next()).a(this.l.a(Bm.a(ti.w())));
            }
            ArrayList arrayList = new ArrayList();
            for (C0366f1 c0366f1 : this.i) {
                if (c0366f1.a(ti)) {
                    a(c0366f1.c(), c0366f1.a());
                } else {
                    arrayList.add(c0366f1);
                }
            }
            this.i = new ArrayList(arrayList);
            if (!arrayList.isEmpty()) {
                this.h.d();
            }
        }
        if (this.k == null) {
            this.k = P0.i().n();
        }
        this.k.a(ti);
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public void a(@NonNull Ki ki, @Nullable Ti ti) {
        synchronized (this.n) {
            for (C0366f1 c0366f1 : this.i) {
                ResultReceiver resultReceiverC = c0366f1.c();
                U uA = this.l.a(c0366f1.a());
                int i = ResultReceiverC0564n0.b;
                if (resultReceiverC != null) {
                    Bundle bundle = new Bundle();
                    ki.a(bundle);
                    uA.c(bundle);
                    resultReceiverC.send(2, bundle);
                }
            }
            this.i.clear();
        }
    }

    public void a(@Nullable C0366f1 c0366f1) {
        ResultReceiver resultReceiverC;
        Map<String, String> map = new HashMap<>();
        List<String> listB = null;
        if (c0366f1 != null) {
            listB = c0366f1.b();
            resultReceiverC = c0366f1.c();
            map = c0366f1.a();
        } else {
            resultReceiverC = null;
        }
        boolean zA = this.d.a(listB, map);
        if (!zA) {
            a(resultReceiverC, map);
        }
        if (!this.d.d()) {
            if (zA) {
                a(resultReceiverC, map);
                return;
            }
            return;
        }
        synchronized (this.n) {
            if (zA && c0366f1 != null) {
                this.i.add(c0366f1);
            }
        }
        this.h.d();
    }

    public void a(@Nullable ResultReceiver resultReceiver) {
        this.m.a(new a(this, resultReceiver));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0518l4
    public void a(@NonNull X3 x3) {
        this.d.a(x3.a);
        this.e.a(x3.b);
    }

    private void a(@Nullable ResultReceiver resultReceiver, @Nullable Map<String, String> map) {
        U uA = this.l.a(map);
        int i = ResultReceiverC0564n0.b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            uA.c(bundle);
            resultReceiver.send(1, bundle);
        }
    }
}

package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import com.yandex.metrica.impl.ob.ResultReceiverC0564n0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Li implements Ni, InterfaceC0238a1 {
    public static final Map<Ki, IParamsCallback.Reason> j = Collections.unmodifiableMap(new a());
    private final List<String> a;
    private final C0566n2 b;
    private final Qi c;

    @NonNull
    private final Handler d;

    @Nullable
    private Lm e;
    private final ResultReceiverC0564n0.a f;
    private final Object g;
    private final Map<Bi, List<String>> h;
    private Map<String, String> i;

    public class a extends HashMap<Ki, IParamsCallback.Reason> {
        public a() {
            put(Ki.UNKNOWN, IParamsCallback.Reason.UNKNOWN);
            put(Ki.NETWORK, IParamsCallback.Reason.NETWORK);
            put(Ki.PARSE, IParamsCallback.Reason.INVALID_RESPONSE);
        }
    }

    public class b implements ResultReceiverC0564n0.a {
        public b(Li li) {
        }

        @Override // com.yandex.metrica.impl.ob.ResultReceiverC0564n0.a
        public void a(int i, @NonNull Bundle bundle) {
        }
    }

    public Li(@NonNull Context context, C0566n2 c0566n2, I9 i9, @NonNull Handler handler) {
        this(c0566n2, new Qi(context, i9), handler);
    }

    private void f() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry<Bi, List<String>> entry : this.h.entrySet()) {
            List<String> value = entry.getValue();
            if (this.c.a((Collection<String>) value)) {
                weakHashMap.put(entry.getKey(), value);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Bi bi = (Bi) ((Map.Entry) it.next()).getKey();
            if (bi != null) {
                a(bi, new Bundle());
            }
        }
        weakHashMap.clear();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0238a1
    public long a() {
        return this.c.e();
    }

    public String b() {
        return this.c.c();
    }

    @NonNull
    public C0248ab c() {
        return this.c.d();
    }

    @Nullable
    public Ll d() {
        return this.c.f();
    }

    public String e() {
        return this.c.g();
    }

    public void g() {
        boolean zB;
        synchronized (this.g) {
            Qi qi = this.c;
            synchronized (qi) {
                zB = qi.b(Arrays.asList(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, "appmetrica_device_id_hash", "yandex_mobile_metrica_device_id", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", "yandex_mobile_metrica_uuid"));
            }
            if (zB) {
                this.b.a(this.a, new ResultReceiverC0564n0(this.d, this.f), this.i);
            }
        }
    }

    @VisibleForTesting
    public Li(C0566n2 c0566n2, @NonNull Qi qi, @NonNull Handler handler) {
        this.a = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        this.g = new Object();
        this.h = new WeakHashMap();
        this.b = c0566n2;
        this.c = qi;
        this.d = handler;
        this.f = new b(this);
    }

    public void a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list, @Nullable Map<String, String> map) {
        C0731ti c0731ti = new C0731ti(iIdentifierCallback);
        synchronized (this.g) {
            this.c.a(map);
            if (this.h.isEmpty()) {
                this.b.g();
            }
            this.h.put(c0731ti, list);
            if (this.c.b(list)) {
                this.b.a(list, new ResultReceiverC0564n0(this.d, new Mi(this, c0731ti)), map);
            } else {
                a(c0731ti, new Bundle());
            }
        }
    }

    public void b(@Nullable String str) {
        synchronized (this.g) {
            this.b.b(str);
        }
    }

    public void a(@NonNull Bundle bundle, @Nullable Bi bi) {
        synchronized (this.g) {
            this.c.a(bundle);
            f();
            f();
            if (bi != null) {
                a(bi, bundle);
            }
        }
    }

    public void a(@NonNull Lm lm) {
        this.e = lm;
    }

    public void a(List<String> list) {
        synchronized (this.g) {
            List<String> listB = this.c.b();
            if (U2.b(list)) {
                if (!U2.b(listB)) {
                    this.c.a((List<String>) null);
                    this.b.a((List<String>) null);
                }
            } else if (!U2.a(list, listB)) {
                this.c.a(list);
                this.b.a(list);
            } else {
                this.b.a(listB);
            }
        }
    }

    public void a(Map<String, String> map) {
        if (U2.b(map)) {
            return;
        }
        synchronized (this.g) {
            Map<String, String> mapI = Bm.i(map);
            this.i = mapI;
            this.b.a(mapI);
            this.c.a(mapI);
        }
    }

    public void a(String str) {
        synchronized (this.g) {
            this.b.a(str);
        }
    }

    public void a(@NonNull Ml ml) {
        this.c.a(ml);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.Bi r7, @androidx.annotation.NonNull android.os.Bundle r8) {
        /*
            r6 = this;
            java.util.Map<com.yandex.metrica.impl.ob.Bi, java.util.List<java.lang.String>> r0 = r6.h
            boolean r0 = r0.containsKey(r7)
            if (r0 == 0) goto L99
            java.util.Map<com.yandex.metrica.impl.ob.Bi, java.util.List<java.lang.String>> r0 = r6.h
            java.lang.Object r0 = r0.get(r7)
            java.util.List r0 = (java.util.List) r0
            com.yandex.metrica.impl.ob.Qi r1 = r6.c
            boolean r1 = r1.a(r0)
            r2 = 0
            if (r1 == 0) goto L2a
            if (r0 != 0) goto L1c
            goto L26
        L1c:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.yandex.metrica.impl.ob.Qi r8 = r6.c
            r8.a(r0, r2)
        L26:
            r7.onReceive(r2)
            goto L87
        L2a:
            java.lang.String r1 = "startup_error_key_code"
            boolean r3 = r8.containsKey(r1)
            r4 = 1
            if (r3 == 0) goto L45
            int r8 = r8.getInt(r1)
            com.yandex.metrica.impl.ob.Ki r1 = com.yandex.metrica.impl.ob.Ki.UNKNOWN
            if (r8 == r4) goto L42
            r3 = 2
            if (r8 == r3) goto L3f
            goto L46
        L3f:
            com.yandex.metrica.impl.ob.Ki r1 = com.yandex.metrica.impl.ob.Ki.PARSE
            goto L46
        L42:
            com.yandex.metrica.impl.ob.Ki r1 = com.yandex.metrica.impl.ob.Ki.NETWORK
            goto L46
        L45:
            r1 = r2
        L46:
            if (r1 != 0) goto L65
            com.yandex.metrica.impl.ob.Qi r8 = r6.c
            boolean r8 = r8.a()
            if (r8 != 0) goto L63
            com.yandex.metrica.impl.ob.Lm r8 = r6.e
            if (r8 == 0) goto L60
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.util.Map<java.lang.String, java.lang.String> r4 = r6.i
            r5 = 0
            r3[r5] = r4
            java.lang.String r4 = "Clids error. Passed clids: %s, and clids from server are empty."
            r8.c(r4, r3)
        L60:
            com.yandex.metrica.IParamsCallback$Reason r8 = com.yandex.metrica.IParamsCallback.Reason.INCONSISTENT_CLIDS
            goto L66
        L63:
            com.yandex.metrica.impl.ob.Ki r1 = com.yandex.metrica.impl.ob.Ki.UNKNOWN
        L65:
            r8 = r2
        L66:
            if (r8 != 0) goto L77
            java.util.Map<com.yandex.metrica.impl.ob.Ki, com.yandex.metrica.IParamsCallback$Reason> r8 = com.yandex.metrica.impl.ob.Li.j
            com.yandex.metrica.IParamsCallback$Reason r3 = com.yandex.metrica.IParamsCallback.Reason.UNKNOWN
            java.lang.Object r8 = r8.get(r1)
            if (r8 != 0) goto L73
            goto L74
        L73:
            r3 = r8
        L74:
            r8 = r3
            com.yandex.metrica.IParamsCallback$Reason r8 = (com.yandex.metrica.IParamsCallback.Reason) r8
        L77:
            if (r0 != 0) goto L7a
            goto L84
        L7a:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.yandex.metrica.impl.ob.Qi r1 = r6.c
            r1.a(r0, r2)
        L84:
            r7.a(r8, r2)
        L87:
            java.util.Map<com.yandex.metrica.impl.ob.Bi, java.util.List<java.lang.String>> r8 = r6.h
            r8.remove(r7)
            java.util.Map<com.yandex.metrica.impl.ob.Bi, java.util.List<java.lang.String>> r7 = r6.h
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L99
            com.yandex.metrica.impl.ob.n2 r7 = r6.b
            r7.f()
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Li.a(com.yandex.metrica.impl.ob.Bi, android.os.Bundle):void");
    }
}

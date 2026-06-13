package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0702se {
    public static final Map<String, String> b = Collections.unmodifiableMap(new a());
    private C0727te a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.se$a */
    public class a extends HashMap<String, String> {
        public a() {
            put("20799a27-fa80-4b36-b2db-0f8141f24180", "13");
            put("01528cc0-dd34-494d-9218-24af1317e1ee", "17233");
            put("4e610cd2-753f-4bfc-9b05-772ce8905c5e", "21952");
            put("67bb016b-be40-4c08-a190-96a3f3b503d3", "22675");
            put("e4250327-8d3c-4d35-b9e8-3c1720a64b91", "22678");
            put("6c5f504e-8928-47b5-bfb5-73af8d8bf4b4", "30404");
            put("7d962ba4-a392-449a-a02d-6c5be5613928", "30407");
        }
    }

    public C0702se(C0727te c0727te) {
        this.a = c0727te;
    }

    public void a() {
        if (this.a.b(null) != null) {
            this.a.j();
            this.a.f();
        }
    }

    public void b() {
        Map<String, ?> all = this.a.b.getAll();
        for (String str : b.values()) {
            int i = C0727te.j;
            all.remove(new Be("init_event_pref_key", str).a());
        }
        LinkedList linkedList = new LinkedList();
        for (String str2 : all.keySet()) {
            try {
                int i2 = C0727te.j;
                linkedList.add(Integer.valueOf(Integer.parseInt(str2.replace("init_event_pref_key", ""))));
            } catch (Throwable unused) {
            }
        }
        a(linkedList.size() == 1 ? ((Integer) linkedList.getFirst()).toString() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r4 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = com.yandex.metrica.impl.ob.C0702se.b
            com.yandex.metrica.impl.ob.te r1 = r4.a
            java.lang.String r1 = r1.a
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L35
            com.yandex.metrica.impl.ob.te r1 = r4.a
            android.content.SharedPreferences r1 = r1.b
            java.util.Map r1 = r1.getAll()
            int r2 = com.yandex.metrica.impl.ob.C0727te.j
            com.yandex.metrica.impl.ob.Be r2 = new com.yandex.metrica.impl.ob.Be
            java.lang.String r3 = "init_event_pref_key"
            r2.<init>(r3, r0)
            java.lang.String r2 = r2.a()
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r2 = "DONE"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L35
            r1 = 1
            goto L36
        L35:
            r1 = 0
        L36:
            if (r1 == 0) goto L3b
            r4.a(r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0702se.c():void");
    }

    public void a(String str) {
        if (str != null) {
            C0727te c0727te = this.a;
            c0727te.getClass();
            c0727te.b.edit().remove(new Be("init_event_pref_key", str).a()).apply();
            this.a.j();
        }
    }
}

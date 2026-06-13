package com.webengage.sdk.android.actions.database;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.webengage.sdk.android.j0;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class DataHolder {
    private static DataHolder a;
    private static final Object b = new Object();
    private List<n> c = new ArrayList();
    public Map<String, Object> container;
    private List<Object> d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            a = iArr;
            try {
                iArr[WebEngageConstant.a.NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WebEngageConstant.a.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WebEngageConstant.a.SURVEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private DataHolder() {
        this.container = null;
        this.d = null;
        this.container = new HashMap();
        this.d = new ArrayList();
    }

    private void a(List<Object> list, Object obj, String str, o oVar) {
        List<n> list2 = this.c;
        if (list2 != null) {
            Iterator<n> it = list2.iterator();
            while (it.hasNext()) {
                it.next().a(list, obj, str, oVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(java.util.List<java.lang.Object> r12, java.lang.Object r13, java.lang.String r14, com.webengage.sdk.android.actions.database.o r15) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.DataHolder.b(java.util.List, java.lang.Object, java.lang.String, com.webengage.sdk.android.actions.database.o):void");
    }

    public static DataHolder get() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new DataHolder();
                }
            }
        }
        return a;
    }

    public Date A() {
        Date date;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("last_logged_in");
            date = (Date) a(this.d);
        }
        return date;
    }

    public boolean B() {
        boolean z;
        synchronized (b) {
            z = this.container.get("app_foreground") != null && ((Boolean) this.container.get("app_foreground")).booleanValue();
        }
        return z;
    }

    public boolean C() {
        boolean z;
        synchronized (b) {
            z = this.container.get("boot_up") != null && ((Boolean) this.container.get("boot_up")).booleanValue();
        }
        return z;
    }

    public boolean D() {
        boolean z;
        synchronized (b) {
            z = this.container.get("useLegacyRuleCompiler") != null && ((Boolean) this.container.get("useLegacyRuleCompiler")).booleanValue();
        }
        return z;
    }

    public Long a(Map<String, Object> map, WebEngageConstant.a aVar) {
        this.d.clear();
        this.d.add(f.SCOPES.toString());
        this.d.add(e(map, aVar) + "_click");
        Long l = (Long) a(this.d);
        return Long.valueOf(l == null ? 0L : l.longValue());
    }

    public Object a(String str) {
        Object obj;
        synchronized (b) {
            obj = this.container.get(str);
        }
        try {
            return DataType.cloneInternal(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.util.List<? extends java.lang.Object> r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.lang.Object r1 = com.webengage.sdk.android.actions.database.DataHolder.b
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.container     // Catch: java.lang.Throwable -> L9e
            r3 = 0
            java.lang.Object r4 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9e
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L27
            java.util.Map<java.lang.String, java.lang.Object> r2 = r7.container     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r3 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L9e
            goto L28
        L27:
            r2 = r0
        L28:
            r3 = 1
        L29:
            int r4 = r8.size()     // Catch: java.lang.Throwable -> L9e
            if (r3 >= r4) goto L97
            if (r2 == 0) goto L94
            boolean r4 = r2 instanceof java.util.Map     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L64
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L9e
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L9e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L9e
        L3f:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L93
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L9e
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r6 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L9e
            boolean r5 = r5.equalsIgnoreCase(r6)     // Catch: java.lang.Throwable -> L9e
            if (r5 == 0) goto L3f
            java.lang.Object r2 = r4.getValue()     // Catch: java.lang.Throwable -> L9e
            goto L94
        L64:
            boolean r4 = r2 instanceof java.util.List     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L93
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r4 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            if (r4 == 0) goto L93
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r5 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L9e
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> L9e
            if (r4 <= r5) goto L93
            java.lang.Object r4 = r8.get(r3)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L9e
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L9e
            goto L94
        L93:
            r2 = r0
        L94:
            int r3 = r3 + 1
            goto L29
        L97:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r8 = com.webengage.sdk.android.utils.DataType.cloneInternal(r2)     // Catch: java.lang.Exception -> L9d
            return r8
        L9d:
            return r0
        L9e:
            r8 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9e
            goto La2
        La1:
            throw r8
        La2:
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.DataHolder.a(java.util.List):java.lang.Object");
    }

    public void a() {
        synchronized (b) {
            Map map = (Map) a(f.EVENT.toString());
            HashMap map2 = null;
            if (map != null) {
                map2 = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()).equals("we_wk_session_delay")) {
                        map2.put("we_wk_session_delay", entry.getValue());
                    }
                }
            }
            this.d.clear();
            this.d.add(f.EVENT.toString());
            a(this.d, map2);
        }
    }

    public void a(long j) {
        synchronized (b) {
            this.container.put("f_activity_start_ep", Long.valueOf(j));
        }
    }

    public void a(n nVar) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(nVar);
    }

    public void a(String str, f fVar) {
        synchronized (b) {
            Map map = (Map) a(fVar.toString());
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    String str2 = (String) ((Map.Entry) it.next()).getKey();
                    if (str2 != null && str2.endsWith("_session")) {
                        a(str, str2, (Object) null, fVar);
                    }
                }
            }
        }
    }

    public void a(String str, Object obj) {
        synchronized (b) {
            this.d.clear();
            this.d.add(str);
            a(this.d, obj);
        }
    }

    public void a(String str, String str2, Number number, f fVar) {
        Number number2;
        synchronized (b) {
            this.d.clear();
            this.d.add(fVar.toString());
            this.d.add(str2);
            Number number3 = (Number) a(this.d);
            if (number3 == null) {
                number3 = 0;
            }
            Number numberValueOf = Double.valueOf(number3.doubleValue() + number.doubleValue());
            try {
                number2 = (Number) DataType.convert(numberValueOf, DataType.detect(number), false);
            } catch (Exception unused) {
            }
            try {
                b(this.d, number2, str, o.INCREMENT);
            } catch (Exception unused2) {
                numberValueOf = number2;
                b(this.d, numberValueOf, str, o.INCREMENT);
            }
        }
    }

    public void a(String str, String str2, Object obj, f fVar) {
        synchronized (b) {
            a(str, str2, obj, fVar, o.FORCE_UPDATE);
        }
    }

    public void a(String str, String str2, Object obj, f fVar, o oVar) {
        synchronized (b) {
            this.d.clear();
            this.d.add(fVar.toString());
            this.d.add(str2);
            b(this.d, obj, str, oVar);
        }
    }

    public void a(String str, String str2, Map<String, Object> map) {
        synchronized (b) {
            a(str, str2, map, f.EVENT_CRITERIA);
        }
    }

    public void a(String str, Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                a(str, entry.getKey(), (Number) entry.getValue(), f.ATTR);
            }
        }
    }

    public void a(List<Object> list, Object obj) {
        b(list, obj, null, o.FORCE_UPDATE);
    }

    public void a(Map<String, Object> map) {
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("custom");
            a(this.d, map);
        }
    }

    public void a(boolean z) {
        synchronized (b) {
            this.container.put("app_foreground", Boolean.valueOf(z));
        }
    }

    public boolean a(WebEngageConstant.a aVar) {
        synchronized (b) {
            boolean zBooleanValue = true;
            try {
                if (aVar == null) {
                    return true;
                }
                int i = a.a[aVar.ordinal()];
                if (i == 1) {
                    Boolean bool = (Boolean) b("opt_in_inapp");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    return zBooleanValue;
                }
                if (i != 2) {
                    return true;
                }
                Boolean bool2 = (Boolean) f(n0.k.toString());
                Boolean boolValueOf = Boolean.valueOf(bool2 == null ? true : bool2.booleanValue());
                Boolean bool3 = (Boolean) b("opt_in_push");
                Boolean boolValueOf2 = Boolean.valueOf(bool3 == null ? true : bool3.booleanValue());
                if (!boolValueOf.booleanValue() || !boolValueOf2.booleanValue()) {
                    zBooleanValue = false;
                }
                return zBooleanValue;
            } finally {
            }
        }
    }

    public boolean a(boolean z, boolean z2) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) a("entity_is_running");
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
        }
        boolean zCompareAndSet = atomicBoolean.compareAndSet(z, z2);
        b("entity_is_running", atomicBoolean);
        return zCompareAndSet;
    }

    public Long b() {
        Long l;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("b_session_count");
            l = (Long) a(this.d);
        }
        return l;
    }

    public Long b(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long lValueOf;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.SCOPES.toString());
            this.d.add(e(map, aVar) + "_close_session");
            Long l = (Long) a(this.d);
            lValueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return lValueOf;
    }

    public Object b(String str) {
        Object objA;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add(str);
            objA = a(this.d);
        }
        return objA;
    }

    public void b(String str, Object obj) {
        synchronized (b) {
            this.container.put(str, obj);
        }
    }

    public void b(String str, Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (n0.a(key) != null) {
                    a(str, key, (Number) entry.getValue(), f.USER);
                }
                if (j0.a(key)) {
                    a(str, key, (Number) entry.getValue(), f.ANDROID);
                }
            }
        }
    }

    public void b(Map<String, Object> map) {
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("system");
            a(this.d, map);
        }
    }

    public void b(boolean z) {
        synchronized (b) {
            this.container.put("boot_up", Boolean.valueOf(z));
        }
    }

    public Long c(String str) {
        Long lValueOf;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.SCOPES.toString());
            this.d.add(str + "_" + Promotion.ACTION_VIEW);
            Long l = (Long) a(this.d);
            lValueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return lValueOf;
    }

    public Long c(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long lValueOf;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.SCOPES.toString());
            this.d.add(e(map, aVar) + "_hide_session");
            Long l = (Long) a(this.d);
            lValueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return lValueOf;
    }

    public String c() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("gbp");
            str = (String) a(this.d);
        }
        return str;
    }

    public void c(String str, Map<String, Object> map) {
        synchronized (b) {
            this.d.clear();
            this.d.add(f.EVENT.toString());
            this.d.add(str);
            a(this.d, map);
        }
    }

    public void c(Map<String, Object> map) {
        synchronized (b) {
            this.container.putAll(map);
        }
    }

    public void c(boolean z) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) a("entity_is_running");
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
        }
        atomicBoolean.set(z);
        b("entity_is_running", atomicBoolean);
    }

    public Long d(String str) {
        Long lValueOf;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.SCOPES.toString());
            this.d.add(str + "_view_session");
            Long l = (Long) a(this.d);
            lValueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return lValueOf;
    }

    public Long d(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long lValueOf;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.SCOPES.toString());
            this.d.add(e(map, aVar) + "_" + Promotion.ACTION_VIEW);
            Long l = (Long) a(this.d);
            lValueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return lValueOf;
    }

    public String d() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("city");
            str = (String) a(this.d);
        }
        return str;
    }

    public void d(String str, Map<String, Object> map) {
        synchronized (b) {
            this.d.clear();
            this.d.add(f.LATEST_EVENT.toString());
            this.d.add(str);
            a(this.d, map);
        }
    }

    public void d(boolean z) {
        synchronized (b) {
            this.container.put("useLegacyRuleCompiler", Boolean.valueOf(z));
        }
    }

    public String e() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("country");
            str = (String) a(this.d);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[Catch: all -> 0x0070, TryCatch #0 {, blocks: (B:4:0x0003, B:13:0x0033, B:15:0x0043, B:17:0x005d, B:18:0x006a, B:19:0x006e, B:9:0x0025, B:10:0x0029, B:12:0x0031, B:11:0x002c), top: B:26:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String e(java.util.Map<java.lang.String, java.lang.Object> r7, com.webengage.sdk.android.utils.WebEngageConstant.a r8) {
        /*
            r6 = this;
            java.lang.Object r0 = com.webengage.sdk.android.actions.database.DataHolder.b
            monitor-enter(r0)
            java.lang.String r1 = "journeyId"
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L70
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r2 = com.webengage.sdk.android.utils.WebEngageConstant.b     // Catch: java.lang.Throwable -> L70
            r3 = 0
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> L70
            com.webengage.sdk.android.utils.WebEngageConstant$b r4 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r4     // Catch: java.lang.Throwable -> L70
            java.lang.String r4 = r4.b     // Catch: java.lang.Throwable -> L70
            int[] r5 = com.webengage.sdk.android.actions.database.DataHolder.a.a     // Catch: java.lang.Throwable -> L70
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L70
            r8 = r5[r8]     // Catch: java.lang.Throwable -> L70
            r5 = 1
            if (r8 == r5) goto L2c
            r3 = 3
            if (r8 == r3) goto L25
            goto L33
        L25:
            java.lang.Object r8 = r2.get(r5)     // Catch: java.lang.Throwable -> L70
        L29:
            com.webengage.sdk.android.utils.WebEngageConstant$b r8 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r8     // Catch: java.lang.Throwable -> L70
            goto L31
        L2c:
            java.lang.Object r8 = r2.get(r3)     // Catch: java.lang.Throwable -> L70
            goto L29
        L31:
            java.lang.String r4 = r8.b     // Catch: java.lang.Throwable -> L70
        L33:
            java.lang.Object r7 = r7.get(r4)     // Catch: java.lang.Throwable -> L70
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r8.<init>()     // Catch: java.lang.Throwable -> L70
            r8.append(r7)     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L6a
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L70
            r7.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r2 = "journey"
            r7.add(r2)     // Catch: java.lang.Throwable -> L70
            r7.add(r1)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "id"
            r7.add(r1)     // Catch: java.lang.Throwable -> L70
            java.lang.Object r7 = r6.a(r7)     // Catch: java.lang.Throwable -> L70
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L70
            if (r7 == 0) goto L6a
            java.lang.String r1 = "["
            r8.append(r1)     // Catch: java.lang.Throwable -> L70
            r8.append(r7)     // Catch: java.lang.Throwable -> L70
            java.lang.String r7 = "]"
            r8.append(r7)     // Catch: java.lang.Throwable -> L70
        L6a:
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L70
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L70
            return r7
        L70:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L70
            goto L74
        L73:
            throw r7
        L74:
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.DataHolder.e(java.util.Map, com.webengage.sdk.android.utils.WebEngageConstant$a):java.lang.String");
    }

    public Map<String, Object> e(String str) {
        Map<String, Object> map;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.EVENT_CRITERIA.toString());
            this.d.add(str);
            map = (Map) a(this.d);
        }
        return map;
    }

    public void e(String str, Map<String, Object> map) {
        synchronized (b) {
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a(str, entry.getKey(), entry.getValue(), f.ATTR);
                }
            }
        }
    }

    public Object f(String str) {
        Object objA;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.USER.toString());
            this.d.add(str);
            objA = a(this.d);
        }
        return objA;
    }

    public Map<String, Object> f() {
        Map<String, Object> map;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("custom");
            map = (Map) a(this.d);
        }
        return map;
    }

    public void f(String str, Map<String, Object> map) {
        synchronized (b) {
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a(str, entry.getKey(), entry.getValue(), f.ANDROID);
                }
            }
        }
    }

    public long g() {
        long jLongValue;
        synchronized (b) {
            jLongValue = this.container.containsKey("f_activity_start_ep") ? ((Long) this.container.get("f_activity_start_ep")).longValue() : -1L;
        }
        return jLongValue;
    }

    public void g(String str, Map<String, Object> map) {
        synchronized (b) {
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (n0.a(key) != null) {
                        a(str, key, entry.getValue(), f.USER);
                    }
                    if (j0.a(key)) {
                        a(str, key, entry.getValue(), f.ANDROID);
                    }
                }
            }
        }
    }

    public Long h() {
        Long l;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("session_count");
            l = (Long) a(this.d);
        }
        return l;
    }

    public Map<String, Object> i() {
        Map<String, Object> map;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("geoFences");
            map = (Map) a(this.d);
        }
        return map;
    }

    public String j() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("session_type");
            str = (String) a(this.d);
        }
        return str;
    }

    public Double k() {
        Double d;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("latitude");
            d = (Double) a(this.d);
        }
        return d;
    }

    public String l() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("locality");
            str = (String) a(this.d);
        }
        return str;
    }

    public Double m() {
        Double d;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("longitude");
            d = (Double) a(this.d);
        }
        return d;
    }

    public List<Object> n() {
        List<Object> list;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("events");
            this.d.add("we_wk_page_delay");
            list = (List) a(this.d);
        }
        return list;
    }

    public String o() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("postal_code");
            str = (String) a(this.d);
        }
        return str;
    }

    public String p() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add(TtmlNode.TAG_REGION);
            str = (String) a(this.d);
        }
        return str;
    }

    public String q() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("system");
            this.d.add(FirebaseAnalytics.Param.SCREEN_NAME);
            str = (String) a(this.d);
        }
        return str;
    }

    public String r() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("system");
            this.d.add("screen_path");
            str = (String) a(this.d);
        }
        return str;
    }

    public String s() {
        String str;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("system");
            this.d.add("screen_title");
            str = (String) a(this.d);
        }
        return str;
    }

    public List<Object> t() {
        List<Object> list;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("events");
            this.d.add("we_wk_session_delay");
            list = (List) a(this.d);
        }
        return list;
    }

    public Long u() {
        Long l;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("page_view_count_session");
            l = (Long) a(this.d);
        }
        return l;
    }

    public Map<String, Object> v() {
        Map<String, Object> map;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.PAGE.toString());
            this.d.add("system");
            map = (Map) a(this.d);
        }
        return map;
    }

    public Long w() {
        Long l;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("tzo");
            l = (Long) a(this.d);
        }
        return l;
    }

    public Map<String, List<Object>> x() {
        Map<String, List<Object>> map;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("tokens");
            map = (Map) a(this.d);
        }
        return map;
    }

    public Long y() {
        Long l;
        synchronized (b) {
            this.d.clear();
            this.d.add(f.ANDROID.toString());
            this.d.add("total_page_view_count");
            l = (Long) a(this.d);
        }
        return l;
    }

    public Map<String, Object> z() {
        Map<String, Object> map;
        synchronized (b) {
            this.d.clear();
            this.d.add("config");
            this.d.add("upfc");
            map = (Map) a(this.d);
        }
        return map;
    }
}

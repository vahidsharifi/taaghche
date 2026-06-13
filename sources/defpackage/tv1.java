package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tv1 {
    public static pv1 a = new pv1();

    public static void a() {
        a.getClass();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public static void b(String str) {
        a.getClass();
        ?? r0 = pv1.a;
        if (r0.contains(str)) {
            return;
        }
        r0.add(str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public static void c(String str) {
        a.getClass();
        ?? r0 = pv1.a;
        if (r0.contains(str)) {
            return;
        }
        r0.add(str);
    }
}

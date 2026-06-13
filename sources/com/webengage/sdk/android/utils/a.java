package com.webengage.sdk.android.utils;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    public static class b implements Runnable {
        private Object a;

        private b(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object obj = this.a;
                if (obj instanceof Runnable) {
                    ((Runnable) obj).run();
                } else if (obj instanceof com.webengage.sdk.android.utils.m.f) {
                    com.webengage.sdk.android.utils.m.g gVarA = ((com.webengage.sdk.android.utils.m.f) obj).a();
                    if (gVarA.n()) {
                        gVarA.b();
                    } else {
                        gVarA.a();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Object obj) {
        k.a().a(new b(obj));
    }
}

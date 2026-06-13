package com.webengage.sdk.android;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends h {

    /* JADX INFO: renamed from: com.webengage.sdk.android.a$a, reason: collision with other inner class name */
    public class RunnableC0104a implements Runnable {
        public Map<String, Object> a;

        public RunnableC0104a(Map<String, Object> map) {
            this.a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.e(aVar.d(aVar.d(this.a)));
            } catch (Exception e) {
                Logger.e("WebEngage", e.getMessage());
            }
        }
    }

    public a(Context context) {
        super(context);
    }

    public i a(Context context) {
        return i.a(context.getApplicationContext());
    }

    public void a(Object obj) {
        WebEngage.startService(o.a(g0.b, obj, this.b), this.b);
    }

    public void b(Object obj) {
        WebEngage.startService(o.a(g0.g, obj, this.b), this.b);
    }

    public void b(Map<String, Object> map) {
        com.webengage.sdk.android.utils.a.a(new RunnableC0104a(map));
    }

    public void c(Object obj) {
        WebEngage.startService(o.a(g0.j, new d0(g(), obj), this.b), this.b);
    }

    public void c(Map<String, Object> map) {
        e(d(d(map)));
    }

    public abstract Object d(Object obj);

    public abstract Object d(Map<String, Object> map);

    public abstract void e(Object obj);
}

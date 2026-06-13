package com.yandex.metrica.impl.ob;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Co {
    private volatile boolean a;

    public Co(boolean z) {
        this.a = false;
        this.a = z;
    }

    public abstract String a();

    public void a(String str) {
        a(6, str);
    }

    public abstract String b();

    public void b(String str) {
        a(4, str);
    }

    public boolean c() {
        return this.a;
    }

    public void d() {
        this.a = false;
    }

    public void e() {
        this.a = true;
    }

    public boolean f() {
        return this.a;
    }

    private String d(String str, Object[] objArr) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(a());
            if (str == null) {
                str = "";
            }
            sb.append(String.format(Locale.US, str, objArr));
            return sb.toString();
        } catch (Throwable unused) {
            return a();
        }
    }

    public void a(Throwable th, String str, Object... objArr) {
        Log.println(6, b(), d(str, objArr) + "\n" + Log.getStackTraceString(th));
    }

    public void b(String str, Object... objArr) {
        Log.println(5, b(), d(str, objArr));
    }

    public void c(String str) {
        a(5, str);
    }

    public void c(String str, Object... objArr) {
        if (f()) {
            Log.println(5, b(), d(str, objArr));
        }
    }

    public void a(int i, String str) {
        if (f()) {
            String strB = b();
            StringBuilder sb = new StringBuilder();
            sb.append(a());
            if (str == null) {
                str = "";
            }
            sb.append(str);
            Log.println(i, strB, sb.toString());
        }
    }

    public void a(String str, Object... objArr) {
        if (f()) {
            Log.println(4, b(), d(str, objArr));
        }
    }

    public void a(Throwable th, String str) {
        if (this.a) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a());
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            sb.append(sb2.toString());
            sb.append("\n");
            sb.append(Log.getStackTraceString(th));
            Log.println(6, "AppMetrica", sb.toString());
        }
    }
}

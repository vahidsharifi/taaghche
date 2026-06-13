package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Gm implements Km {
    private volatile String a;

    public String b() {
        String strA;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            if (this.a == null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    strA = a();
                } else {
                    strA = null;
                    try {
                        FutureTask futureTask = new FutureTask(new Fm(this));
                        Y.g().d().c().post(futureTask);
                        strA = (String) futureTask.get(5L, TimeUnit.SECONDS);
                    } catch (Throwable unused) {
                    }
                }
                this.a = strA;
            }
        }
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PrivateApi"})
    public String a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }
}

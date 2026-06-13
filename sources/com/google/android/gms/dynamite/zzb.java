package com.google.android.gms.dynamite;

import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import defpackage.q34;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    public static volatile ClassLoader a;

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    public static volatile Thread b;

    @Nullable
    public static synchronized ClassLoader a() {
        ClassLoader contextClassLoader = null;
        if (b == null) {
            b = b();
            if (b == null) {
                return null;
            }
        }
        synchronized (b) {
            try {
                contextClassLoader = b.getContextClassLoader();
            } catch (SecurityException e) {
                String strValueOf = String.valueOf(e.getMessage());
                if (strValueOf.length() != 0) {
                    "Failed to get thread context classloader ".concat(strValueOf);
                }
            }
        }
        return contextClassLoader;
    }

    @Nullable
    public static synchronized Thread b() {
        SecurityException e;
        Thread q34Var;
        Thread thread;
        ThreadGroup threadGroup;
        ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup2 == null) {
            return null;
        }
        synchronized (Void.class) {
            try {
                int iActiveGroupCount = threadGroup2.activeGroupCount();
                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                threadGroup2.enumerate(threadGroupArr);
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= iActiveGroupCount) {
                        threadGroup = null;
                        break;
                    }
                    threadGroup = threadGroupArr[i2];
                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                        break;
                    }
                    i2++;
                }
                if (threadGroup == null) {
                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                }
                int iActiveCount = threadGroup.activeCount();
                Thread[] threadArr = new Thread[iActiveCount];
                threadGroup.enumerate(threadArr);
                while (true) {
                    if (i >= iActiveCount) {
                        thread = null;
                        break;
                    }
                    thread = threadArr[i];
                    if ("GmsDynamite".equals(thread.getName())) {
                        break;
                    }
                    i++;
                }
            } catch (SecurityException e2) {
                e = e2;
                q34Var = null;
            }
            if (thread == null) {
                try {
                    q34Var = new q34(threadGroup);
                    try {
                        q34Var.setContextClassLoader(null);
                        q34Var.start();
                    } catch (SecurityException e3) {
                        e = e3;
                        String strValueOf = String.valueOf(e.getMessage());
                        if (strValueOf.length() != 0) {
                            "Failed to enumerate thread/threadgroup ".concat(strValueOf);
                        }
                    }
                } catch (SecurityException e4) {
                    e = e4;
                    q34Var = thread;
                }
                thread = q34Var;
            }
        }
        return thread;
    }

    @Nullable
    public static synchronized ClassLoader zza() {
        if (a == null) {
            a = a();
        }
        return a;
    }
}

package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.C0812x;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0870z2 implements C0812x.b {

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0870z2 g;

    @NonNull
    private final Context a;

    @Nullable
    private C0790w2 b;

    @NonNull
    private WeakReference<Activity> c = new WeakReference<>(null);

    @NonNull
    private final I9 d;

    @NonNull
    private final C0815x2 e;
    private boolean f;

    @VisibleForTesting
    public C0870z2(@NonNull Context context, @NonNull I9 i9, @NonNull C0815x2 c0815x2) {
        this.a = context;
        this.d = i9;
        this.e = c0815x2;
        this.b = i9.s();
        this.f = i9.x();
        Y.g().a().a(this);
    }

    @NonNull
    public static C0870z2 a(@NonNull Context context) {
        if (g == null) {
            synchronized (C0870z2.class) {
                if (g == null) {
                    g = new C0870z2(context, new I9(Ta.a(context).c()), new C0815x2());
                }
            }
        }
        return g;
    }

    private void b(@Nullable Context context) {
        C0790w2 c0790w2A;
        if (context == null || (c0790w2A = this.e.a(context)) == null || c0790w2A.equals(this.b)) {
            return;
        }
        this.b = c0790w2A;
        this.d.a(c0790w2A);
    }

    @Nullable
    @WorkerThread
    public synchronized C0790w2 a() {
        b(this.c.get());
        if (this.b == null) {
            if (U2.a(30)) {
                if (!this.f) {
                    b(this.a);
                    this.f = true;
                    this.d.z();
                }
            } else {
                b(this.a);
            }
        }
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.C0812x.b
    @WorkerThread
    public synchronized void a(@NonNull Activity activity) {
        this.c = new WeakReference<>(activity);
        if (this.b == null) {
            b(activity);
        }
    }
}

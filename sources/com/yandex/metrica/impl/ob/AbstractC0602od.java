package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0602od<T> {
    public static final long e = TimeUnit.SECONDS.toMillis(1);

    @NonNull
    public final Context a;

    @NonNull
    public final InterfaceC0478je b;

    @NonNull
    public final LocationListener c;

    @NonNull
    public final Looper d;

    public AbstractC0602od(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull InterfaceC0478je interfaceC0478je, @NonNull Looper looper) {
        this.a = context;
        this.c = locationListener;
        this.b = interfaceC0478je;
        this.d = looper;
    }

    public abstract void a();

    public abstract boolean a(@NonNull T t);

    public abstract void b();
}

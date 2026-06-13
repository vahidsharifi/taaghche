package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.Sg;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Lg {

    @NonNull
    private final Context a;

    @Nullable
    private Cursor b;

    public Lg(@NonNull Context context) {
        this.a = context;
    }

    @WorkerThread
    public void a(@NonNull InterfaceC0254ah interfaceC0254ah) {
        try {
            try {
                FutureTask futureTask = new FutureTask(new Kg(this));
                P0.i().s().a(futureTask).start();
                Ig ig = (Ig) futureTask.get(5L, TimeUnit.SECONDS);
                U2.a(this.b);
                ((Sg.a) interfaceC0254ah).a(ig);
            } finally {
                U2.a(this.b);
            }
        } catch (Throwable unused) {
            Rg rg = Rg.this;
            Rg.a(rg, null, Rg.c(rg));
        }
    }
}

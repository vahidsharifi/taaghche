package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0710sm extends BroadcastReceiver {

    @NonNull
    private final Vm<Context, Intent> a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sm$a */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Intent b;

        public a(Context context, Intent intent) {
            this.a = context;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0710sm.this.a.a(this.a, this.b);
        }
    }

    public C0710sm(@NonNull Vm<Context, Intent> vm, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.a = vm;
        this.b = interfaceExecutorC0786vn;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ((C0761un) this.b).execute(new a(context, intent));
    }
}

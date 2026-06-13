package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.android.billingclient.api.BillingClient;
import com.yandex.metrica.impl.ob.C0613p;
import com.yandex.metrica.impl.ob.InterfaceC0638q;
import com.yandex.metrica.impl.ob.InterfaceC0687s;
import com.yandex.metrica.impl.ob.InterfaceC0712t;
import com.yandex.metrica.impl.ob.InterfaceC0762v;
import com.yandex.metrica.impl.ob.r;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class fy3 implements r, InterfaceC0638q {

    @NonNull
    public final Context a;

    @NonNull
    public final Executor b;

    @NonNull
    public final Executor c;

    @NonNull
    public final InterfaceC0687s d;

    @NonNull
    public final InterfaceC0762v e;

    @NonNull
    public final InterfaceC0712t f;

    @Nullable
    public C0613p g;

    public class a extends sy3 {
        public final /* synthetic */ C0613p a;

        public a(C0613p c0613p) {
            this.a = c0613p;
        }

        @Override // defpackage.sy3
        public final void a() {
            BillingClient billingClientBuild = BillingClient.newBuilder(fy3.this.a).setListener(new pm2()).enablePendingPurchases().build();
            fy3 fy3Var = fy3.this;
            Executor executor = fy3Var.b;
            Executor executor2 = fy3Var.c;
            new Handler(Looper.getMainLooper());
            new HashSet();
            billingClientBuild.startConnection(new ll(executor, executor2, fy3Var));
        }
    }

    public fy3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull InterfaceC0687s interfaceC0687s, @NonNull InterfaceC0762v interfaceC0762v, @NonNull InterfaceC0712t interfaceC0712t) {
        this.a = context;
        this.b = executor;
        this.c = executor2;
        this.d = interfaceC0687s;
        this.e = interfaceC0762v;
        this.f = interfaceC0712t;
    }

    @Override // com.yandex.metrica.impl.ob.r
    public final synchronized void a(@Nullable C0613p c0613p) {
        this.g = c0613p;
    }

    @Override // com.yandex.metrica.impl.ob.r
    @WorkerThread
    public final void b() {
        C0613p c0613p = this.g;
        if (c0613p != null) {
            this.c.execute(new a(c0613p));
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    @NonNull
    public final Executor c() {
        return this.c;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    @NonNull
    public final InterfaceC0712t d() {
        return this.f;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    @NonNull
    public final InterfaceC0687s e() {
        return this.d;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    @NonNull
    public final InterfaceC0762v f() {
        return this.e;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    @NonNull
    public final Executor a() {
        return this.b;
    }
}

package defpackage;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.android.billingclient.api.BillingClient;
import com.yandex.metrica.impl.ob.C0613p;
import com.yandex.metrica.impl.ob.InterfaceC0638q;
import com.yandex.metrica.impl.ob.InterfaceC0687s;
import com.yandex.metrica.impl.ob.InterfaceC0712t;
import com.yandex.metrica.impl.ob.InterfaceC0737u;
import com.yandex.metrica.impl.ob.InterfaceC0762v;
import com.yandex.metrica.impl.ob.r;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ey3 implements r, InterfaceC0638q {
    public C0613p a;
    public final Context b;
    public final Executor c;
    public final Executor d;
    public final InterfaceC0712t e;
    public final InterfaceC0687s f;
    public final InterfaceC0762v g;

    public static final class a extends sy3 {
        public final /* synthetic */ C0613p b;

        public a(C0613p c0613p) {
            this.b = c0613p;
        }

        @Override // defpackage.sy3
        public final void a() {
            BillingClient billingClientBuild = BillingClient.newBuilder(ey3.this.b).setListener(new om2()).enablePendingPurchases().build();
            kb.e(billingClientBuild, "BillingClient\n          …                 .build()");
            billingClientBuild.startConnection(new kl(this.b, billingClientBuild, ey3.this));
        }
    }

    public ey3(Context context, Executor executor, Executor executor2, InterfaceC0737u interfaceC0737u, InterfaceC0712t interfaceC0712t, InterfaceC0687s interfaceC0687s, InterfaceC0762v interfaceC0762v) {
        kb.f(context, "context");
        kb.f(executor, "workerExecutor");
        kb.f(executor2, "uiExecutor");
        kb.f(interfaceC0737u, "billingInfoStorage");
        kb.f(interfaceC0712t, "billingInfoSender");
        this.b = context;
        this.c = executor;
        this.d = executor2;
        this.e = interfaceC0712t;
        this.f = interfaceC0687s;
        this.g = interfaceC0762v;
    }

    @Override // com.yandex.metrica.impl.ob.r
    public final synchronized void a(C0613p c0613p) {
        this.a = c0613p;
    }

    @Override // com.yandex.metrica.impl.ob.r
    @WorkerThread
    public final void b() {
        C0613p c0613p = this.a;
        if (c0613p != null) {
            this.d.execute(new a(c0613p));
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    public final Executor c() {
        return this.d;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    public final InterfaceC0712t d() {
        return this.e;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    public final InterfaceC0687s e() {
        return this.f;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    public final InterfaceC0762v f() {
        return this.g;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0638q
    public final Executor a() {
        return this.c;
    }
}

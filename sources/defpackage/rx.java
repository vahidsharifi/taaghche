package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public final class rx implements Runnable {
    public final /* synthetic */ ir.mservices.mybook.adapters.a a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ir.mservices.mybook.adapters.a aVar = rx.this.a;
            aVar.e = false;
            aVar.h(false);
        }
    }

    public rx(ir.mservices.mybook.adapters.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ir.mservices.mybook.adapters.a aVar = this.a;
        aVar.e(aVar.f.get(0));
        this.a.d.clear();
        this.a.f(0);
        this.a.e = true;
        new Handler().post(new a());
    }
}

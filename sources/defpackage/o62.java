package defpackage;

import android.app.Application;
import android.content.Context;
import ir.taaghche.downloader.service.NotificationBroadcastReceiver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class o62 extends rm0 {
    public static final /* synthetic */ int i = 0;

    public class a implements r80<Integer> {
        public a() {
        }

        @Override // defpackage.r80
        public final void accept(Integer num) {
            o62 o62Var = o62.this;
            o62Var.b.b();
            Iterator<wm0> it = o62Var.b.a.c.c.iterator();
            while (it.hasNext()) {
                o62Var.b.e(it.next().getId());
            }
            o62Var.b.c();
        }
    }

    public o62(Application application, oi3 oi3Var, om omVar, rt0 rt0Var) {
        super(application, oi3Var, omVar, rt0Var);
        NotificationBroadcastReceiver.c.d(v5.a()).f(new gp1(new a(), hs2.c));
    }

    @Override // defpackage.rm0
    public final ca2 i(Context context, oi3 oi3Var) {
        if (u62.h == null) {
            u62.h = new u62(context, this, oi3Var);
        }
        return u62.h;
    }

    @Override // defpackage.rm0
    public final void o() {
    }

    @Override // defpackage.rm0
    public final void t() {
    }
}

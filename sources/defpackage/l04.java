package defpackage;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class l04 extends zaq {
    public final /* synthetic */ zabe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(zabe zabeVar, Looper looper) {
        super(looper);
        this.a = zabeVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            zabe.c(this.a);
        } else {
            zabe zabeVar = this.a;
            zabeVar.b.lock();
            try {
                if (zabeVar.d()) {
                    zabeVar.f();
                }
            } finally {
                zabeVar.b.unlock();
            }
        }
    }
}

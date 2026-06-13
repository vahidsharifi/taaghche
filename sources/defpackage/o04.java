package defpackage;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.internal.zabi;
import com.google.android.gms.internal.base.zaq;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class o04 extends zaq {
    public final /* synthetic */ zabi a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o04(zabi zabiVar, Looper looper) {
        super(looper);
        this.a = zabiVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Lock lock;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                throw ((RuntimeException) message.obj);
            }
            return;
        }
        n04 n04Var = (n04) message.obj;
        zabi zabiVar = this.a;
        n04Var.getClass();
        zabiVar.a.lock();
        try {
            if (zabiVar.k != n04Var.a) {
                lock = zabiVar.a;
            } else {
                n04Var.a();
                lock = zabiVar.a;
            }
            lock.unlock();
        } catch (Throwable th) {
            zabiVar.a.unlock();
            throw th;
        }
    }
}

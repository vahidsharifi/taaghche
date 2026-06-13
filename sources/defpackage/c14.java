package defpackage;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.zacp;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class c14 extends zaq {
    public final /* synthetic */ zada a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(zada zadaVar, Looper looper) {
        super(looper);
        this.a = zadaVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            RuntimeException runtimeException = (RuntimeException) message.obj;
            String strValueOf = String.valueOf(runtimeException.getMessage());
            if (strValueOf.length() == 0) {
                throw runtimeException;
            }
            "Runtime exception on the transformation worker thread: ".concat(strValueOf);
            throw runtimeException;
        }
        PendingResult<?> pendingResult = (PendingResult) message.obj;
        synchronized (this.a.e) {
            try {
                zada zadaVar = (zada) Preconditions.checkNotNull(this.a.b);
                if (pendingResult == null) {
                    zadaVar.a(new Status(13, "Transform returned null"));
                } else if (pendingResult instanceof zacp) {
                    zadaVar.a(((zacp) pendingResult).a);
                } else {
                    zadaVar.zai(pendingResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

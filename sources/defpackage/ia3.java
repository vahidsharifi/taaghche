package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.GmsRpc;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class ia3 implements Continuation {
    public static final di3 a = new di3("NO_VALUE");
    public static final di3 b = new di3("NONE");
    public static final di3 c = new di3("PENDING");
    public static final ia3 d = new ia3();

    public static final v52 a(int i, int i2, gs gsVar) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(ad0.d("replay cannot be negative, but was ", i).toString());
        }
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException(ad0.d("extraBufferCapacity cannot be negative, but was ", i2).toString());
        }
        if (i > 0 || i2 > 0 || gsVar == gs.SUSPEND) {
            int i3 = i2 + i;
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            return new ha3(i, i3, gsVar);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + gsVar).toString());
    }

    public static /* synthetic */ v52 b(int i, gs gsVar, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            gsVar = gs.SUSPEND;
        }
        return a(i, 0, gsVar);
    }

    public static final w52 c(Object obj) {
        if (obj == null) {
            obj = oa0.g;
        }
        return new ve3(obj);
    }

    public static final tz0 d(ga3 ga3Var, qa0 qa0Var, int i, gs gsVar) {
        return ((i == 0 || i == -3) && gsVar == gs.SUSPEND) ? ga3Var : new yz(ga3Var, qa0Var, i, gsVar);
    }

    public static final tz0 e(ue3 ue3Var, qa0 qa0Var, int i, gs gsVar) {
        boolean z = false;
        if (i >= 0 && i < 2) {
            z = true;
        }
        return ((z || i == -2) && gsVar == gs.DROP_OLDEST) ? ue3Var : d(ue3Var, qa0Var, i, gsVar);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        int i = Rpc.h;
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            new StringBuilder(String.valueOf(task.getException()).length() + 22);
        }
        throw new IOException(GmsRpc.ERROR_SERVICE_NOT_AVAILABLE, task.getException());
    }
}

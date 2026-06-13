package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class p14<R extends Result> extends BasePendingResult<R> {
    public final R a;

    public p14(R r) {
        super(Looper.getMainLooper());
        this.a = r;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R createFailedResult(Status status) {
        if (status.getStatusCode() == this.a.getStatus().getStatusCode()) {
            return this.a;
        }
        throw new UnsupportedOperationException("Creating failed results is not supported");
    }
}

package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class a implements PendingResult.StatusListener {
    public final /* synthetic */ Batch a;

    public a(Batch batch) {
        this.a = batch;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(Status status) {
        synchronized (this.a.e) {
            try {
                if (this.a.isCanceled()) {
                    return;
                }
                if (status.isCanceled()) {
                    this.a.c = true;
                } else if (!status.isSuccess()) {
                    this.a.b = true;
                }
                Batch batch = this.a;
                int i = batch.a - 1;
                batch.a = i;
                if (i == 0) {
                    if (batch.c) {
                        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.cancel();
                    } else {
                        Status status2 = batch.b ? new Status(13) : Status.RESULT_SUCCESS;
                        Batch batch2 = this.a;
                        batch2.setResult(new BatchResult(status2, batch2.d));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

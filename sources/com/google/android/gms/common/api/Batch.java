package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Batch extends BasePendingResult<BatchResult> {
    public int a;
    public boolean b;
    public boolean c;
    public final PendingResult<?>[] d;
    public final Object e;

    public static final class Builder {
        public List<PendingResult<?>> a = new ArrayList();
        public GoogleApiClient b;

        public Builder(@NonNull GoogleApiClient googleApiClient) {
            this.b = googleApiClient;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @NonNull
        public <R extends Result> BatchResultToken<R> add(@NonNull PendingResult<R> pendingResult) {
            BatchResultToken<R> batchResultToken = new BatchResultToken<>(this.a.size());
            this.a.add((PendingResult<?>) pendingResult);
            return batchResultToken;
        }

        @NonNull
        public Batch build() {
            return new Batch(this.a, this.b);
        }
    }

    public /* synthetic */ Batch(List list, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.e = new Object();
        int size = list.size();
        this.a = size;
        PendingResult<?>[] pendingResultArr = new PendingResult[size];
        this.d = pendingResultArr;
        if (list.isEmpty()) {
            setResult(new BatchResult(Status.RESULT_SUCCESS, pendingResultArr));
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            PendingResult<?> pendingResult = (PendingResult) list.get(i);
            this.d[i] = pendingResult;
            pendingResult.addStatusListener(new a(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.PendingResult
    public void cancel() {
        super.cancel();
        for (PendingResult<?> pendingResult : this.d) {
            pendingResult.cancel();
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    @NonNull
    public BatchResult createFailedResult(@NonNull Status status) {
        return new BatchResult(status, this.d);
    }
}

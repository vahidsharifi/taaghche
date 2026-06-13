package androidx.hilt.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface WorkerAssistedFactory<T extends ListenableWorker> {
    @NonNull
    T create(@NonNull Context context, @NonNull WorkerParameters workerParameters);
}

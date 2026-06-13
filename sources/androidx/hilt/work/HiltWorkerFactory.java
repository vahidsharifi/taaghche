package androidx.hilt.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import defpackage.ul2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class HiltWorkerFactory extends WorkerFactory {
    private final Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>> mWorkerFactories;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public HiltWorkerFactory(@NonNull Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>> map) {
        this.mWorkerFactories = map;
    }

    @Override // androidx.work.WorkerFactory
    @Nullable
    public ListenableWorker createWorker(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        ul2<WorkerAssistedFactory<? extends ListenableWorker>> ul2Var = this.mWorkerFactories.get(str);
        if (ul2Var == null) {
            return null;
        }
        return ul2Var.get().create(context, workerParameters);
    }
}

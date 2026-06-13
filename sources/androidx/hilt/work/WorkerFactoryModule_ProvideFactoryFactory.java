package androidx.hilt.work;

import androidx.work.ListenableWorker;
import defpackage.ul2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerFactoryModule_ProvideFactoryFactory implements ul2 {
    private final ul2<Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>>> workerFactoriesProvider;

    public WorkerFactoryModule_ProvideFactoryFactory(ul2<Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>>> ul2Var) {
        this.workerFactoriesProvider = ul2Var;
    }

    public static WorkerFactoryModule_ProvideFactoryFactory create(ul2<Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>>> ul2Var) {
        return new WorkerFactoryModule_ProvideFactoryFactory(ul2Var);
    }

    public static HiltWorkerFactory provideFactory(Map<String, ul2<WorkerAssistedFactory<? extends ListenableWorker>>> map) {
        return new HiltWorkerFactory(map);
    }

    @Override // defpackage.ul2
    public HiltWorkerFactory get() {
        return provideFactory(this.workerFactoriesProvider.get());
    }
}

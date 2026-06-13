package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import defpackage.xt1;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class StatusRunnable<T> implements Runnable {
    private final SettableFuture<T> mFuture = SettableFuture.create();

    public class a extends StatusRunnable<List<WorkInfo>> {
        public final /* synthetic */ WorkManagerImpl a;
        public final /* synthetic */ List b;

        public a(WorkManagerImpl workManagerImpl, List list) {
            this.a = workManagerImpl;
            this.b = list;
        }

        @Override // androidx.work.impl.utils.StatusRunnable
        public final List<WorkInfo> runInternal() {
            return WorkSpec.WORK_INFO_MAPPER.apply(this.a.getWorkDatabase().workSpecDao().getWorkStatusPojoForIds(this.b));
        }
    }

    public class b extends StatusRunnable<WorkInfo> {
        public final /* synthetic */ WorkManagerImpl a;
        public final /* synthetic */ UUID b;

        public b(WorkManagerImpl workManagerImpl, UUID uuid) {
            this.a = workManagerImpl;
            this.b = uuid;
        }

        @Override // androidx.work.impl.utils.StatusRunnable
        public final WorkInfo runInternal() {
            WorkSpec.WorkInfoPojo workStatusPojoForId = this.a.getWorkDatabase().workSpecDao().getWorkStatusPojoForId(this.b.toString());
            if (workStatusPojoForId != null) {
                return workStatusPojoForId.toWorkInfo();
            }
            return null;
        }
    }

    public class c extends StatusRunnable<List<WorkInfo>> {
        public final /* synthetic */ WorkManagerImpl a;
        public final /* synthetic */ String b;

        public c(WorkManagerImpl workManagerImpl, String str) {
            this.a = workManagerImpl;
            this.b = str;
        }

        @Override // androidx.work.impl.utils.StatusRunnable
        public final List<WorkInfo> runInternal() {
            return WorkSpec.WORK_INFO_MAPPER.apply(this.a.getWorkDatabase().workSpecDao().getWorkStatusPojoForTag(this.b));
        }
    }

    public class d extends StatusRunnable<List<WorkInfo>> {
        public final /* synthetic */ WorkManagerImpl a;
        public final /* synthetic */ String b;

        public d(WorkManagerImpl workManagerImpl, String str) {
            this.a = workManagerImpl;
            this.b = str;
        }

        @Override // androidx.work.impl.utils.StatusRunnable
        public final List<WorkInfo> runInternal() {
            return WorkSpec.WORK_INFO_MAPPER.apply(this.a.getWorkDatabase().workSpecDao().getWorkStatusPojoForName(this.b));
        }
    }

    public class e extends StatusRunnable<List<WorkInfo>> {
        public final /* synthetic */ WorkManagerImpl a;
        public final /* synthetic */ WorkQuery b;

        public e(WorkManagerImpl workManagerImpl, WorkQuery workQuery) {
            this.a = workManagerImpl;
            this.b = workQuery;
        }

        @Override // androidx.work.impl.utils.StatusRunnable
        public final List<WorkInfo> runInternal() {
            return WorkSpec.WORK_INFO_MAPPER.apply(this.a.getWorkDatabase().rawWorkInfoDao().getWorkInfoPojos(RawQueries.workQueryToRawQuery(this.b)));
        }
    }

    @NonNull
    public static StatusRunnable<List<WorkInfo>> forStringIds(@NonNull WorkManagerImpl workManagerImpl, @NonNull List<String> list) {
        return new a(workManagerImpl, list);
    }

    @NonNull
    public static StatusRunnable<List<WorkInfo>> forTag(@NonNull WorkManagerImpl workManagerImpl, @NonNull String str) {
        return new c(workManagerImpl, str);
    }

    @NonNull
    public static StatusRunnable<WorkInfo> forUUID(@NonNull WorkManagerImpl workManagerImpl, @NonNull UUID uuid) {
        return new b(workManagerImpl, uuid);
    }

    @NonNull
    public static StatusRunnable<List<WorkInfo>> forUniqueWork(@NonNull WorkManagerImpl workManagerImpl, @NonNull String str) {
        return new d(workManagerImpl, str);
    }

    @NonNull
    public static StatusRunnable<List<WorkInfo>> forWorkQuerySpec(@NonNull WorkManagerImpl workManagerImpl, @NonNull WorkQuery workQuery) {
        return new e(workManagerImpl, workQuery);
    }

    @NonNull
    public xt1<T> getFuture() {
        return this.mFuture;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.mFuture.set(runInternal());
        } catch (Throwable th) {
            this.mFuture.setException(th);
        }
    }

    @WorkerThread
    public abstract T runInternal();
}

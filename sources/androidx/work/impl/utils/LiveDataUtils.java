package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class LiveDataUtils {

    /* JADX INFO: Add missing generic type declarations: [In] */
    public class a<In> implements Observer<In> {
        public Out a = null;
        public final /* synthetic */ TaskExecutor b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ Function d;
        public final /* synthetic */ MediatorLiveData e;

        /* JADX INFO: renamed from: androidx.work.impl.utils.LiveDataUtils$a$a, reason: collision with other inner class name */
        public class RunnableC0051a implements Runnable {
            public final /* synthetic */ Object a;

            public RunnableC0051a(Object obj) {
                this.a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.c) {
                    ?? Apply = a.this.d.apply(this.a);
                    a aVar = a.this;
                    Out out = aVar.a;
                    if (out == 0 && Apply != 0) {
                        aVar.a = Apply;
                        aVar.e.postValue(Apply);
                    } else if (out != 0 && !out.equals(Apply)) {
                        a aVar2 = a.this;
                        aVar2.a = Apply;
                        aVar2.e.postValue(Apply);
                    }
                }
            }
        }

        public a(TaskExecutor taskExecutor, Object obj, Function function, MediatorLiveData mediatorLiveData) {
            this.b = taskExecutor;
            this.c = obj;
            this.d = function;
            this.e = mediatorLiveData;
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(@Nullable In in) {
            this.b.executeOnBackgroundThread(new RunnableC0051a(in));
        }
    }

    private LiveDataUtils() {
    }

    public static <In, Out> LiveData<Out> dedupedMappedLiveDataFor(@NonNull LiveData<In> liveData, @NonNull Function<In, Out> function, @NonNull TaskExecutor taskExecutor) {
        Object obj = new Object();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new a(taskExecutor, obj, function, mediatorLiveData));
        return mediatorLiveData;
    }
}

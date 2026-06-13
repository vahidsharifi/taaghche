package androidx.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import defpackage.ic;
import defpackage.ie0;
import defpackage.je0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l;
import defpackage.m41;
import defpackage.m80;
import defpackage.q60;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.uu;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.xt1;
import defpackage.ya0;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends ListenableWorker {
    private final ta0 coroutineContext;
    private final SettableFuture<ListenableWorker.Result> future;
    private final q60 job;

    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CoroutineWorker.this.getFuture$work_runtime_ktx_release().isCancelled()) {
                CoroutineWorker.this.getJob$work_runtime_ktx_release().a(null);
            }
        }
    }

    @ie0(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public JobListenableFuture a;
        public int b;
        public final /* synthetic */ JobListenableFuture<ForegroundInfo> c;
        public final /* synthetic */ CoroutineWorker d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(JobListenableFuture<ForegroundInfo> jobListenableFuture, CoroutineWorker coroutineWorker, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = jobListenableFuture;
            this.d = coroutineWorker;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.c, this.d, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            JobListenableFuture jobListenableFuture;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.b;
            if (i == 0) {
                jk2.r(obj);
                JobListenableFuture<ForegroundInfo> jobListenableFuture2 = this.c;
                CoroutineWorker coroutineWorker = this.d;
                this.a = jobListenableFuture2;
                this.b = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == ya0Var) {
                    return ya0Var;
                }
                jobListenableFuture = jobListenableFuture2;
                obj = foregroundInfo;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jobListenableFuture = this.a;
                jk2.r(obj);
            }
            jobListenableFuture.complete(obj);
            return jq3.a;
        }
    }

    @ie0(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    public static final class c extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;

        public c(x90<? super c> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return CoroutineWorker.this.new c(x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((c) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            try {
                if (i == 0) {
                    jk2.r(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.a = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == ya0Var) {
                        return ya0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jk2.r(obj);
                }
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().set((ListenableWorker.Result) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().setException(th);
            }
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kb.f(context, "appContext");
        kb.f(workerParameters, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        this.job = l.b();
        SettableFuture<ListenableWorker.Result> settableFutureCreate = SettableFuture.create();
        kb.e(settableFutureCreate, "create()");
        this.future = settableFutureCreate;
        settableFutureCreate.addListener(new a(), getTaskExecutor().getBackgroundExecutor());
        this.coroutineContext = ql0.a;
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, x90 x90Var) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(x90<? super ListenableWorker.Result> x90Var);

    public ta0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(x90<? super ForegroundInfo> x90Var) {
        return getForegroundInfo$suspendImpl(this, x90Var);
    }

    @Override // androidx.work.ListenableWorker
    public final xt1<ForegroundInfo> getForegroundInfoAsync() {
        q60 q60VarB = l.b();
        xa0 xa0VarB = ic.b(getCoroutineContext().plus(q60VarB));
        JobListenableFuture jobListenableFuture = new JobListenableFuture(q60VarB, null, 2, null);
        m80.f(xa0VarB, null, 0, new b(jobListenableFuture, this, null), 3);
        return jobListenableFuture;
    }

    public final SettableFuture<ListenableWorker.Result> getFuture$work_runtime_ktx_release() {
        return this.future;
    }

    public final q60 getJob$work_runtime_ktx_release() {
        return this.job;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(ForegroundInfo foregroundInfo, x90<? super jq3> x90Var) throws Throwable {
        Object objT;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        xt1<Void> foregroundAsync = setForegroundAsync(foregroundInfo);
        kb.e(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                objT = foregroundAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            uu uuVar = new uu(je0.t(x90Var), 1);
            uuVar.u();
            foregroundAsync.addListener(new ListenableFutureKt$await$2$1(uuVar, foregroundAsync), DirectExecutor.INSTANCE);
            uuVar.i(new ListenableFutureKt$await$2$2(foregroundAsync));
            objT = uuVar.t();
        }
        return objT == ya0Var ? objT : jq3.a;
    }

    public final Object setProgress(Data data, x90<? super jq3> x90Var) throws Throwable {
        Object objT;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        xt1<Void> progressAsync = setProgressAsync(data);
        kb.e(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                objT = progressAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            uu uuVar = new uu(je0.t(x90Var), 1);
            uuVar.u();
            progressAsync.addListener(new ListenableFutureKt$await$2$1(uuVar, progressAsync), DirectExecutor.INSTANCE);
            uuVar.i(new ListenableFutureKt$await$2$2(progressAsync));
            objT = uuVar.t();
        }
        return objT == ya0Var ? objT : jq3.a;
    }

    @Override // androidx.work.ListenableWorker
    public final xt1<ListenableWorker.Result> startWork() {
        m80.f(ic.b(getCoroutineContext().plus(this.job)), null, 0, new c(null), 3);
        return this.future;
    }
}

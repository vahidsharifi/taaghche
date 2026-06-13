package androidx.paging;

import defpackage.c23;
import defpackage.kb;
import defpackage.ru0;
import defpackage.v13;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ScheduledExecutor extends v13 implements Executor {
    private final Executor executor;
    private final v13 scheduler;

    public static final class a implements Executor {
        public final /* synthetic */ v13.c a;

        public a(v13.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.a.a(runnable);
        }
    }

    public ScheduledExecutor(v13 v13Var) {
        kb.f(v13Var, "scheduler");
        v13.c cVarCreateWorker = v13Var.createWorker();
        kb.e(cVarCreateWorker, "scheduler.createWorker()");
        this.executor = new a(cVarCreateWorker);
        this.scheduler = v13Var;
    }

    @Override // defpackage.v13
    public v13.c createWorker() {
        v13.c cVarCreateWorker = this.scheduler.createWorker();
        kb.e(cVarCreateWorker, "scheduler.createWorker()");
        return cVarCreateWorker;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        kb.f(runnable, "command");
        this.executor.execute(runnable);
    }

    public ScheduledExecutor(Executor executor) {
        kb.f(executor, "executor");
        this.executor = executor;
        v13 v13Var = c23.a;
        this.scheduler = new ru0(executor);
    }
}

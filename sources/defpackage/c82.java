package defpackage;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import nene.downloadmanager.downloader.async.AsyncTaskCanceledException;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(9)
public abstract class c82<Params, Progress, Result> {
    public static final String g = f72.b("NeneAsyncTask");
    public static final d h = new d();
    public final e<Params, Result> b;
    public final FutureTask<Result> c;
    public Exception a = null;
    public volatile int d = 1;
    public final AtomicBoolean e = new AtomicBoolean();
    public final AtomicBoolean f = new AtomicBoolean();

    public class a extends e<Params, Result> {
        public a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public final Result call() {
            c82.this.f.set(true);
            Process.setThreadPriority(10);
            c82 c82Var = c82.this;
            Result result = (Result) c82Var.c(this.a);
            c82Var.i(result);
            return result;
        }
    }

    public class b extends FutureTask<Result> {
        public b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            try {
                c82 c82Var = c82.this;
                Result result = get();
                if (c82Var.f.get()) {
                    return;
                }
                c82Var.i(result);
            } catch (InterruptedException e) {
                String str = c82.g;
                f72.d(e);
            } catch (CancellationException unused) {
                c82 c82Var2 = c82.this;
                if (c82Var2.f.get()) {
                    return;
                }
                c82Var2.i(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occured while executing doInBackground()", e2.getCause());
            }
        }
    }

    public static class c<Data> {
        public final c82 a;
        public final Data[] b;

        public c(c82 c82Var, Data... dataArr) {
            this.a = c82Var;
            this.b = dataArr;
        }
    }

    public static class d extends Handler {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            c cVar = (c) message.obj;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                cVar.a.h(cVar.b);
            } else {
                c82 c82Var = cVar.a;
                Object obj = cVar.b[0];
                if (c82Var.e()) {
                    c82Var.f(obj);
                } else {
                    c82Var.g(obj);
                }
                c82Var.d = 3;
            }
        }
    }

    public static abstract class e<Params, Result> implements Callable<Result> {
        public Params[] a;
    }

    public c82() {
        a aVar = new a();
        this.b = aVar;
        this.c = new b(aVar);
    }

    public final boolean a() {
        this.e.set(true);
        return this.c.cancel(true);
    }

    public final void b() throws AsyncTaskCanceledException {
        if (e()) {
            StringBuilder sbA = p12.a("Task canceled ");
            sbA.append(kx0.h());
            throw new AsyncTaskCanceledException(sbA.toString());
        }
    }

    public abstract Result c(Params... paramsArr);

    public final c82<Params, Progress, Result> d(Executor executor, Params... paramsArr) {
        if (this.d != 1) {
            int iB = t6.b(this.d);
            if (iB == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (iB == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.d = 2;
        this.b.a = paramsArr;
        executor.execute(this.c);
        return this;
    }

    public final boolean e() {
        return this.e.get();
    }

    public abstract void f(Result result);

    public abstract void g(Result result);

    public void h(Progress... progressArr) {
    }

    public final Result i(Result result) {
        h.obtainMessage(1, new c(this, result)).sendToTarget();
        return result;
    }

    public final void j(Progress... progressArr) {
        if (e()) {
            return;
        }
        h.obtainMessage(2, new c(this, progressArr)).sendToTarget();
    }
}

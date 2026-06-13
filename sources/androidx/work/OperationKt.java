package androidx.work;

import androidx.work.Operation;
import defpackage.ie0;
import defpackage.je0;
import defpackage.kb;
import defpackage.uu;
import defpackage.x90;
import defpackage.xt1;
import defpackage.ya0;
import defpackage.z90;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class OperationKt {

    @ie0(c = "androidx.work.OperationKt", f = "Operation.kt", l = {39}, m = "await")
    public static final class a extends z90 {
        public xt1 a;
        public /* synthetic */ Object b;
        public int c;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return OperationKt.await(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object await(androidx.work.Operation r4, defpackage.x90<? super androidx.work.Operation.State.SUCCESS> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof androidx.work.OperationKt.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.work.OperationKt$a r0 = (androidx.work.OperationKt.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            androidx.work.OperationKt$a r0 = new androidx.work.OperationKt$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r5)
            goto L79
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.jk2.r(r5)
            xt1 r4 = r4.getResult()
            java.lang.String r5 = "result"
            defpackage.kb.e(r4, r5)
            boolean r5 = r4.isDone()
            if (r5 == 0) goto L50
            java.lang.Object r4 = r4.get()     // Catch: java.util.concurrent.ExecutionException -> L46
            goto L7a
        L46:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L4e
            goto L4f
        L4e:
            r4 = r5
        L4f:
            throw r4
        L50:
            r0.a = r4
            r0.c = r3
            uu r5 = new uu
            x90 r0 = defpackage.je0.t(r0)
            r5.<init>(r0, r3)
            r5.u()
            androidx.work.ListenableFutureKt$await$2$1 r0 = new androidx.work.ListenableFutureKt$await$2$1
            r0.<init>(r5, r4)
            androidx.work.DirectExecutor r2 = androidx.work.DirectExecutor.INSTANCE
            r4.addListener(r0, r2)
            androidx.work.ListenableFutureKt$await$2$2 r0 = new androidx.work.ListenableFutureKt$await$2$2
            r0.<init>(r4)
            r5.i(r0)
            java.lang.Object r5 = r5.t()
            if (r5 != r1) goto L79
            return r1
        L79:
            r4 = r5
        L7a:
            java.lang.String r5 = "result.await()"
            defpackage.kb.e(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.OperationKt.await(androidx.work.Operation, x90):java.lang.Object");
    }

    private static final Object await$$forInline(Operation operation, x90<? super Operation.State.SUCCESS> x90Var) throws Throwable {
        Object objT;
        xt1<Operation.State.SUCCESS> result = operation.getResult();
        kb.e(result, "result");
        if (result.isDone()) {
            try {
                objT = result.get();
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
            result.addListener(new ListenableFutureKt$await$2$1(uuVar, result), DirectExecutor.INSTANCE);
            uuVar.i(new ListenableFutureKt$await$2$2(result));
            objT = uuVar.t();
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        }
        kb.e(objT, "result.await()");
        return objT;
    }
}

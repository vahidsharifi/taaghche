package androidx.lifecycle;

import androidx.annotation.RequiresApi;
import defpackage.c13;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.qa0;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.yp0;
import java.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class FlowLiveDataConversions {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {97, 101, 102}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<vz0<? super T>, x90<? super jq3>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ LiveData<T> e;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        public static final class C0026a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ LiveData<T> a;
            public final /* synthetic */ Observer<T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0026a(LiveData<T> liveData, Observer<T> observer, x90<? super C0026a> x90Var) {
                super(2, x90Var);
                this.a = liveData;
                this.b = observer;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0026a(this.a, this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                C0026a c0026a = (C0026a) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                c0026a.invokeSuspend(jq3Var);
                return jq3Var;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                this.a.observeForever((Observer<? super T>) this.b);
                return jq3.a;
            }
        }

        @ie0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ LiveData<T> a;
            public final /* synthetic */ Observer<T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(LiveData<T> liveData, Observer<T> observer, x90<? super b> x90Var) {
                super(2, x90Var);
                this.a = liveData;
                this.b = observer;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new b(this.a, this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                b bVar = (b) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                bVar.invokeSuspend(jq3Var);
                return jq3Var;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                this.a.removeObserver((Observer<? super T>) this.b);
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LiveData<T> liveData, x90<? super a> x90Var) {
            super(2, x90Var);
            this.e = liveData;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.e, x90Var);
            aVar.d = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[Catch: all -> 0x00db, TRY_LEAVE, TryCatch #3 {all -> 0x00db, blocks: (B:29:0x00a3, B:31:0x00ab), top: B:52:0x00a3 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [androidx.lifecycle.Observer] */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v20 */
        /* JADX WARN: Type inference failed for: r7v4, types: [androidx.lifecycle.Observer, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, vz0] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00be -> B:48:0x008d). Please report as a decompilation issue!!! */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.FlowLiveDataConversions.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {75}, m = "invokeSuspend")
    public static final class b<T> extends xh3 implements m41<LiveDataScope<T>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ tz0<T> c;

        public static final class a<T> implements vz0 {
            public final /* synthetic */ LiveDataScope<T> a;

            public a(LiveDataScope<T> liveDataScope) {
                this.a = liveDataScope;
            }

            @Override // defpackage.vz0
            public final Object emit(T t, x90<? super jq3> x90Var) {
                Object objEmit = this.a.emit(t, x90Var);
                return objEmit == ya0.COROUTINE_SUSPENDED ? objEmit : jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(tz0<? extends T> tz0Var, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = tz0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = new b(this.c, x90Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((b) create((LiveDataScope) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                LiveDataScope liveDataScope = (LiveDataScope) this.b;
                tz0<T> tz0Var = this.c;
                a aVar = new a(liveDataScope);
                this.a = 1;
                if (tz0Var.collect(aVar, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    public static final <T> tz0<T> asFlow(LiveData<T> liveData) {
        kb.f(liveData, "<this>");
        return new c13(new a(liveData, null));
    }

    public static final <T> LiveData<T> asLiveData(tz0<? extends T> tz0Var) {
        kb.f(tz0Var, "<this>");
        return asLiveData$default(tz0Var, (qa0) null, 0L, 3, (Object) null);
    }

    public static final <T> LiveData<T> asLiveData(tz0<? extends T> tz0Var, qa0 qa0Var) {
        kb.f(tz0Var, "<this>");
        kb.f(qa0Var, "context");
        return asLiveData$default(tz0Var, qa0Var, 0L, 2, (Object) null);
    }

    public static final <T> LiveData<T> asLiveData(tz0<? extends T> tz0Var, qa0 qa0Var, long j) {
        kb.f(tz0Var, "<this>");
        kb.f(qa0Var, "context");
        return CoroutineLiveDataKt.liveData(qa0Var, j, new b(tz0Var, null));
    }

    public static /* synthetic */ LiveData asLiveData$default(tz0 tz0Var, qa0 qa0Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            qa0Var = yp0.a;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return asLiveData(tz0Var, qa0Var, j);
    }

    @RequiresApi(26)
    public static final <T> LiveData<T> asLiveData(tz0<? extends T> tz0Var, qa0 qa0Var, Duration duration) {
        kb.f(tz0Var, "<this>");
        kb.f(qa0Var, "context");
        kb.f(duration, "timeout");
        return asLiveData(tz0Var, qa0Var, Api26Impl.INSTANCE.toMillis(duration));
    }

    public static /* synthetic */ LiveData asLiveData$default(tz0 tz0Var, qa0 qa0Var, Duration duration, int i, Object obj) {
        if ((i & 1) != 0) {
            qa0Var = yp0.a;
        }
        return asLiveData(tz0Var, qa0Var, duration);
    }
}

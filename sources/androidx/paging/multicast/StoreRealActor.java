package androidx.paging.multicast;

import defpackage.ah0;
import defpackage.c01;
import defpackage.fm1;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.n60;
import defpackage.o41;
import defpackage.pz;
import defpackage.r01;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z90;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class StoreRealActor<T> {
    private final n60<jq3> closeCompleted;
    private final AtomicBoolean didClose;
    private final pz<Object> inboundChannel;
    public static final Companion Companion = new Companion(null);
    private static final Object CLOSE_TOKEN = new Object();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }

        public final Object getCLOSE_TOKEN() {
            return StoreRealActor.CLOSE_TOKEN;
        }
    }

    @ie0(c = "androidx.paging.multicast.StoreRealActor$1", f = "StoreRealActor.kt", l = {45}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<Object, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ StoreRealActor<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StoreRealActor<T> storeRealActor, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = storeRealActor;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create(obj, x90Var)).invokeSuspend(jq3.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.multicast.StoreRealActor$a for r3v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r3.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r4)
                goto L33
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L15:
                defpackage.jk2.r(r4)
                java.lang.Object r4 = r3.b
                androidx.paging.multicast.StoreRealActor$Companion r1 = androidx.paging.multicast.StoreRealActor.Companion
                java.lang.Object r1 = r1.getCLOSE_TOKEN()
                if (r4 != r1) goto L28
                androidx.paging.multicast.StoreRealActor<T> r4 = r3.c
                androidx.paging.multicast.StoreRealActor.access$doClose(r4)
                goto L33
            L28:
                androidx.paging.multicast.StoreRealActor<T> r1 = r3.c
                r3.a = r2
                java.lang.Object r4 = r1.handle(r4, r3)
                if (r4 != r0) goto L33
                return r0
            L33:
                jq3 r4 = defpackage.jq3.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.StoreRealActor.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @ie0(c = "androidx.paging.multicast.StoreRealActor$2", f = "StoreRealActor.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements o41<vz0<? super Object>, Throwable, x90<? super jq3>, Object> {
        public final /* synthetic */ StoreRealActor<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StoreRealActor<T> storeRealActor, x90<? super b> x90Var) {
            super(3, x90Var);
            this.a = storeRealActor;
        }

        @Override // defpackage.o41
        public final Object invoke(vz0<? super Object> vz0Var, Throwable th, x90<? super jq3> x90Var) throws Throwable {
            b bVar = new b(this.a, x90Var);
            jq3 jq3Var = jq3.a;
            bVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            this.a.doClose();
            return jq3.a;
        }
    }

    @ie0(c = "androidx.paging.multicast.StoreRealActor", f = "StoreRealActor.kt", l = {74, 76}, m = "close")
    public static final class c extends z90 {
        public StoreRealActor a;
        public /* synthetic */ Object b;
        public final /* synthetic */ StoreRealActor<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StoreRealActor<T> storeRealActor, x90<? super c> x90Var) {
            super(x90Var);
            this.c = storeRealActor;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.close(this);
        }
    }

    public StoreRealActor(xa0 xa0Var) {
        kb.f(xa0Var, "scope");
        pz<Object> pzVarA = ic.a(0, null, 6);
        this.inboundChannel = pzVarA;
        this.closeCompleted = fm1.d();
        this.didClose = new AtomicBoolean(false);
        m80.f(xa0Var, null, 0, new zz0(new c01(new r01(jk2.j(pzVarA), new a(this, null)), new b(this, null)), null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doClose() {
        if (this.didClose.compareAndSet(false, true)) {
            try {
                onClosed();
            } finally {
                this.inboundChannel.close(null);
                this.closeCompleted.complete();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object close(defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.multicast.StoreRealActor.c
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.multicast.StoreRealActor$c r0 = (androidx.paging.multicast.StoreRealActor.c) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            androidx.paging.multicast.StoreRealActor$c r0 = new androidx.paging.multicast.StoreRealActor$c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r6)
            goto L59
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            androidx.paging.multicast.StoreRealActor r2 = r0.a
            defpackage.jk2.r(r6)
            goto L4b
        L38:
            defpackage.jk2.r(r6)
            pz<java.lang.Object> r6 = r5.inboundChannel
            java.lang.Object r2 = androidx.paging.multicast.StoreRealActor.CLOSE_TOKEN
            r0.a = r5
            r0.d = r4
            java.lang.Object r6 = r6.send(r2, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r2 = r5
        L4b:
            n60<jq3> r6 = r2.closeCompleted
            r2 = 0
            r0.a = r2
            r0.d = r3
            java.lang.Object r6 = r6.I(r0)
            if (r6 != r1) goto L59
            return r1
        L59:
            jq3 r6 = defpackage.jq3.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.StoreRealActor.close(x90):java.lang.Object");
    }

    public abstract Object handle(T t, x90<? super jq3> x90Var);

    public void onClosed() {
    }

    public final Object send(T t, x90<? super jq3> x90Var) {
        Object objSend = this.inboundChannel.send(t, x90Var);
        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
    }
}

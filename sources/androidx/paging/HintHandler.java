package androidx.paging;

import androidx.paging.ViewportHint;
import defpackage.fp1;
import defpackage.gs;
import defpackage.ha3;
import defpackage.ia3;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.tz0;
import defpackage.v52;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class HintHandler {
    private final b state = new b(this);

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.PREPEND.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final class a {
        public ViewportHint a;
        public final v52<ViewportHint> b;

        public a(HintHandler hintHandler) {
            kb.f(hintHandler, "this$0");
            this.b = (ha3) ia3.b(1, gs.DROP_OLDEST, 2);
        }

        public final void a(ViewportHint viewportHint) {
            this.a = viewportHint;
            if (viewportHint != null) {
                this.b.c(viewportHint);
            }
        }
    }

    public final class b {
        public final a a;
        public final a b;
        public ViewportHint.Access c;
        public final ReentrantLock d;

        public b(HintHandler hintHandler) {
            kb.f(hintHandler, "this$0");
            this.a = new a(hintHandler);
            this.b = new a(hintHandler);
            this.d = new ReentrantLock();
        }

        public final void a(ViewportHint.Access access, m41<? super a, ? super a, jq3> m41Var) {
            ReentrantLock reentrantLock = this.d;
            reentrantLock.lock();
            if (access != null) {
                try {
                    this.c = access;
                } finally {
                    reentrantLock.unlock();
                }
            }
            m41Var.mo4invoke(this.a, this.b);
        }
    }

    public static final class c extends fp1 implements m41<a, a, jq3> {
        public final /* synthetic */ LoadType a;
        public final /* synthetic */ ViewportHint b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadType loadType, ViewportHint viewportHint) {
            super(2);
            this.a = loadType;
            this.b = viewportHint;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(a aVar, a aVar2) {
            a aVar3 = aVar;
            a aVar4 = aVar2;
            kb.f(aVar3, "prependHint");
            kb.f(aVar4, "appendHint");
            if (this.a == LoadType.PREPEND) {
                aVar3.a(this.b);
            } else {
                aVar4.a(this.b);
            }
            return jq3.a;
        }
    }

    public static final class d extends fp1 implements m41<a, a, jq3> {
        public final /* synthetic */ ViewportHint a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewportHint viewportHint) {
            super(2);
            this.a = viewportHint;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(a aVar, a aVar2) {
            a aVar3 = aVar;
            a aVar4 = aVar2;
            kb.f(aVar3, "prependHint");
            kb.f(aVar4, "appendHint");
            if (HintHandlerKt.shouldPrioritizeOver(this.a, aVar3.a, LoadType.PREPEND)) {
                aVar3.a(this.a);
            }
            if (HintHandlerKt.shouldPrioritizeOver(this.a, aVar4.a, LoadType.APPEND)) {
                aVar4.a(this.a);
            }
            return jq3.a;
        }
    }

    public final void forceSetHint(LoadType loadType, ViewportHint viewportHint) {
        kb.f(loadType, "loadType");
        kb.f(viewportHint, "viewportHint");
        if (!(loadType == LoadType.PREPEND || loadType == LoadType.APPEND)) {
            throw new IllegalArgumentException(kb.l("invalid load type for reset: ", loadType).toString());
        }
        this.state.a(null, new c(loadType, viewportHint));
    }

    public final ViewportHint.Access getLastAccessHint() {
        return this.state.c;
    }

    public final tz0<ViewportHint> hintFor(LoadType loadType) {
        kb.f(loadType, "loadType");
        int i = WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
        if (i == 1) {
            return this.state.a.b;
        }
        if (i == 2) {
            return this.state.b.b;
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void processHint(ViewportHint viewportHint) {
        kb.f(viewportHint, "viewportHint");
        this.state.a(viewportHint instanceof ViewportHint.Access ? (ViewportHint.Access) viewportHint : null, new d(viewportHint));
    }
}

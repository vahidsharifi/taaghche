package androidx.paging;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.fm1;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.n60;
import defpackage.oa0;
import defpackage.p41;
import defpackage.x52;
import defpackage.x90;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class UnbatchedFlowCombiner<T1, T2> {
    private final n60<jq3> initialDispatched;
    private final x52 lock;
    private final p41<T1, T2, CombineSource, x90<? super jq3>, Object> send;
    private final n60<jq3>[] valueReceived;
    private final Object[] values;

    @ie0(c = "androidx.paging.UnbatchedFlowCombiner", f = "FlowExt.kt", l = {TsExtractor.TS_PACKET_SIZE, 227, 205}, m = "onNext")
    public static final class a extends z90 {
        public UnbatchedFlowCombiner a;
        public Object b;
        public x52 c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ UnbatchedFlowCombiner<T1, T2> f;
        public int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(UnbatchedFlowCombiner<T1, T2> unbatchedFlowCombiner, x90<? super a> x90Var) {
            super(x90Var);
            this.f = unbatchedFlowCombiner;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return this.f.onNext(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnbatchedFlowCombiner(p41<? super T1, ? super T2, ? super CombineSource, ? super x90<? super jq3>, ? extends Object> p41Var) {
        kb.f(p41Var, "send");
        this.send = p41Var;
        this.initialDispatched = fm1.d();
        this.lock = oa0.b();
        n60<jq3>[] n60VarArr = new n60[2];
        for (int i = 0; i < 2; i++) {
            n60VarArr[i] = fm1.d();
        }
        this.valueReceived = n60VarArr;
        Object[] objArr = new Object[2];
        for (int i2 = 0; i2 < 2; i2++) {
            objArr[i2] = FlowExtKt.NULL;
        }
        this.values = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x009c, B:35:0x00a3, B:43:0x00b6, B:45:0x00be, B:55:0x00d5, B:59:0x00df, B:57:0x00da, B:58:0x00dd, B:51:0x00cd, B:41:0x00b2), top: B:76:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:33:0x009c, B:35:0x00a3, B:43:0x00b6, B:45:0x00be, B:55:0x00d5, B:59:0x00df, B:57:0x00da, B:58:0x00dd, B:51:0x00cd, B:41:0x00b2), top: B:76:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onNext(int r17, java.lang.Object r18, defpackage.x90<? super defpackage.jq3> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.UnbatchedFlowCombiner.onNext(int, java.lang.Object, x90):java.lang.Object");
    }
}

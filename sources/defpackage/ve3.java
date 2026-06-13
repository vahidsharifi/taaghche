package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class ve3<T> extends k0<we3> implements w52<T>, wu<T>, b51<T> {
    private volatile /* synthetic */ Object _state;
    public int e;

    @ie0(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {386, 398, 403}, m = "collect")
    public static final class a extends z90 {
        public ve3 a;
        public vz0 b;
        public we3 c;
        public um1 d;
        public Object e;
        public /* synthetic */ Object f;
        public final /* synthetic */ ve3<T> g;
        public int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ve3<T> ve3Var, x90<? super a> x90Var) {
            super(x90Var);
            this.g = ve3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= Integer.MIN_VALUE;
            return this.g.collect(null, this);
        }
    }

    public ve3(Object obj) {
        this._state = obj;
    }

    @Override // defpackage.v52
    public final void a() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.b51
    public final tz0<T> b(qa0 qa0Var, int i, gs gsVar) {
        return ia3.e(this, qa0Var, i, gsVar);
    }

    @Override // defpackage.v52
    public final boolean c(T t) {
        setValue(t);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0094, code lost:
    
        if (defpackage.jq3.a == r3) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:38:0x009d, B:40:0x00a3], limit reached: 79 */
    /* JADX WARN: Path cross not found for [B:40:0x00a3, B:38:0x009d], limit reached: 79 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x0039, B:34:0x0094, B:36:0x0098, B:38:0x009d, B:48:0x00be, B:53:0x00d7, B:54:0x00ef, B:60:0x0100, B:61:0x0105, B:64:0x010c, B:57:0x00f8, B:40:0x00a3, B:44:0x00aa, B:19:0x0050, B:22:0x005c, B:33:0x0084), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x0039, B:34:0x0094, B:36:0x0098, B:38:0x009d, B:48:0x00be, B:53:0x00d7, B:54:0x00ef, B:60:0x0100, B:61:0x0105, B:64:0x010c, B:57:0x00f8, B:40:0x00a3, B:44:0x00aa, B:19:0x0050, B:22:0x005c, B:33:0x0084), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:14:0x0039, B:34:0x0094, B:36:0x0098, B:38:0x009d, B:48:0x00be, B:53:0x00d7, B:54:0x00ef, B:60:0x0100, B:61:0x0105, B:64:0x010c, B:57:0x00f8, B:40:0x00a3, B:44:0x00aa, B:19:0x0050, B:22:0x005c, B:33:0x0084), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.ga3, defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super T> r18, defpackage.x90<?> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.collect(vz0, x90):java.lang.Object");
    }

    @Override // defpackage.k0
    public final l0 e() {
        return new we3();
    }

    @Override // defpackage.v52, defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        setValue(t);
        return jq3.a;
    }

    @Override // defpackage.k0
    public final l0[] f() {
        return new we3[2];
    }

    @Override // defpackage.w52
    public final T getValue() {
        di3 di3Var = oa0.g;
        T t = (T) this._state;
        if (t == di3Var) {
            return null;
        }
        return t;
    }

    @Override // defpackage.w52
    public final void setValue(T t) {
        int i;
        Object obj;
        di3 di3Var;
        boolean z;
        boolean z2;
        if (t == null) {
            t = (T) oa0.g;
        }
        synchronized (this) {
            if (kb.a(this._state, t)) {
                return;
            }
            this._state = t;
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return;
            }
            int i3 = i2 + 1;
            this.e = i3;
            Object obj2 = this.a;
            while (true) {
                we3[] we3VarArr = (we3[]) obj2;
                if (we3VarArr != null) {
                    for (we3 we3Var : we3VarArr) {
                        if (we3Var != null) {
                            while (true) {
                                Object obj3 = we3Var._state;
                                if (obj3 != null && obj3 != (di3Var = ia3.c)) {
                                    di3 di3Var2 = ia3.b;
                                    if (obj3 != di3Var2) {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = we3.a;
                                        while (true) {
                                            if (!atomicReferenceFieldUpdater.compareAndSet(we3Var, obj3, di3Var2)) {
                                                if (atomicReferenceFieldUpdater.get(we3Var) != obj3) {
                                                    z2 = false;
                                                    break;
                                                }
                                            } else {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                        if (z2) {
                                            ((uu) obj3).resumeWith(jq3.a);
                                            break;
                                        }
                                    } else {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = we3.a;
                                        while (true) {
                                            if (!atomicReferenceFieldUpdater2.compareAndSet(we3Var, obj3, di3Var)) {
                                                if (atomicReferenceFieldUpdater2.get(we3Var) != obj3) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                z = true;
                                                break;
                                            }
                                        }
                                        if (z) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return;
                    }
                    obj = this.a;
                }
                obj2 = obj;
                i3 = i;
            }
        }
    }
}

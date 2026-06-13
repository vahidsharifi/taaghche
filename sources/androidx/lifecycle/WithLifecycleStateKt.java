package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.fi0;
import defpackage.fp1;
import defpackage.je0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.jz1;
import defpackage.kb;
import defpackage.lz1;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.uu;
import defpackage.w31;
import defpackage.x90;
import defpackage.y31;
import defpackage.yp0;

/* JADX INFO: loaded from: classes.dex */
public final class WithLifecycleStateKt {

    public static final class a implements Runnable {
        public final /* synthetic */ Lifecycle a;
        public final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 b;

        public a(Lifecycle lifecycle, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) {
            this.a = lifecycle;
            this.b = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.addObserver(this.b);
        }
    }

    public static final class b extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ ta0 a;
        public final /* synthetic */ Lifecycle b;
        public final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ta0 ta0Var, Lifecycle lifecycle, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) {
            super(1);
            this.a = ta0Var;
            this.b = lifecycle;
            this.c = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            ta0 ta0Var = this.a;
            yp0 yp0Var = yp0.a;
            if (ta0Var.isDispatchNeeded(yp0Var)) {
                this.a.dispatch(yp0Var, new androidx.lifecycle.b(this.b, this.c));
            } else {
                this.b.removeObserver(this.c);
            }
            return jq3.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2, reason: invalid class name */
    public static final class AnonymousClass2<R> extends fp1 implements w31<R> {
        public final /* synthetic */ w31<R> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(w31<? extends R> w31Var) {
            super(0);
            this.$block = w31Var;
        }

        @Override // defpackage.w31
        public final R invoke() {
            return this.$block.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.lifecycle.LifecycleObserver, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1] */
    public static final <R> Object suspendWithStateAtLeastUnchecked(final Lifecycle lifecycle, final Lifecycle.State state, boolean z, ta0 ta0Var, final w31<? extends R> w31Var, x90<? super R> x90Var) {
        final uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        ?? r7 = new LifecycleEventObserver() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Object objK;
                kb.f(lifecycleOwner, "source");
                kb.f(event, "event");
                if (event != Lifecycle.Event.upTo(state)) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.removeObserver(this);
                        uuVar.resumeWith(jk2.k(new LifecycleDestroyedException()));
                        return;
                    }
                    return;
                }
                lifecycle.removeObserver(this);
                x90 x90Var2 = uuVar;
                try {
                    objK = w31Var.invoke();
                } catch (Throwable th) {
                    objK = jk2.k(th);
                }
                x90Var2.resumeWith(objK);
            }
        };
        if (z) {
            ta0Var.dispatch(yp0.a, new a(lifecycle, r7));
        } else {
            lifecycle.addObserver(r7);
        }
        uuVar.i(new b(ta0Var, lifecycle, r7));
        return uuVar.t();
    }

    public static final <R> Object withCreated(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return w31Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    private static final <R> Object withCreated$$forInline(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    public static final <R> Object withResumed(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return w31Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    private static final <R> Object withResumed$$forInline(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    public static final <R> Object withStarted(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return w31Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    private static final <R> Object withStarted$$forInline(Lifecycle lifecycle, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    public static final <R> Object withStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        if (!(state.compareTo(Lifecycle.State.CREATED) >= 0)) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
        }
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return w31Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    private static final <R> Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            fi0 fi0Var = ql0.a;
            lz1.a.N();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return w31Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    private static final <R> Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    private static final <R> Object withCreated$$forInline(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        kb.e(lifecycleOwner.getLifecycle(), "lifecycle");
        Lifecycle.State state = Lifecycle.State.CREATED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    private static final <R> Object withResumed$$forInline(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        kb.e(lifecycleOwner.getLifecycle(), "lifecycle");
        Lifecycle.State state = Lifecycle.State.RESUMED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    private static final <R> Object withStarted$$forInline(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        kb.e(lifecycleOwner.getLifecycle(), "lifecycle");
        Lifecycle.State state = Lifecycle.State.STARTED;
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        kb.e(lifecycleOwner.getLifecycle(), "lifecycle");
        if (!(state.compareTo(Lifecycle.State.CREATED) >= 0)) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
        }
        fi0 fi0Var = ql0.a;
        lz1.a.N();
        throw null;
    }

    public static final <R> Object withCreated(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.CREATED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return w31Var.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    public static final <R> Object withResumed(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.RESUMED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return w31Var.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    public static final <R> Object withStarted(LifecycleOwner lifecycleOwner, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        Lifecycle.State state = Lifecycle.State.STARTED;
        fi0 fi0Var = ql0.a;
        jz1 jz1VarN = lz1.a.N();
        boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return w31Var.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
    }

    public static final <R> Object withStateAtLeast(LifecycleOwner lifecycleOwner, Lifecycle.State state, w31<? extends R> w31Var, x90<? super R> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            fi0 fi0Var = ql0.a;
            jz1 jz1VarN = lz1.a.N();
            boolean zIsDispatchNeeded = jz1VarN.isDispatchNeeded(x90Var.getContext());
            if (!zIsDispatchNeeded) {
                if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                        return w31Var.invoke();
                    }
                } else {
                    throw new LifecycleDestroyedException();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, jz1VarN, new AnonymousClass2(w31Var), x90Var);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}

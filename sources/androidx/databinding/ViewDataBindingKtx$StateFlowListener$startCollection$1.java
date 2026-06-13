package androidx.databinding;

import androidx.databinding.ViewDataBindingKtx;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1", f = "ViewDataBindingKtx.kt", l = {116}, m = "invokeSuspend")
public final class ViewDataBindingKtx$StateFlowListener$startCollection$1 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public final /* synthetic */ tz0<Object> $flow;
    public int label;
    public final /* synthetic */ ViewDataBindingKtx.StateFlowListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewDataBindingKtx$StateFlowListener$startCollection$1(tz0<? extends Object> tz0Var, ViewDataBindingKtx.StateFlowListener stateFlowListener, x90<? super ViewDataBindingKtx$StateFlowListener$startCollection$1> x90Var) {
        super(2, x90Var);
        this.$flow = tz0Var;
        this.this$0 = stateFlowListener;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new ViewDataBindingKtx$StateFlowListener$startCollection$1(this.$flow, this.this$0, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((ViewDataBindingKtx$StateFlowListener$startCollection$1) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            jk2.r(obj);
            tz0<Object> tz0Var = this.$flow;
            final ViewDataBindingKtx.StateFlowListener stateFlowListener = this.this$0;
            vz0<? super Object> vz0Var = new vz0<Object>() { // from class: androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1$invokeSuspend$$inlined$collect$1
                @Override // defpackage.vz0
                public Object emit(Object obj2, x90 x90Var) {
                    jq3 jq3Var;
                    ViewDataBinding binder = stateFlowListener.listener.getBinder();
                    if (binder == null) {
                        jq3Var = null;
                    } else {
                        binder.handleFieldChange(stateFlowListener.listener.mLocalFieldId, stateFlowListener.listener.getTarget(), 0);
                        jq3Var = jq3.a;
                    }
                    return jq3Var == ya0.COROUTINE_SUSPENDED ? jq3Var : jq3.a;
                }
            };
            this.label = 1;
            if (tz0Var.collect(vz0Var, this) == ya0Var) {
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

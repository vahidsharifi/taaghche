package defpackage;

import defpackage.qa0;
import defpackage.um1;

/* JADX INFO: loaded from: classes3.dex */
public final class b13 extends fp1 implements m41<Integer, qa0.a, Integer> {
    public final /* synthetic */ z03<?> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b13(z03<?> z03Var) {
        super(2);
        this.a = z03Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Integer mo4invoke(Integer num, qa0.a aVar) {
        int iIntValue = num.intValue();
        qa0.a aVar2 = aVar;
        qa0.b<?> key = aVar2.getKey();
        qa0.a aVar3 = this.a.b.get(key);
        int i = um1.w;
        if (key != um1.b.a) {
            return Integer.valueOf(aVar2 != aVar3 ? Integer.MIN_VALUE : iIntValue + 1);
        }
        um1 um1Var = (um1) aVar3;
        um1 parent = (um1) aVar2;
        while (true) {
            if (parent != null) {
                if (parent == um1Var || !(parent instanceof m23)) {
                    break;
                }
                e20 e20VarB = ((m23) parent).B();
                parent = e20VarB != null ? e20VarB.getParent() : null;
            } else {
                parent = null;
                break;
            }
        }
        if (parent == um1Var) {
            if (um1Var != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + um1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}

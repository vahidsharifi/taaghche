package defpackage;

import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class gk1 extends DiffUtil.ItemCallback<jl1> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(jl1 jl1Var, jl1 jl1Var2) {
        jl1 jl1Var3 = jl1Var;
        jl1 jl1Var4 = jl1Var2;
        kb.f(jl1Var3, "oldItem");
        kb.f(jl1Var4, "newItem");
        return kb.a(jl1Var3, jl1Var4);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(jl1 jl1Var, jl1 jl1Var2) {
        jl1 jl1Var3 = jl1Var;
        jl1 jl1Var4 = jl1Var2;
        kb.f(jl1Var3, "oldItem");
        kb.f(jl1Var4, "newItem");
        return jl1Var3.getId() == jl1Var4.getId();
    }
}

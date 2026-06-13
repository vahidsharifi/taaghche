package androidx.core.util;

import android.annotation.SuppressLint;
import defpackage.kb;
import defpackage.qe2;

/* JADX INFO: loaded from: classes.dex */
public final class PairKt {
    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return pair.second;
    }

    public static final <F, S> android.util.Pair<F, S> toAndroidPair(qe2<? extends F, ? extends S> qe2Var) {
        kb.f(qe2Var, "<this>");
        return new android.util.Pair<>(qe2Var.a, qe2Var.b);
    }

    public static final <F, S> Pair<F, S> toAndroidXPair(qe2<? extends F, ? extends S> qe2Var) {
        kb.f(qe2Var, "<this>");
        return new Pair<>(qe2Var.a, qe2Var.b);
    }

    public static final <F, S> qe2<F, S> toKotlinPair(Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return new qe2<>(pair.first, pair.second);
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(android.util.Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return (F) pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(android.util.Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return (S) pair.second;
    }

    public static final <F, S> qe2<F, S> toKotlinPair(android.util.Pair<F, S> pair) {
        kb.f(pair, "<this>");
        return new qe2<>(pair.first, pair.second);
    }
}

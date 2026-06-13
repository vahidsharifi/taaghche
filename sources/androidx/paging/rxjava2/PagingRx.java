package androidx.paging.rxjava2;

import androidx.annotation.CheckResult;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingData;
import androidx.paging.PagingDataTransforms;
import defpackage.a11;
import defpackage.ai;
import defpackage.f03;
import defpackage.jk2;
import defpackage.k12;
import defpackage.kb;
import defpackage.kx0;
import defpackage.m41;
import defpackage.me2;
import defpackage.ne2;
import defpackage.ob3;
import defpackage.oe2;
import defpackage.pe2;
import defpackage.v90;
import defpackage.xa0;
import defpackage.xa2;
import defpackage.y31;
import defpackage.ya2;
import defpackage.yo2;
import defpackage.yp0;
import defpackage.zl2;

/* JADX INFO: loaded from: classes.dex */
public final class PagingRx {
    public static final <T> a11<PagingData<T>> cachedIn(a11<PagingData<T>> a11Var, xa0 xa0Var) {
        kb.f(a11Var, "<this>");
        kb.f(xa0Var, "scope");
        v90[] v90VarArr = yo2.a;
        return kx0.d(CachedPagingDataKt.cachedIn(new zl2(a11Var), xa0Var));
    }

    @CheckResult
    public static final <T> PagingData<T> filter(PagingData<T> pagingData, y31<? super T, ? extends ob3<Boolean>> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(y31Var, "predicate");
        return PagingDataTransforms.filter(pagingData, new me2(y31Var, null));
    }

    @CheckResult
    public static final <T, R> PagingData<R> flatMap(PagingData<T> pagingData, y31<? super T, ? extends ob3<Iterable<R>>> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(y31Var, "transform");
        return PagingDataTransforms.flatMap(pagingData, new ne2(y31Var, null));
    }

    public static final <Key, Value> a11<PagingData<Value>> getFlowable(Pager<Key, Value> pager) {
        kb.f(pager, "<this>");
        return kx0.d(jk2.b(pager.getFlow(), -1));
    }

    public static final <Key, Value> xa2<PagingData<Value>> getObservable(Pager<Key, Value> pager) {
        kb.f(pager, "<this>");
        return xa2.c(new f03(yp0.a, jk2.i(pager.getFlow())));
    }

    @CheckResult
    public static final <T extends R, R> PagingData<R> insertSeparators(PagingData<T> pagingData, m41<? super T, ? super T, ? extends k12<R>> m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(m41Var, "generator");
        return PagingDataTransforms.insertSeparators$default(pagingData, null, new oe2(m41Var, null), 1, null);
    }

    @CheckResult
    public static final <T, R> PagingData<R> map(PagingData<T> pagingData, y31<? super T, ? extends ob3<R>> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(y31Var, "transform");
        return PagingDataTransforms.map(pagingData, new pe2(y31Var, null));
    }

    public static final <T> xa2<PagingData<T>> cachedIn(xa2<PagingData<T>> xa2Var, xa0 xa0Var) {
        kb.f(xa2Var, "<this>");
        kb.f(xa0Var, "scope");
        a11<PagingData<T>> a11VarJ = xa2Var.j(ai.LATEST);
        v90[] v90VarArr = yo2.a;
        return new ya2(new f03(yp0.a, CachedPagingDataKt.cachedIn(new zl2(a11VarJ), xa0Var)));
    }
}

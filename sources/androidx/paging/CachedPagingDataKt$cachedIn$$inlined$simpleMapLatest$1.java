package androidx.paging;

import defpackage.e52;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.o41;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", f = "CachedPagingData.kt", l = {222}, m = "invokeSuspend")
public final class CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1<T> extends xh3 implements o41<vz0<? super e52<T>>, PagingData<T>, x90<? super jq3>, Object> {
    public final /* synthetic */ xa0 $scope$inlined;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1(x90 x90Var, xa0 xa0Var) {
        super(3, x90Var);
        this.$scope$inlined = xa0Var;
    }

    @Override // defpackage.o41
    public final Object invoke(vz0<? super e52<T>> vz0Var, PagingData<T> pagingData, x90<? super jq3> x90Var) {
        CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1 cachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1 = new CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1(x90Var, this.$scope$inlined);
        cachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1.L$0 = vz0Var;
        cachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1.L$1 = pagingData;
        return cachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1.invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            jk2.r(obj);
            vz0 vz0Var = (vz0) this.L$0;
            e52 e52Var = new e52(this.$scope$inlined, (PagingData) this.L$1);
            this.label = 1;
            if (vz0Var.emit(e52Var, this) == ya0Var) {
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

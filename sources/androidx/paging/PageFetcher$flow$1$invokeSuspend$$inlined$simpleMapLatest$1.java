package androidx.paging;

import androidx.paging.PageFetcher;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.o41;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", l = {226}, m = "invokeSuspend")
public final class PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1<Key, Value> extends xh3 implements o41<vz0<? super PagingData<Value>>, PageFetcher.a<Key, Value>, x90<? super jq3>, Object> {
    public final /* synthetic */ RemoteMediatorAccessor $remoteMediatorAccessor$inlined;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ PageFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1(x90 x90Var, PageFetcher pageFetcher, RemoteMediatorAccessor remoteMediatorAccessor) {
        super(3, x90Var);
        this.this$0 = pageFetcher;
        this.$remoteMediatorAccessor$inlined = remoteMediatorAccessor;
    }

    @Override // defpackage.o41
    public final Object invoke(vz0<? super PagingData<Value>> vz0Var, PageFetcher.a<Key, Value> aVar, x90<? super jq3> x90Var) {
        PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1 pageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1 = new PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1(x90Var, this.this$0, this.$remoteMediatorAccessor$inlined);
        pageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1.L$0 = vz0Var;
        pageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1.L$1 = aVar;
        return pageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1.invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            jk2.r(obj);
            vz0 vz0Var = (vz0) this.L$0;
            PageFetcher.a aVar = (PageFetcher.a) this.L$1;
            tz0 tz0VarInjectRemoteEvents = this.this$0.injectRemoteEvents(aVar.a, aVar.c, this.$remoteMediatorAccessor$inlined);
            PageFetcher pageFetcher = this.this$0;
            PagingData pagingData = new PagingData(tz0VarInjectRemoteEvents, new PageFetcher.PagerUiReceiver(pageFetcher, aVar.a, pageFetcher.retryEvents));
            this.label = 1;
            if (vz0Var.emit(pagingData, this) == ya0Var) {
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

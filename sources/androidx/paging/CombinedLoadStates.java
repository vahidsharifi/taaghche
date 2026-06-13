package androidx.paging;

import defpackage.ah0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.o41;
import defpackage.p12;

/* JADX INFO: loaded from: classes.dex */
public final class CombinedLoadStates {
    private final LoadState append;
    private final LoadStates mediator;
    private final LoadState prepend;
    private final LoadState refresh;
    private final LoadStates source;

    public CombinedLoadStates(LoadState loadState, LoadState loadState2, LoadState loadState3, LoadStates loadStates, LoadStates loadStates2) {
        kb.f(loadState, "refresh");
        kb.f(loadState2, "prepend");
        kb.f(loadState3, "append");
        kb.f(loadStates, "source");
        this.refresh = loadState;
        this.prepend = loadState2;
        this.append = loadState3;
        this.source = loadStates;
        this.mediator = loadStates2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kb.a(CombinedLoadStates.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
        }
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) obj;
        return kb.a(this.refresh, combinedLoadStates.refresh) && kb.a(this.prepend, combinedLoadStates.prepend) && kb.a(this.append, combinedLoadStates.append) && kb.a(this.source, combinedLoadStates.source) && kb.a(this.mediator, combinedLoadStates.mediator);
    }

    public final void forEach$paging_common(o41<? super LoadType, ? super Boolean, ? super LoadState, jq3> o41Var) {
        kb.f(o41Var, "op");
        LoadStates loadStates = this.source;
        LoadType loadType = LoadType.REFRESH;
        LoadState refresh = loadStates.getRefresh();
        Boolean bool = Boolean.FALSE;
        o41Var.invoke(loadType, bool, refresh);
        LoadType loadType2 = LoadType.PREPEND;
        o41Var.invoke(loadType2, bool, loadStates.getPrepend());
        LoadType loadType3 = LoadType.APPEND;
        o41Var.invoke(loadType3, bool, loadStates.getAppend());
        LoadStates loadStates2 = this.mediator;
        if (loadStates2 == null) {
            return;
        }
        LoadState refresh2 = loadStates2.getRefresh();
        Boolean bool2 = Boolean.TRUE;
        o41Var.invoke(loadType, bool2, refresh2);
        o41Var.invoke(loadType2, bool2, loadStates2.getPrepend());
        o41Var.invoke(loadType3, bool2, loadStates2.getAppend());
    }

    public final LoadState getAppend() {
        return this.append;
    }

    public final LoadStates getMediator() {
        return this.mediator;
    }

    public final LoadState getPrepend() {
        return this.prepend;
    }

    public final LoadState getRefresh() {
        return this.refresh;
    }

    public final LoadStates getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = (this.source.hashCode() + ((this.append.hashCode() + ((this.prepend.hashCode() + (this.refresh.hashCode() * 31)) * 31)) * 31)) * 31;
        LoadStates loadStates = this.mediator;
        return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
    }

    public String toString() {
        StringBuilder sbA = p12.a("CombinedLoadStates(refresh=");
        sbA.append(this.refresh);
        sbA.append(", prepend=");
        sbA.append(this.prepend);
        sbA.append(", append=");
        sbA.append(this.append);
        sbA.append(", source=");
        sbA.append(this.source);
        sbA.append(", mediator=");
        sbA.append(this.mediator);
        sbA.append(')');
        return sbA.toString();
    }

    public /* synthetic */ CombinedLoadStates(LoadState loadState, LoadState loadState2, LoadState loadState3, LoadStates loadStates, LoadStates loadStates2, int i, ah0 ah0Var) {
        this(loadState, loadState2, loadState3, loadStates, (i & 16) != 0 ? null : loadStates2);
    }
}

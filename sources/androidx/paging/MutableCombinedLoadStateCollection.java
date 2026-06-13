package androidx.paging;

import androidx.paging.LoadState;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.ia3;
import defpackage.jq3;
import defpackage.kb;
import defpackage.q01;
import defpackage.tz0;
import defpackage.w52;
import defpackage.y31;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MutableCombinedLoadStateCollection {
    private final w52<CombinedLoadStates> _stateFlow;
    private LoadState append;
    private final tz0<CombinedLoadStates> flow;
    private boolean isInitialized;
    private final CopyOnWriteArrayList<y31<CombinedLoadStates, jq3>> listeners = new CopyOnWriteArrayList<>();
    private LoadStates mediator;
    private LoadState prepend;
    private LoadState refresh;
    private LoadStates source;

    public MutableCombinedLoadStateCollection() {
        LoadState.NotLoading.Companion companion = LoadState.NotLoading.Companion;
        this.refresh = companion.getIncomplete$paging_common();
        this.prepend = companion.getIncomplete$paging_common();
        this.append = companion.getIncomplete$paging_common();
        this.source = LoadStates.Companion.getIDLE();
        w52<CombinedLoadStates> w52VarC = ia3.c(null);
        this._stateFlow = w52VarC;
        this.flow = new q01(w52VarC);
    }

    private final LoadState computeHelperState(LoadState loadState, LoadState loadState2, LoadState loadState3, LoadState loadState4) {
        return loadState4 == null ? loadState3 : (!(loadState instanceof LoadState.Loading) || ((loadState2 instanceof LoadState.NotLoading) && (loadState4 instanceof LoadState.NotLoading)) || (loadState4 instanceof LoadState.Error)) ? loadState4 : loadState;
    }

    private final CombinedLoadStates snapshot() {
        if (this.isInitialized) {
            return new CombinedLoadStates(this.refresh, this.prepend, this.append, this.source, this.mediator);
        }
        return null;
    }

    private final void updateHelperStatesAndDispatch() {
        LoadState loadState = this.refresh;
        LoadState refresh = this.source.getRefresh();
        LoadState refresh2 = this.source.getRefresh();
        LoadStates loadStates = this.mediator;
        this.refresh = computeHelperState(loadState, refresh, refresh2, loadStates == null ? null : loadStates.getRefresh());
        LoadState loadState2 = this.prepend;
        LoadState refresh3 = this.source.getRefresh();
        LoadState prepend = this.source.getPrepend();
        LoadStates loadStates2 = this.mediator;
        this.prepend = computeHelperState(loadState2, refresh3, prepend, loadStates2 == null ? null : loadStates2.getPrepend());
        LoadState loadState3 = this.append;
        LoadState refresh4 = this.source.getRefresh();
        LoadState append = this.source.getAppend();
        LoadStates loadStates3 = this.mediator;
        this.append = computeHelperState(loadState3, refresh4, append, loadStates3 != null ? loadStates3.getAppend() : null);
        CombinedLoadStates combinedLoadStatesSnapshot = snapshot();
        if (combinedLoadStatesSnapshot != null) {
            this._stateFlow.setValue(combinedLoadStatesSnapshot);
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((y31) it.next()).invoke(combinedLoadStatesSnapshot);
            }
        }
    }

    public final void addListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.add(y31Var);
        CombinedLoadStates combinedLoadStatesSnapshot = snapshot();
        if (combinedLoadStatesSnapshot == null) {
            return;
        }
        y31Var.invoke(combinedLoadStatesSnapshot);
    }

    public final LoadState get(LoadType loadType, boolean z) {
        kb.f(loadType, "type");
        LoadStates loadStates = z ? this.mediator : this.source;
        if (loadStates == null) {
            return null;
        }
        return loadStates.get$paging_common(loadType);
    }

    public final tz0<CombinedLoadStates> getFlow() {
        return this.flow;
    }

    public final LoadStates getMediator() {
        return this.mediator;
    }

    public final LoadStates getSource() {
        return this.source;
    }

    public final void removeListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.remove(y31Var);
    }

    public final void set(LoadStates loadStates, LoadStates loadStates2) {
        kb.f(loadStates, "sourceLoadStates");
        this.isInitialized = true;
        this.source = loadStates;
        this.mediator = loadStates2;
        updateHelperStatesAndDispatch();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean set(androidx.paging.LoadType r4, boolean r5, androidx.paging.LoadState r6) {
        /*
            r3 = this;
            java.lang.String r0 = "type"
            defpackage.kb.f(r4, r0)
            java.lang.String r0 = "state"
            defpackage.kb.f(r6, r0)
            r0 = 1
            r3.isInitialized = r0
            r1 = 0
            if (r5 == 0) goto L29
            androidx.paging.LoadStates r5 = r3.mediator
            if (r5 != 0) goto L1b
            androidx.paging.LoadStates$Companion r2 = androidx.paging.LoadStates.Companion
            androidx.paging.LoadStates r2 = r2.getIDLE()
            goto L1c
        L1b:
            r2 = r5
        L1c:
            androidx.paging.LoadStates r4 = r2.modifyState$paging_common(r4, r6)
            r3.mediator = r4
            boolean r4 = defpackage.kb.a(r4, r5)
            if (r4 != 0) goto L38
            goto L39
        L29:
            androidx.paging.LoadStates r5 = r3.source
            androidx.paging.LoadStates r4 = r5.modifyState$paging_common(r4, r6)
            r3.source = r4
            boolean r4 = defpackage.kb.a(r4, r5)
            if (r4 != 0) goto L38
            goto L39
        L38:
            r0 = 0
        L39:
            r3.updateHelperStatesAndDispatch()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.MutableCombinedLoadStateCollection.set(androidx.paging.LoadType, boolean, androidx.paging.LoadState):boolean");
    }
}

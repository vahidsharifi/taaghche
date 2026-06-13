package androidx.paging;

import androidx.paging.RemoteMediator;
import defpackage.ue3;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
public interface RemoteMediatorAccessor<Key, Value> extends RemoteMediatorConnection<Key, Value> {
    ue3<LoadStates> getState();

    Object initialize(x90<? super RemoteMediator.InitializeAction> x90Var);
}

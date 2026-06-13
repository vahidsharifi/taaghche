package androidx.paging;

import defpackage.kb;
import defpackage.xa0;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteMediatorAccessorKt {
    public static final <Key, Value> RemoteMediatorAccessor<Key, Value> RemoteMediatorAccessor(xa0 xa0Var, RemoteMediator<Key, Value> remoteMediator) {
        kb.f(xa0Var, "scope");
        kb.f(remoteMediator, "delegate");
        return new RemoteMediatorAccessImpl(xa0Var, remoteMediator);
    }
}

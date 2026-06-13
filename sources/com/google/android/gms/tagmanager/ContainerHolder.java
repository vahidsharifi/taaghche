package com.google.android.gms.tagmanager;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public interface ContainerHolder extends Result, Releasable {

    public interface ContainerAvailableListener {
        void onContainerAvailable(@NonNull ContainerHolder containerHolder, @NonNull String str);
    }

    @NonNull
    Container getContainer();

    void refresh();

    void setContainerAvailableListener(@NonNull ContainerAvailableListener containerAvailableListener);
}

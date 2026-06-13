package com.microsoft.appcenter.persistence;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.gv1;
import defpackage.xh0;
import java.io.Closeable;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Persistence implements Closeable {
    public xh0 a;

    public static class PersistenceException extends Exception {
        public PersistenceException(String str, Throwable th) {
            super(str, th);
        }

        public PersistenceException(String str) {
            super(str);
        }
    }

    public abstract void a(String str);

    @Nullable
    public abstract String b(@NonNull String str, @NonNull Collection<String> collection, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i, @NonNull List<gv1> list);

    public abstract long g(@NonNull gv1 gv1Var, @NonNull String str, @IntRange(from = 1, to = 2) int i);
}

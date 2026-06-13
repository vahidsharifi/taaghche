package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.net.ServerSocket;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0457ii {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ii$a */
    public static class a extends Throwable {
        public a(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    @NonNull
    ServerSocket a(int i);
}

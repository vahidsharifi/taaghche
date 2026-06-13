package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0592o3 {
    @NonNull
    public ResultReceiverC0564n0 a(@NonNull Handler handler, @NonNull C0567n3 c0567n3) {
        return new ResultReceiverC0564n0(handler, c0567n3);
    }

    @NonNull
    public U3 a(@NonNull Context context, @NonNull ResultReceiverC0564n0 resultReceiverC0564n0) {
        return new U3(context, resultReceiverC0564n0);
    }

    @NonNull
    public C0566n2 a(@NonNull U3 u3, @NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        return new C0566n2(u3, context, new C0814x1(context, interfaceExecutorC0786vn), new C0820x7(), new C0322d7());
    }

    @NonNull
    public Li a(@NonNull Context context, @NonNull C0566n2 c0566n2, @NonNull I9 i9, @NonNull Handler handler) {
        return new Li(context, c0566n2, i9, handler);
    }

    @NonNull
    public Gg a(@NonNull C0566n2 c0566n2, @NonNull I9 i9, @NonNull Handler handler) {
        return new Gg(c0566n2, i9, handler);
    }

    @NonNull
    public C0516l2 a(@NonNull Context context, @NonNull U3 u3, @NonNull C0566n2 c0566n2, @NonNull Handler handler, @NonNull Li li) {
        return new C0516l2(context, u3, c0566n2, handler, li);
    }
}

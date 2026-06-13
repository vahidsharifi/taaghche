package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.InterfaceC0468j4;
import com.yandex.metrica.impl.ob.InterfaceC0543m4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0692s4<COMPONENT extends InterfaceC0543m4 & InterfaceC0468j4> implements InterfaceC0419h4<C0667r4> {

    @NonNull
    private final I4<COMPONENT> a;

    public C0692s4(@NonNull I4<COMPONENT> i4) {
        this.a = i4;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0419h4
    public InterfaceC0518l4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3 x3) {
        return new C0667r4(context, c0293c4, x3, new C0792w4(x3.b), this.a, new C0319d4(), Ii.a());
    }
}

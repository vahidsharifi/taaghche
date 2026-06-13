package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0265b2;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public class Ud implements Xd {
    private static final EnumSet<C0265b2.d> c = EnumSet.of(C0265b2.d.OFFLINE);
    private InterfaceC0890zm a = new C0760um();
    private final Context b;

    public Ud(@NonNull Context context) {
        this.b = context;
    }

    @Override // com.yandex.metrica.impl.ob.Xd
    public boolean a() {
        InterfaceC0890zm interfaceC0890zm = this.a;
        Context context = this.b;
        ((C0760um) interfaceC0890zm).getClass();
        return !c.contains(C0265b2.a(context));
    }
}

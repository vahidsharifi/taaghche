package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import com.yandex.metrica.identifiers.impl.b;
import com.yandex.metrica.identifiers.impl.c;

/* JADX INFO: loaded from: classes2.dex */
public final class hz3 extends fp1 implements y31 {
    public static final hz3 a = new hz3();

    public hz3() {
        super(1);
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        kb.f(iBinder, "it");
        int i = b.a;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.android.advid.service.YandexAdvIdInterface");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new xx3(iBinder) : (c) iInterfaceQueryLocalInterface;
    }
}

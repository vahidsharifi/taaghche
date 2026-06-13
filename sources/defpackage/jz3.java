package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import com.yandex.metrica.identifiers.impl.u;

/* JADX INFO: loaded from: classes2.dex */
public final class jz3 extends fp1 implements y31 {
    public static final jz3 a = new jz3();

    public jz3() {
        super(1);
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        kb.f(iBinder, "it");
        int i = u.a;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof lz3)) ? new kz3(iBinder) : (lz3) iInterfaceQueryLocalInterface;
    }
}

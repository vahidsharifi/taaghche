package defpackage;

import android.view.View;
import ir.mservices.mybook.core.MainActivity;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements r80 {
    public static final /* synthetic */ d a = new d();

    public static int a(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static /* synthetic */ Iterator b() {
        try {
            return Arrays.asList(new q5()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void c(MainActivity mainActivity, int i, String str, String str2, View.OnClickListener onClickListener) {
        mainActivity.U(str, mainActivity.getResources().getString(i), str2, onClickListener);
    }

    @Override // defpackage.r80
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        pa.d(th);
        pa.i(th);
    }
}

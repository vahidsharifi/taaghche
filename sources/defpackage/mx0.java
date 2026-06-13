package defpackage;

import androidx.annotation.RestrictTo;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class mx0 {

    public interface a {
        void a(boolean z);
    }

    public static void a(int i, a aVar) {
        tx0.c(new lx0(aVar, i));
    }

    public static boolean b(int i) {
        boolean z;
        StringBuilder sbA = p12.a("FBSDKFeature");
        sbA.append(th.b(i));
        String string = sbA.toString();
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                z = false;
                break;
            default:
                z = true;
                break;
        }
        HashSet<uv1> hashSet = c.a;
        at3.d();
        return tx0.b(string, c.c, z);
    }

    public static boolean c(int i) {
        if (1 == i) {
            return false;
        }
        if (2 == i) {
            return true;
        }
        int iD = th.d(i);
        int iA = (iD & 255) > 0 ? th.a(iD & InputDeviceCompat.SOURCE_ANY) : (65280 & iD) > 0 ? th.a(iD & SupportMenu.CATEGORY_MASK) : (16711680 & iD) > 0 ? th.a(iD & ViewCompat.MEASURED_STATE_MASK) : th.a(0);
        return iA == i ? b(i) : c(iA) && b(i);
    }
}

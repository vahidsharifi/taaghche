package defpackage;

import com.google.android.gms.internal.measurement.zzbl;
import com.google.android.gms.internal.measurement.zzh;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l2 {
    public static Object a(zzbl zzblVar, int i, List list, int i2) {
        zzh.zzh(zzblVar.name(), i, list);
        return list.get(i2);
    }

    public static String b(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static /* synthetic */ void c(Object obj) {
        if (obj != null) {
            obj.toString();
        }
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "EXPLICIT";
        }
        if (i == 2) {
            return "TIMER";
        }
        if (i == 3) {
            return "SESSION_CHANGE";
        }
        if (i == 4) {
            return "PERSISTED_EVENTS";
        }
        if (i == 5) {
            return "EVENT_THRESHOLD";
        }
        if (i == 6) {
            return "EAGER_FLUSHING_EVENT";
        }
        throw null;
    }
}

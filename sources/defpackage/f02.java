package defpackage;

import android.content.Intent;
import android.database.Cursor;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.auth.zzl;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.auth.zzby;
import com.google.android.gms.internal.auth.zze;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yandex.metrica.YandexMetrica;
import defpackage.t03;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class f02 implements t03.a, RemoteCall, do4 {
    public Object a;

    public /* synthetic */ f02(Object obj) {
        this.a = obj;
    }

    public void a(String str, String str2, int i, int i2) {
        ((Stack) this.a).push(new je3(str, str2, i, i2));
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzJ((Location) this.a);
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // t03.a
    public Object apply(Object obj) {
        Map map = (Map) this.a;
        Cursor cursor = (Cursor) obj;
        nq0 nq0Var = t03.e;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new t03.b(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    public void b(String str, Bundle bundle, String str2) {
        try {
            if (((FirebaseAnalytics) this.a) != null) {
                if (str2 == "-1" || (str2 != null && str2.equals("-1"))) {
                    ((FirebaseAnalytics) this.a).setUserId(null);
                } else if (!str2.equals("")) {
                    ((FirebaseAnalytics) this.a).setUserId(str2);
                }
                ((FirebaseAnalytics) this.a).logEvent(str, bundle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(String str, Bundle bundle) {
        try {
            Object obj = this.a;
            if (((FirebaseAnalytics) obj) != null) {
                ((FirebaseAnalytics) obj).logEvent(str, bundle);
            }
            HashMap map = new HashMap();
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    map.put(str2, bundle.get(str2));
                }
            }
            YandexMetrica.reportEvent(str, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.do4
    public /* synthetic */ Object zza(IBinder iBinder) throws GoogleAuthException {
        Bundle bundleZzg = zze.zzb(iBinder).zzg((String) this.a);
        zzl.d(bundleZzg);
        String string = bundleZzg.getString("Error");
        Intent intent = (Intent) bundleZzg.getParcelable("userRecoveryIntent");
        zzby zzbyVarZza = zzby.zza(string);
        if (zzby.SUCCESS.equals(zzbyVarZza)) {
            return Boolean.TRUE;
        }
        if (!zzby.zzb(zzbyVarZza)) {
            throw new GoogleAuthException(string);
        }
        Logger logger = zzl.b;
        String strValueOf = String.valueOf(zzbyVarZza);
        logger.w("GoogleAuthUtil", h0.a(new StringBuilder(strValueOf.length() + 31), "isUserRecoverableError status: ", strValueOf));
        throw new UserRecoverableAuthException(string, intent);
    }
}

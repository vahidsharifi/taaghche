package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.zzl;
import com.google.android.gms.internal.auth.zze;
import com.google.android.gms.internal.measurement.zzo;
import com.google.android.gms.measurement.internal.zzfj;
import com.google.gson.JsonIOException;
import defpackage.qx2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fk4 implements do4, zzo, da0 {
    public final Object a;
    public final Object b;

    public /* synthetic */ fk4(zzfj zzfjVar, String str) {
        this.b = zzfjVar;
        this.a = str;
    }

    public /* synthetic */ fk4(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.da0
    public final Object convert(Object obj) {
        qx2 qx2Var = (qx2) obj;
        y71 y71Var = (y71) this.a;
        qx2.a aVar = qx2Var.a;
        if (aVar == null) {
            js jsVarG = qx2Var.g();
            g22 g22VarB = qx2Var.b();
            aVar = new qx2.a(jsVarG, g22VarB != null ? g22VarB.a(ps3.i) : ps3.i);
            qx2Var.a = aVar;
        }
        y71Var.getClass();
        ln1 ln1Var = new ln1(aVar);
        ln1Var.b = y71Var.k;
        try {
            Object objA = ((hp3) this.b).a(ln1Var);
            if (ln1Var.i0() == 10) {
                return objA;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            qx2Var.close();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map<String, String> map = ((zzfj) this.b).d.get((String) this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return map.get(str);
    }

    @Override // defpackage.do4
    public final /* synthetic */ Object zza(IBinder iBinder) throws GoogleAuthException {
        Bundle bundleZzd = zze.zzb(iBinder).zzd((String) this.a, (Bundle) this.b);
        zzl.d(bundleZzd);
        String string = bundleZzd.getString("Error");
        if (bundleZzd.getBoolean("booleanResult")) {
            return null;
        }
        throw new GoogleAuthException(string);
    }
}

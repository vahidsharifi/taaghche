package defpackage;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.internal.zzei;
import com.google.android.gms.measurement.internal.zzev;

/* JADX INFO: loaded from: classes2.dex */
public final class ue4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ zzei f;

    public ue4(zzei zzeiVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f = zzeiVar;
        this.a = i;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cg4 cg4VarZzm = this.f.a.zzm();
        if (!cg4VarZzm.d()) {
            Log.println(6, this.f.zzq(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        zzei zzeiVar = this.f;
        if (zzeiVar.c == 0) {
            if (zzeiVar.a.zzf().zzy()) {
                zzei zzeiVar2 = this.f;
                zzeiVar2.a.zzaw();
                zzeiVar2.c = 'C';
            } else {
                zzei zzeiVar3 = this.f;
                zzeiVar3.a.zzaw();
                zzeiVar3.c = 'c';
            }
        }
        zzei zzeiVar4 = this.f;
        if (zzeiVar4.d < 0) {
            zzeiVar4.a.zzf().zzh();
            zzeiVar4.d = 42097L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.a);
        zzei zzeiVar5 = this.f;
        char c = zzeiVar5.c;
        long j = zzeiVar5.d;
        String strF = zzei.f(true, this.b, this.c, this.d, this.e);
        StringBuilder sb = new StringBuilder(String.valueOf(strF).length() + 24);
        sb.append(ExifInterface.GPS_MEASUREMENT_2D);
        sb.append(cCharAt);
        sb.append(c);
        sb.append(j);
        sb.append(":");
        sb.append(strF);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = this.b.substring(0, 1024);
        }
        zzev zzevVar = cg4VarZzm.d;
        if (zzevVar != null) {
            zzevVar.zzb(string, 1L);
        }
    }
}

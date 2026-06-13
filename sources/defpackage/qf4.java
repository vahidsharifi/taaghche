package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzeo;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public final class qf4 implements Runnable {
    public final URL a;
    public final byte[] b;
    public final if4 c;
    public final String d;
    public final Map<String, String> e;
    public final /* synthetic */ zzeo f;

    public qf4(zzeo zzeoVar, String str, URL url, byte[] bArr, Map<String, String> map, if4 if4Var) {
        this.f = zzeoVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(if4Var);
        this.a = url;
        this.b = bArr;
        this.c = if4Var;
        this.d = str;
        this.e = map;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00cd: MOVE (r8 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:38:0x00cc */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf4.run():void");
    }
}

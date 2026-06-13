package defpackage;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzg;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xs4 implements Continuation, a84, if4 {
    public final Object a;
    public final Object b;

    public /* synthetic */ xs4(zzkn zzknVar, String str) {
        this.b = zzknVar;
        this.a = str;
    }

    public /* synthetic */ xs4(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.a84
    public final zzg a(zzap zzapVar) {
        zzg zzgVarZza = ((zzg) this.a).zza();
        zzgVarZza.zzf((String) this.b, zzapVar);
        return zzgVarZza;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0151 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:4:0x0011, B:5:0x0013, B:46:0x0129, B:51:0x0160, B:50:0x0151, B:11:0x002a, B:33:0x00c8, B:35:0x00dd, B:37:0x00e3, B:39:0x00ee, B:38:0x00e7, B:43:0x00f5, B:44:0x00fd, B:45:0x00fe), top: B:58:0x0011, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<java.lang.Long>] */
    @Override // defpackage.if4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r9, int r10, java.lang.Throwable r11, byte[] r12, java.util.Map r13) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs4.b(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Rpc rpc = (Rpc) this.a;
        Bundle bundle = (Bundle) this.b;
        rpc.getClass();
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return !(bundle2 != null && bundle2.containsKey("google.messenger")) ? task : rpc.b(bundle).onSuccessTask(cu4.a, b50.m0);
    }
}

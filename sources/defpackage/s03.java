package defpackage;

import android.app.PendingIntent;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.t03;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s03 implements t03.a, RemoteCall {
    public final Object a;
    public final Object b;

    public /* synthetic */ s03(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzv((GeofencingRequest) this.a, (PendingIntent) this.b, new s64((TaskCompletionSource) obj2));
    }

    @Override // t03.a
    public final Object apply(Object obj) {
        t03 t03Var = (t03) this.a;
        mo3 mo3Var = (mo3) this.b;
        nq0 nq0Var = t03.e;
        Long lG = t03Var.g((SQLiteDatabase) obj, mo3Var);
        return lG == null ? Boolean.FALSE : (Boolean) t03.E(t03Var.b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lG.toString()}), fp0.a);
    }
}

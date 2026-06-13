package defpackage;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzhi;
import com.google.android.gms.internal.measurement.zzhz;
import com.google.android.gms.internal.measurement.zzib;

/* JADX INFO: loaded from: classes2.dex */
public final class qj4 extends bl4 {
    public final Context a;
    public final zzib<zzhz<zzhi>> b;

    public qj4(Context context, zzib<zzhz<zzhi>> zzibVar) {
        this.a = context;
        this.b = zzibVar;
    }

    @Override // defpackage.bl4
    public final Context a() {
        return this.a;
    }

    @Override // defpackage.bl4
    public final zzib<zzhz<zzhi>> b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        zzib<zzhz<zzhi>> zzibVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bl4) {
            bl4 bl4Var = (bl4) obj;
            if (this.a.equals(bl4Var.a()) && ((zzibVar = this.b) != null ? zzibVar.equals(bl4Var.b()) : bl4Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        zzib<zzhz<zzhi>> zzibVar = this.b;
        return iHashCode ^ (zzibVar == null ? 0 : zzibVar.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 46 + strValueOf2.length());
        i0.d(sb, "FlagsContext{context=", strValueOf, ", hermeticFileOverrides=", strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}

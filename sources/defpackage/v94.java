package defpackage;

import android.content.Context;
import com.google.android.gms.internal.auth.zzco;
import com.google.android.gms.internal.auth.zzde;
import com.google.android.gms.internal.auth.zzdg;

/* JADX INFO: loaded from: classes2.dex */
public final class v94 extends hb4 {
    public final Context a;
    public final zzdg<zzde<zzco>> b;

    public v94(Context context, zzdg<zzde<zzco>> zzdgVar) {
        this.a = context;
        this.b = zzdgVar;
    }

    @Override // defpackage.hb4
    public final Context a() {
        return this.a;
    }

    @Override // defpackage.hb4
    public final zzdg<zzde<zzco>> b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        zzdg<zzde<zzco>> zzdgVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof hb4) {
            hb4 hb4Var = (hb4) obj;
            if (this.a.equals(hb4Var.a()) && ((zzdgVar = this.b) != null ? zzdgVar.equals(hb4Var.b()) : hb4Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        zzdg<zzde<zzco>> zzdgVar = this.b;
        return iHashCode ^ (zzdgVar == null ? 0 : zzdgVar.hashCode());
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

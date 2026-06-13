package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.view.animation.DecelerateInterpolator;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import defpackage.q6;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b7 implements q6.e, s80, LibraryVersionComponent.VersionExtractor {
    public static final /* synthetic */ b7 a = new b7();
    public static final /* synthetic */ b7 b = new b7();

    public static String a(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static void b(int i, HashMap map, String str, int i2, String str2, int i3, String str3, int i4, String str4) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
        map.put(str3, Integer.valueOf(i3));
        map.put(str4, Integer.valueOf(i4));
    }

    public static void c(zzfs zzfsVar, String str) {
        zzfsVar.zzay().zzk().zza(str);
    }

    public static /* synthetic */ String d(int i) {
        return i == 1 ? "BEGIN_ARRAY" : i == 2 ? "END_ARRAY" : i == 3 ? "BEGIN_OBJECT" : i == 4 ? "END_OBJECT" : i == 5 ? "NAME" : i == 6 ? "STRING" : i == 7 ? "NUMBER" : i == 8 ? "BOOLEAN" : i == 9 ? "NULL" : i == 10 ? "END_DOCUMENT" : "null";
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$2((Context) obj);
    }

    @Override // q6.e
    public Animator getAnimator() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new DecelerateInterpolator());
        vt3Var.b = new i6(vt3Var);
        vt3Var.addUpdateListener(new m6(vt3Var, 0));
        return vt3Var;
    }
}

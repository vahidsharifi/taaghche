package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzku;
import com.google.android.gms.measurement.internal.zzp;
import com.google.firebase.messaging.Constants;
import io.adtrace.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final class al4 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Parcelable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public al4(zzjj zzjjVar, zzp zzpVar, boolean z, zzab zzabVar, zzab zzabVar2) {
        this.f = zzjjVar;
        this.c = zzpVar;
        this.b = z;
        this.d = zzabVar;
        this.e = zzabVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleR;
        Bundle bundleR2;
        switch (this.a) {
            case 0:
                cl4 cl4Var = (cl4) this.f;
                boolean z = this.b;
                Uri uri = (Uri) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                cl4Var.a.zzg();
                try {
                    zzku zzkuVarZzv = cl4Var.a.a.zzv();
                    if (TextUtils.isEmpty(str2)) {
                        bundleR = null;
                    } else if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium")) {
                        bundleR = zzkuVarZzv.R(Uri.parse(str2.length() != 0 ? "https://google.com/search?".concat(str2) : new String("https://google.com/search?")));
                        if (bundleR != null) {
                            bundleR.putString("_cis", Constants.REFERRER);
                        }
                    } else {
                        zzkuVarZzv.a.zzay().zzc().zza("Activity created with data 'referrer' without required params");
                        bundleR = null;
                    }
                    if (z && (bundleR2 = cl4Var.a.a.zzv().R(uri)) != null) {
                        bundleR2.putString("_cis", "intent");
                        if (!bundleR2.containsKey("gclid") && bundleR != null && bundleR.containsKey("gclid")) {
                            bundleR2.putString("_cer", String.format("gclid=%s", bundleR.getString("gclid")));
                        }
                        cl4Var.a.c(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleR2);
                        cl4Var.a.n.a(str, bundleR2);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        cl4Var.a.a.zzay().zzc().zzb("Activity created with referrer", str2);
                        if (cl4Var.a.a.zzf().zzs(null, zzdw.zzaa)) {
                            if (bundleR != null) {
                                cl4Var.a.c(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleR);
                                cl4Var.a.n.a(str, bundleR);
                            } else {
                                cl4Var.a.a.zzay().zzc().zzb("Referrer does not contain valid parameters", str2);
                            }
                            cl4Var.a.zzV(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true);
                        } else if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                            cl4Var.a.a.zzay().zzc().zza("Activity created with data 'referrer' without required params");
                        } else if (!TextUtils.isEmpty(str2)) {
                            cl4Var.a.zzV(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", str2, true);
                        }
                    }
                } catch (RuntimeException e) {
                    cl4Var.a.a.zzay().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
                }
                break;
            default:
                zzjj zzjjVar = (zzjj) this.f;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar != null) {
                    Preconditions.checkNotNull((zzp) this.c);
                    ((zzjj) this.f).c(zzdzVar, this.b ? null : (zzab) this.d, (zzp) this.c);
                    ((zzjj) this.f).i();
                } else {
                    s6.e(zzjjVar.a, "Discarding data. Failed to send conditional user property to service");
                }
                break;
        }
    }

    public al4(cl4 cl4Var, boolean z, Uri uri, String str, String str2) {
        this.f = cl4Var;
        this.b = z;
        this.c = uri;
        this.d = str;
        this.e = str2;
    }
}

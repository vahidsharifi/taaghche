package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzr;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class uz3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uz3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zaaw zaawVar = (zaaw) this.b;
                zaawVar.d.cancelAvailabilityErrorNotifications(zaawVar.c);
                break;
            default:
                zzr zzrVar = ((zzhv) this.b).n;
                zzrVar.a.zzaz().zzg();
                if (zzrVar.b()) {
                    if (zzrVar.c()) {
                        zzrVar.a.zzm().t.zzb(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        zzrVar.a.zzq().c(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmpx", bundle);
                    } else {
                        String strZza = zzrVar.a.zzm().t.zza();
                        if (TextUtils.isEmpty(strZza)) {
                            zzrVar.a.zzay().zzh().zza("Cache still valid but referrer not found");
                        } else {
                            long jZza = ((zzrVar.a.zzm().u.zza() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strZza);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jZza);
                            Object obj = pair.first;
                            zzrVar.a.zzq().c(obj == null ? SettingsJsonConstants.APP_KEY : (String) obj, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                        }
                        zzrVar.a.zzm().t.zzb(null);
                    }
                    zzrVar.a.zzm().u.zzb(0L);
                    break;
                }
                break;
        }
    }
}

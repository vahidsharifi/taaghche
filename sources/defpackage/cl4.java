package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjy;
import io.adtrace.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
@MainThread
public final class cl4 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ zzhv a;

    public /* synthetic */ cl4(zzhv zzhvVar) {
        this.a = zzhvVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zzfs zzfsVar;
        Uri data;
        try {
            try {
                this.a.a.zzay().zzj().zza("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    zzfsVar = this.a.a;
                } else {
                    this.a.a.zzv();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    boolean z = true;
                    String str = true != ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? TtmlNode.TEXT_EMPHASIS_AUTO : "gs";
                    String queryParameter = data.getQueryParameter(Constants.REFERRER);
                    if (bundle != null) {
                        z = false;
                    }
                    this.a.a.zzaz().zzp(new al4(this, z, data, str, queryParameter));
                    zzfsVar = this.a.a;
                }
            } catch (RuntimeException e) {
                this.a.a.zzay().zzd().zzb("Throwable caught in onActivityCreated", e);
                zzfsVar = this.a.a;
            }
            zzfsVar.zzs().zzr(activity, bundle);
        } catch (Throwable th) {
            this.a.a.zzs().zzr(activity, bundle);
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.a.a.zzs().zzs(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) {
        this.a.a.zzs().zzt(activity);
        zzjy zzjyVarZzu = this.a.a.zzu();
        zzjyVarZzu.a.zzaz().zzp(new on4(zzjyVarZzu, zzjyVarZzu.a.zzav().elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) {
        zzjy zzjyVarZzu = this.a.a.zzu();
        zzjyVarZzu.a.zzaz().zzp(new mn4(zzjyVarZzu, zzjyVarZzu.a.zzav().elapsedRealtime()));
        this.a.a.zzs().zzu(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.a.a.zzs().zzv(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}

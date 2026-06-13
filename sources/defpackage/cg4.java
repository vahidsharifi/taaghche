package defpackage;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzer;
import com.google.android.gms.measurement.internal.zzes;
import com.google.android.gms.measurement.internal.zzet;
import com.google.android.gms.measurement.internal.zzev;
import com.google.android.gms.measurement.internal.zzew;
import com.google.android.gms.measurement.internal.zzfs;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class cg4 extends fj4 {

    @VisibleForTesting
    public static final Pair<String, Long> w = new Pair<>("", 0L);
    public SharedPreferences c;
    public zzev d;
    public final zzet e;
    public final zzew f;
    public String g;
    public boolean h;
    public long i;
    public final zzet j;
    public final zzer k;
    public final zzew l;
    public final zzer m;
    public final zzet n;
    public boolean o;
    public final zzer p;
    public final zzer q;
    public final zzet r;
    public final zzew s;
    public final zzew t;
    public final zzet u;
    public final zzes v;

    public cg4(zzfs zzfsVar) {
        super(zzfsVar);
        this.j = new zzet(this, "session_timeout", 1800000L);
        this.k = new zzer(this, "start_new_session", true);
        this.n = new zzet(this, "last_pause_time", 0L);
        this.l = new zzew(this, "non_personalized_ads", null);
        this.m = new zzer(this, "allow_remote_dynamite", false);
        this.e = new zzet(this, "first_open_time", 0L);
        new zzet(this, "app_install_time", 0L);
        this.f = new zzew(this, "app_instance_id", null);
        this.p = new zzer(this, "app_backgrounded", false);
        this.q = new zzer(this, "deep_link_retrieval_complete", false);
        this.r = new zzet(this, "deep_link_retrieval_attempts", 0L);
        this.s = new zzew(this, "firebase_feature_rollouts", null);
        this.t = new zzew(this, "deferred_attribution_cache", null);
        this.u = new zzet(this, "deferred_attribution_cache_timestamp", 0L);
        this.v = new zzes(this, "default_event_parameters", null);
    }

    @Override // defpackage.fj4
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    @WorkerThread
    public final void a() {
        SharedPreferences sharedPreferences = this.a.zzau().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.o = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.a.zzf();
        this.d = new zzev(this, Math.max(0L, zzdw.zzb.zza(null).longValue()));
    }

    @Override // defpackage.fj4
    public final boolean b() {
        return true;
    }

    @VisibleForTesting
    @WorkerThread
    public final SharedPreferences e() {
        zzg();
        c();
        Preconditions.checkNotNull(this.c);
        return this.c;
    }

    @WorkerThread
    public final zzag f() {
        zzg();
        return zzag.zzb(e().getString("consent_settings", "G1"));
    }

    @WorkerThread
    public final Boolean g() {
        zzg();
        if (e().contains("measurement_enabled")) {
            return Boolean.valueOf(e().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @WorkerThread
    public final void h(Boolean bool) {
        zzg();
        SharedPreferences.Editor editorEdit = e().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    @WorkerThread
    public final void i(boolean z) {
        zzg();
        this.a.zzay().zzj().zzb("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = e().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean j(long j) {
        return j - this.j.zza() > this.n.zza();
    }

    @WorkerThread
    public final boolean k(int i) {
        return zzag.zzl(i, e().getInt("consent_source", 100));
    }
}

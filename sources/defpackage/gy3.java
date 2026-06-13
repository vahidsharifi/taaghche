package defpackage;

import android.app.job.JobParameters;
import com.yandex.metrica.ConfigurationJobService;
import com.yandex.metrica.impl.ob.O6;

/* JADX INFO: loaded from: classes2.dex */
public final class gy3 implements O6 {
    public final /* synthetic */ JobParameters a;
    public final /* synthetic */ ConfigurationJobService b;

    public gy3(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        this.b = configurationJobService;
        this.a = jobParameters;
    }

    @Override // com.yandex.metrica.impl.ob.O6
    public final void a() {
        try {
            this.b.jobFinished(this.a, false);
        } catch (Throwable unused) {
        }
    }
}

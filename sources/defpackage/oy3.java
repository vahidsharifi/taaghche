package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import com.yandex.metrica.ConfigurationJobService;
import com.yandex.metrica.impl.ob.C0761un;
import com.yandex.metrica.impl.ob.O6;

/* JADX INFO: loaded from: classes2.dex */
public final class oy3 implements O6 {
    public final /* synthetic */ JobParameters a;
    public final /* synthetic */ JobWorkItem b;
    public final /* synthetic */ ConfigurationJobService c;

    public oy3(ConfigurationJobService configurationJobService, JobParameters jobParameters, JobWorkItem jobWorkItem) {
        this.c = configurationJobService;
        this.a = jobParameters;
        this.b = jobWorkItem;
    }

    @Override // com.yandex.metrica.impl.ob.O6
    public final void a() {
        try {
            this.a.completeWork(this.b);
            ConfigurationJobService configurationJobService = this.c;
            JobParameters jobParameters = this.a;
            ((C0761un) configurationJobService.a.a()).execute(new r54(configurationJobService, jobParameters, 3));
        } catch (Throwable unused) {
        }
    }
}

package defpackage;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class o4 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ p4 b;

    public o4(p4 p4Var, Context context) {
        this.b = p4Var;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            p4.c = AdvertisingIdClient.getAdvertisingIdInfo(this.a).getId();
            String str = this.b.a;
            String str2 = p4.c;
            if (str2 == null) {
                ((eo1) this.b.b).a();
            } else {
                ((eo1) this.b.b).b(str2);
            }
        } catch (GooglePlayServicesNotAvailableException unused) {
            ((eo1) this.b.b).a();
        } catch (GooglePlayServicesRepairableException e) {
            e.printStackTrace();
            ((eo1) this.b.b).a();
        } catch (IOException unused2) {
            ((eo1) this.b.b).a();
        } catch (Exception unused3) {
            ((eo1) this.b.b).a();
        }
    }
}

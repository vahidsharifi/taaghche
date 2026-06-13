package com.yandex.metrica.impl.ob;

import android.content.Context;
import defpackage.at2;
import defpackage.b02;
import defpackage.c40;
import defpackage.p12;
import defpackage.qe2;
import defpackage.t81;
import defpackage.ug1;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0846y8 implements N8 {
    private final Context a;
    private final String b;
    private final L0 c;

    public C0846y8(Context context, String str, L0 l0) {
        this.a = context;
        this.b = str;
        this.c = l0;
    }

    @Override // com.yandex.metrica.impl.ob.N8
    public void a(String str) {
        try {
            File fileA = this.c.a(this.a, this.b);
            if (fileA != null) {
                t81.u(fileA, str);
            }
        } catch (FileNotFoundException unused) {
            ((Qh) Rh.a()).reportEvent("vital_data_provider_write_file_not_found", ug1.c(new qe2("fileName", this.b)));
        } catch (Throwable th) {
            ((Qh) Rh.a()).reportEvent("vital_data_provider_write_exception", b02.m(new qe2("fileName", this.b), new qe2("exception", ((c40) at2.a(th.getClass())).b())));
            W0 w0A = Rh.a();
            StringBuilder sbA = p12.a("Error during writing file with name ");
            sbA.append(this.b);
            ((Qh) w0A).reportError(sbA.toString(), th);
        }
    }

    @Override // com.yandex.metrica.impl.ob.N8
    public String c() {
        try {
            File fileA = this.c.a(this.a, this.b);
            if (fileA != null) {
                return t81.r(fileA);
            }
        } catch (FileNotFoundException unused) {
            ((Qh) Rh.a()).reportEvent("vital_data_provider_read_file_not_found", ug1.c(new qe2("fileName", this.b)));
        } catch (Throwable th) {
            ((Qh) Rh.a()).reportEvent("vital_data_provider_read_exception", b02.m(new qe2("fileName", this.b), new qe2("exception", ((c40) at2.a(th.getClass())).b())));
            W0 w0A = Rh.a();
            StringBuilder sbA = p12.a("Error during reading file with name ");
            sbA.append(this.b);
            ((Qh) w0A).reportError(sbA.toString(), th);
        }
        return null;
    }
}

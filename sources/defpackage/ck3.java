package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import androidx.core.content.FileProvider;
import defpackage.wm;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ck3 implements wm.a {
    public final /* synthetic */ dk3 a;

    public class a extends n62 {
        public a() {
        }

        @Override // defpackage.n62
        public final void b() {
            ck3.this.a.j.Y();
            d.c(ck3.this.a.j, R.string.server_error, null, null, null);
        }

        @Override // defpackage.n62
        public final void c(Bitmap bitmap) {
            dk3 dk3Var = ck3.this.a;
            int i = dk3.s;
            dk3Var.getClass();
            Intent intent = new Intent("android.intent.action.SEND");
            try {
                File fileL = my0.l(dk3Var.j, dk3Var.k);
                try {
                    fileL.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    try {
                        MainActivity mainActivity = dk3Var.j;
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(mainActivity, mainActivity.getString(R.string.file_provider_authority), fileL));
                        intent.addFlags(1);
                        intent.setType("image/*");
                        intent.putExtra("android.intent.extra.SUBJECT", dk3Var.k.getTitle());
                        intent.putExtra("android.intent.extra.TEXT", dk3Var.k.getShareText());
                        MainActivity mainActivity2 = dk3Var.j;
                        mainActivity2.startActivity(Intent.createChooser(intent, mainActivity2.getResources().getString(R.string.share)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (StorageNotFoundException e3) {
                dk3Var.j.U(null, e3.a, null, null);
            }
            ck3.this.a.j.Y();
        }
    }

    public ck3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // wm.a
    public final void o() {
        this.a.j.Y();
        d.c(this.a.j, R.string.server_error, null, null, null);
    }

    @Override // wm.a
    public final void p(fo foVar) {
        a aVar = new a();
        ew2 ew2VarH = qk2.f(this.a.j).b().h();
        ew2VarH.K = ma0.f(foVar.book.getShareUri(), 800, 800);
        ew2VarH.M = true;
        ew2VarH.z(aVar);
    }
}

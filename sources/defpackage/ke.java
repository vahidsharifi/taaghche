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
public final class ke implements wm.a {
    public final /* synthetic */ je a;

    public class a extends n62 {
        public a() {
        }

        @Override // defpackage.n62
        public final void b() {
            ke.this.a.i.Y();
            d.c(ke.this.a.i, R.string.server_error, null, null, null);
        }

        @Override // defpackage.n62
        public final void c(Bitmap bitmap) {
            je jeVar = ke.this.a;
            int i = je.r;
            jeVar.getClass();
            Intent intent = new Intent("android.intent.action.SEND");
            try {
                File fileL = my0.l(jeVar.i, jeVar.j);
                try {
                    fileL.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    try {
                        MainActivity mainActivity = jeVar.i;
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(mainActivity, mainActivity.getString(R.string.file_provider_authority), fileL));
                        intent.addFlags(1);
                        intent.setType("image/*");
                        intent.putExtra("android.intent.extra.SUBJECT", jeVar.j.getTitle());
                        intent.putExtra("android.intent.extra.TEXT", jeVar.j.getShareText());
                        MainActivity mainActivity2 = jeVar.i;
                        mainActivity2.startActivity(Intent.createChooser(intent, mainActivity2.getResources().getString(R.string.share)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (StorageNotFoundException e3) {
                jeVar.i.U(null, e3.a, null, null);
            }
            ke.this.a.i.Y();
        }
    }

    public ke(je jeVar) {
        this.a = jeVar;
    }

    @Override // wm.a
    public final void o() {
        this.a.i.Y();
        d.c(this.a.i, R.string.server_error, null, null, null);
    }

    @Override // wm.a
    public final void p(fo foVar) {
        a aVar = new a();
        ew2 ew2VarH = qk2.f(this.a.i).b().h();
        ew2VarH.K = ma0.f(foVar.book.getShareUri(), 800, 800);
        ew2VarH.M = true;
        ew2VarH.z(aVar);
    }
}

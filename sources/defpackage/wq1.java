package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import androidx.core.content.FileProvider;
import androidx.webkit.internal.AssetHelper;
import defpackage.wm;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class wq1 implements wm.a {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ xq1 b;

    public wq1(xq1 xq1Var, Bitmap bitmap) {
        this.b = xq1Var;
        this.a = bitmap;
    }

    @Override // wm.a
    public final void o() {
    }

    @Override // wm.a
    public final void p(fo foVar) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (this.a != null) {
            try {
                xq1 xq1Var = this.b;
                File fileL = my0.l(xq1Var.J, xq1Var.B);
                try {
                    fileL.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                    this.a.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    try {
                        MainActivity mainActivity = this.b.J;
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(mainActivity, mainActivity.getString(R.string.file_provider_authority), fileL));
                        intent.addFlags(1);
                        intent.setType("image/*");
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return;
                }
            } catch (StorageNotFoundException e3) {
                this.b.J.U(null, e3.a, null, null);
                return;
            }
        } else {
            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        }
        intent.putExtra("android.intent.extra.SUBJECT", foVar.book.getTitle());
        intent.putExtra("android.intent.extra.TEXT", foVar.book.getShareText());
        MainActivity mainActivity2 = this.b.J;
        mainActivity2.startActivity(Intent.createChooser(intent, mainActivity2.getResources().getString(R.string.share)));
        this.b.J.Y();
    }
}

package defpackage;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.bz0;
import defpackage.um;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class su1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ su1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.a) {
            case 0:
                LocationManagerCompat.l lVar = (LocationManagerCompat.l) this.b;
                String str = (String) this.c;
                LocationManagerCompat.k kVar = lVar.a;
                if (kVar == null) {
                    return;
                }
                kVar.b.onProviderDisabled(str);
                return;
            case 1:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmKeysRestored$3((DrmSessionEventListener) this.c);
                return;
            case 2:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$videoCodecError$9((Exception) this.c);
                return;
            case 3:
                bz0.a aVar = (bz0.a) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                aVar.getClass();
                try {
                    bz0 bz0Var = aVar.d;
                    int i = bz0.A0;
                    FileOutputStream fileOutputStream = null;
                    File fileCreateTempFile = File.createTempFile("logo", ".jpg", ((MainActivity) bz0Var.h).getExternalFilesDir(null));
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile.getAbsolutePath());
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                            try {
                                fileOutputStream2.close();
                                break;
                            } catch (IOException e) {
                                pa.d(e);
                                pa.i(e);
                                e.printStackTrace();
                            }
                            bz0 bz0Var2 = aVar.d;
                            if (bz0Var2.u0) {
                                g60 g60Var = bz0Var2.c;
                                String absolutePath = fileCreateTempFile.getAbsolutePath();
                                synchronized (g60Var) {
                                    g60Var.a.edit().putString("PREFS_IMAGE_URL_DARK", absolutePath).apply();
                                }
                                return;
                            }
                            g60 g60Var2 = bz0Var2.c;
                            String absolutePath2 = fileCreateTempFile.getAbsolutePath();
                            synchronized (g60Var2) {
                                g60Var2.a.edit().putString("PREFS_IMAGE_URL", absolutePath2).apply();
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    pa.d(e2);
                                    pa.i(e2);
                                    e2.printStackTrace();
                                }
                                break;
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return;
                }
                e3.printStackTrace();
                return;
            case 4:
                um umVar = (um) this.b;
                um.d dVar = (um.d) this.c;
                umVar.getClass();
                if (dVar.e.size() == 0) {
                    umVar.d.remove(dVar);
                    umVar.notifyDataSetChanged();
                    return;
                }
                return;
            case 5:
                xs2 xs2Var = (xs2) this.b;
                SearchQuickLinksView searchQuickLinksView = (SearchQuickLinksView) this.c;
                kb.f(xs2Var, "$slideIn");
                kb.f(searchQuickLinksView, "this$0");
                if (xs2Var.a) {
                    return;
                }
                xs2Var.a = true;
                SearchQuickLinksView.b bVar = searchQuickLinksView.f;
                if (bVar != null) {
                    hy hyVar = searchQuickLinksView.c;
                    kb.c(hyVar);
                    bVar.a(false, hyVar);
                    return;
                }
                return;
            case 6:
                r42 r42Var = (r42) this.b;
                Dialog dialog = (Dialog) this.c;
                int i2 = r42.c;
                r42Var.getClass();
                FrameLayout frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet);
                BottomSheetBehavior.g(frameLayout).m(3);
                BottomSheetBehavior bottomSheetBehaviorG = BottomSheetBehavior.g(frameLayout);
                q42 q42Var = new q42(r42Var);
                bottomSheetBehaviorG.Q.clear();
                bottomSheetBehaviorG.Q.add(q42Var);
                return;
            default:
                wt2 wt2Var = (wt2) this.b;
                String str2 = (String) this.c;
                kb.f(wt2Var, "this$0");
                kb.f(str2, "$websiteSession");
                wt2Var.a.login(str2);
                return;
        }
    }
}

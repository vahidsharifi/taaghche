package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.C;
import io.realm.l;
import ir.mservices.mybook.R;
import java.text.DecimalFormat;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ca2 implements nm0, xb2 {
    public Context a;
    public Resources b;
    public NotificationManager c;
    public NotificationCompat.Builder d;
    public long e = 0;
    public oi3 f;
    public rm0 g;

    public ca2(Context context, rm0 rm0Var, oi3 oi3Var) {
        this.a = context;
        this.b = context.getResources();
        this.c = (NotificationManager) context.getSystemService("notification");
        this.f = oi3Var;
        this.g = rm0Var;
    }

    public static String a(long j) {
        String string;
        if (j < 1024) {
            string = String.format("%d", Long.valueOf(j)) + " B";
        } else if (j < 1048576) {
            StringBuilder sb = new StringBuilder();
            DecimalFormat decimalFormat = new DecimalFormat("#.0");
            double d = j;
            Double.isNaN(d);
            sb.append(String.format("%s", decimalFormat.format(d / 1024.0d)));
            sb.append(" Kb");
            string = sb.toString();
        } else if (j < 1073741824) {
            StringBuilder sb2 = new StringBuilder();
            DecimalFormat decimalFormat2 = new DecimalFormat("#.0");
            double d2 = j;
            Double.isNaN(d2);
            sb2.append(String.format("%s", decimalFormat2.format(d2 / 1048576.0d)));
            sb2.append(" Mb");
            string = sb2.toString();
        } else if (j < 0) {
            StringBuilder sb3 = new StringBuilder();
            DecimalFormat decimalFormat3 = new DecimalFormat("#.0");
            double d3 = j;
            Double.isNaN(d3);
            sb3.append(String.format("%s", decimalFormat3.format(d3 / 1.073741824E9d)));
            sb3.append(" Gb");
            string = sb3.toString();
        } else if (j < 0) {
            StringBuilder sb4 = new StringBuilder();
            DecimalFormat decimalFormat4 = new DecimalFormat("#.0");
            double d4 = j;
            Double.isNaN(d4);
            sb4.append(String.format("%s", decimalFormat4.format(d4 / 1.099511627776E12d)));
            sb4.append(" Tb");
            string = sb4.toString();
        } else {
            StringBuilder sb5 = new StringBuilder();
            DecimalFormat decimalFormat5 = new DecimalFormat("#.0");
            double d5 = j;
            Double.isNaN(d5);
            sb5.append(String.format("%s", decimalFormat5.format(d5 / 1.125899906842624E15d)));
            sb5.append(" Pb");
            string = sb5.toString();
        }
        return string.startsWith("-1") ? "0 B" : string;
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
        jp jpVar;
        if (this.e + C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS > System.currentTimeMillis()) {
            return;
        }
        this.e = System.currentTimeMillis();
        rm0 rm0Var = this.g;
        if (rm0Var.n(rm0Var.f(((xm0) wm0Var).a))) {
            xm0 xm0Var = (xm0) wm0Var;
            this.c.notify(-1, f(Math.round((xm0Var.i / xm0Var.h) * 100.0f)));
            return;
        }
        dg1 dg1Var = this.f.c;
        int i = ((xm0) wm0Var).a;
        he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            jpVar = null;
            try {
                l lVarB = he0Var.a.b();
                try {
                    vr2 vr2VarM0 = lVarB.m0(zn.class);
                    vr2VarM0.h(zn.COL_DOWNLOAD_ID, Integer.valueOf(i));
                    zn znVar = (zn) vr2VarM0.p();
                    if (znVar != null) {
                        jp jpVar2 = (jp) lVarB.Z(znVar.getBook());
                        lVarB.close();
                        jpVar = jpVar2;
                    } else {
                        lVarB.close();
                    }
                } catch (Throwable th) {
                    if (lVarB != null) {
                        try {
                            lVarB.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
            }
        }
        if (jpVar != null) {
            this.c.notify(-1, c(jpVar, wm0Var, false));
        }
    }

    public final String b(jp jpVar, int i) {
        String str;
        if (i == 2 || i == 4) {
            str = this.b.getString(R.string.sample) + " ";
        } else {
            str = "";
        }
        StringBuilder sbE = v1.e(str, "«");
        sbE.append(jpVar.getTitle());
        sbE.append("»");
        return sbE.toString();
    }

    public final Notification c(jp jpVar, wm0 wm0Var, boolean z) {
        String title;
        int i = 0;
        if (Build.VERSION.SDK_INT < 26) {
            this.d = new NotificationCompat.Builder(this.a);
        } else {
            NotificationChannel notificationChannel = new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationController", "مدیریت دانلود", 2);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            this.d = new NotificationCompat.Builder(this.a, "ir.mservices.mybook.NotificationChannelID.NotificationController");
        }
        this.d.setOngoing(true);
        this.d.setSmallIcon(android.R.drawable.stat_sys_download);
        this.d.setContentTitle(this.b.getString(R.string.app_name));
        int iRound = Math.round((wm0Var.b() / wm0Var.d()) * 100.0f);
        try {
            if (jpVar.isAudioBook()) {
                StringBuilder sb = new StringBuilder();
                sb.append(jpVar.getTitle());
                sb.append(" ( ");
                for (zn znVar : jpVar.getAudioFilesOnLocal()) {
                    if (znVar.getDownloadId() != -4 && ((xm0) this.g.f(znVar.getDownloadId())).f == 140) {
                        i++;
                    }
                }
                sb.append(i + 1);
                sb.append(" از ");
                sb.append(jpVar.getAudioFilesOnLocal().size());
                sb.append(" )");
                title = sb.toString();
            } else {
                title = jpVar.getTitle();
            }
        } catch (Exception unused) {
            title = "";
        }
        this.d.setContentIntent(d(this.a, jpVar));
        this.d.setProgress(100, iRound, z);
        this.d.setContentText(iRound + " %");
        this.d.setContentInfo(a(wm0Var.b()) + " / " + a(wm0Var.d()));
        this.d.setContentTitle(title);
        this.d.setWhen(0L);
        return this.d.build();
    }

    public abstract PendingIntent d(Context context, jp jpVar);

    public abstract PendingIntent e(Context context);

    public final Notification f(int i) {
        boolean z = false;
        if (Build.VERSION.SDK_INT < 26) {
            this.d = new NotificationCompat.Builder(this.a);
        } else {
            NotificationChannel notificationChannel = new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationController", "مدیریت دانلود", 2);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            this.d = new NotificationCompat.Builder(this.a, "ir.mservices.mybook.NotificationChannelID.NotificationController");
        }
        this.d.setOngoing(true);
        this.d.setSmallIcon(android.R.drawable.stat_sys_download);
        this.d.setContentTitle(this.b.getString(R.string.app_name));
        if (i < 0) {
            i = 0;
            z = true;
        }
        String str = this.b.getString(R.string.downloading) + " '" + this.a.getResources().getString(R.string.new_versio) + "' ...";
        this.d.setContentIntent(e(this.a));
        this.d.setProgress(100, i, z);
        this.d.setContentText(str);
        this.d.setWhen(0L);
        return this.d.build();
    }

    public final void g(jp jpVar, int i) {
        NotificationCompat.Builder builder;
        String strB = b(jpVar, i);
        if (Build.VERSION.SDK_INT < 26) {
            builder = new NotificationCompat.Builder(this.a);
        } else {
            ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationController", "مدیریت دانلود", 3));
            builder = new NotificationCompat.Builder(this.a, "ir.mservices.mybook.NotificationChannelID.NotificationController");
        }
        builder.setSmallIcon(android.R.drawable.stat_sys_download_done).setContentTitle(this.b.getString(R.string.app_name)).setContentText(this.b.getString(R.string.download_complete).replace(this.b.getString(R.string.book), strB)).setContentIntent(d(this.a, jpVar)).setAutoCancel(true);
        this.c.notify(-jpVar.getId(), builder.build());
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        NotificationCompat.Builder builder;
        boolean z;
        NotificationCompat.Builder builder2;
        int status = wm0Var.getStatus();
        if (status == 100) {
            wm0Var.getId();
            return;
        }
        if (status != 130) {
            if (status == 140) {
                jp jpVarP = ((he0) this.f.c).p(this.g.e(wm0Var).intValue());
                if (this.g.n(wm0Var)) {
                    ma0.j(this.a, wm0Var.f());
                } else {
                    if (jpVarP == null) {
                        return;
                    }
                    if (jpVarP.isAudioBook()) {
                        int id = wm0Var.getId();
                        int size = jpVarP.getAudioFilesOnLocal().size();
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < jpVarP.getAudioFilesOnLocal().size() && id != jpVarP.getAudioFilesOnLocal().get(i3).getDownloadId()) {
                            i3++;
                        }
                        if (size == i3 + 1) {
                            Iterator<zn> it = jpVarP.getAudioFilesOnLocal().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = true;
                                    break;
                                }
                                wm0 wm0VarF = this.g.f(it.next().getDownloadId());
                                if (wm0VarF != null && ((xm0) wm0VarF).f == 130) {
                                    z = false;
                                    break;
                                }
                            }
                            if (z) {
                                g(jpVarP, this.g.h(wm0Var).intValue());
                            } else {
                                String strB = b(jpVarP, this.g.h(wm0Var).intValue());
                                if (Build.VERSION.SDK_INT < 26) {
                                    builder2 = new NotificationCompat.Builder(this.a);
                                } else {
                                    ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationController", "مدیریت دانلود", 3));
                                    builder2 = new NotificationCompat.Builder(this.a, "ir.mservices.mybook.NotificationChannelID.NotificationController");
                                }
                                NotificationCompat.Builder contentTitle = builder2.setSmallIcon(android.R.drawable.stat_sys_download_done).setContentTitle(this.b.getString(R.string.download_complete).replace(this.b.getString(R.string.book), strB));
                                StringBuilder sbA = p12.a("دانلود ");
                                Iterator<zn> it2 = jpVarP.getAudioFilesOnLocal().iterator();
                                while (it2.hasNext()) {
                                    if (((xm0) this.g.f(it2.next().getDownloadId())).f == 130) {
                                        i2++;
                                    }
                                }
                                sbA.append(i2);
                                sbA.append(" فایل با مشکل روبرو شد. دوباره تلاش کنید.");
                                contentTitle.setContentText(sbA.toString()).setContentIntent(d(this.a, jpVarP)).setAutoCancel(true);
                                this.c.notify(-jpVarP.getId(), builder2.build());
                            }
                        }
                    } else {
                        g(jpVarP, this.g.h(wm0Var).intValue());
                    }
                }
                NotificationManager notificationManager = this.c;
                if (notificationManager != null) {
                    notificationManager.cancel(-1);
                    return;
                }
                return;
            }
            if (status != 190) {
                return;
            }
        }
        if (this.g.n(wm0Var)) {
            return;
        }
        jp jpVarP2 = ((he0) this.f.c).p(this.g.e(wm0Var).intValue());
        if (jpVarP2 == null) {
            return;
        }
        String string = this.b.getString(R.string.download_error);
        String string2 = this.b.getString(R.string.book);
        StringBuilder sbA2 = p12.a(" '");
        sbA2.append(jpVarP2.getTitle());
        sbA2.append("' ");
        String strReplace = string.replace(string2, sbA2.toString());
        if (wm0Var.g() == 132) {
            strReplace = (wm0Var.a() == null || !wm0Var.a().getCause().getMessage().contains("ENOSPC")) ? this.b.getString(R.string.io_error) : this.b.getString(R.string.enospc_error);
        }
        if (Build.VERSION.SDK_INT < 26) {
            builder = new NotificationCompat.Builder(this.a);
        } else {
            ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationController", "مدیریت دانلود", 3));
            builder = new NotificationCompat.Builder(this.a, "ir.mservices.mybook.NotificationChannelID.NotificationController");
        }
        builder.setSmallIcon(android.R.drawable.ic_dialog_alert).setContentTitle(this.b.getString(R.string.app_name)).setContentText(strReplace).setContentIntent(d(this.a, jpVarP2)).setAutoCancel(true);
        this.c.notify(-jpVarP2.getId(), builder.build());
    }
}

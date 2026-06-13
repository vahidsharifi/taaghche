package ir.mservices.mybook.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.a61;
import defpackage.ac1;
import defpackage.ac2;
import defpackage.ad;
import defpackage.af;
import defpackage.af3;
import defpackage.ap;
import defpackage.ap0;
import defpackage.as1;
import defpackage.at3;
import defpackage.ay1;
import defpackage.az1;
import defpackage.b33;
import defpackage.b60;
import defpackage.b72;
import defpackage.bf3;
import defpackage.bi;
import defpackage.bk2;
import defpackage.by;
import defpackage.by1;
import defpackage.bz;
import defpackage.bz0;
import defpackage.bz1;
import defpackage.c72;
import defpackage.cf3;
import defpackage.cg2;
import defpackage.ch3;
import defpackage.cp;
import defpackage.cu2;
import defpackage.cw3;
import defpackage.cy1;
import defpackage.cz1;
import defpackage.cz2;
import defpackage.d10;
import defpackage.d70;
import defpackage.d92;
import defpackage.db3;
import defpackage.de1;
import defpackage.df3;
import defpackage.dg1;
import defpackage.dk2;
import defpackage.ds3;
import defpackage.dx;
import defpackage.dy1;
import defpackage.dz1;
import defpackage.dz2;
import defpackage.e1;
import defpackage.e70;
import defpackage.ef3;
import defpackage.ek0;
import defpackage.el2;
import defpackage.eo2;
import defpackage.er;
import defpackage.es1;
import defpackage.ew2;
import defpackage.ey1;
import defpackage.ez1;
import defpackage.f5;
import defpackage.fb3;
import defpackage.fo;
import defpackage.ft2;
import defpackage.fy1;
import defpackage.fz1;
import defpackage.g1;
import defpackage.g10;
import defpackage.g51;
import defpackage.g61;
import defpackage.g63;
import defpackage.gb3;
import defpackage.gc;
import defpackage.gf;
import defpackage.gh2;
import defpackage.gr3;
import defpackage.gy1;
import defpackage.gz1;
import defpackage.hc;
import defpackage.he0;
import defpackage.hk1;
import defpackage.hr3;
import defpackage.hu1;
import defpackage.hy;
import defpackage.hy1;
import defpackage.hz1;
import defpackage.ih3;
import defpackage.ii2;
import defpackage.iy1;
import defpackage.jo;
import defpackage.jp;
import defpackage.jp2;
import defpackage.jy1;
import defpackage.k10;
import defpackage.k80;
import defpackage.kb;
import defpackage.kf;
import defpackage.ki;
import defpackage.kw3;
import defpackage.ky1;
import defpackage.l13;
import defpackage.lg3;
import defpackage.li;
import defpackage.lt2;
import defpackage.lu;
import defpackage.ly1;
import defpackage.ly2;
import defpackage.m42;
import defpackage.m62;
import defpackage.m90;
import defpackage.ma0;
import defpackage.mc;
import defpackage.mg1;
import defpackage.mm2;
import defpackage.mo;
import defpackage.mq2;
import defpackage.mu1;
import defpackage.mw1;
import defpackage.mw3;
import defpackage.mx;
import defpackage.my0;
import defpackage.my1;
import defpackage.n62;
import defpackage.n70;
import defpackage.n90;
import defpackage.ne3;
import defpackage.nm2;
import defpackage.no;
import defpackage.ny1;
import defpackage.o33;
import defpackage.o72;
import defpackage.om;
import defpackage.on2;
import defpackage.oo;
import defpackage.ow0;
import defpackage.oy1;
import defpackage.p12;
import defpackage.p62;
import defpackage.pa;
import defpackage.pi3;
import defpackage.pk0;
import defpackage.po;
import defpackage.pq0;
import defpackage.py1;
import defpackage.q10;
import defpackage.q62;
import defpackage.qb0;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.qs1;
import defpackage.qv1;
import defpackage.qw0;
import defpackage.qy1;
import defpackage.r72;
import defpackage.rv1;
import defpackage.ry;
import defpackage.ry0;
import defpackage.ry1;
import defpackage.st0;
import defpackage.t10;
import defpackage.t42;
import defpackage.t62;
import defpackage.t82;
import defpackage.t83;
import defpackage.tc2;
import defpackage.tf3;
import defpackage.th3;
import defpackage.tj3;
import defpackage.ty1;
import defpackage.uc2;
import defpackage.ud2;
import defpackage.ug1;
import defpackage.um1;
import defpackage.us3;
import defpackage.uy;
import defpackage.v0;
import defpackage.v20;
import defpackage.vt1;
import defpackage.vv1;
import defpackage.w00;
import defpackage.w1;
import defpackage.wm;
import defpackage.wv1;
import defpackage.wv2;
import defpackage.wy;
import defpackage.wy1;
import defpackage.xr1;
import defpackage.xr3;
import defpackage.xx;
import defpackage.xx2;
import defpackage.xy0;
import defpackage.y71;
import defpackage.yj1;
import defpackage.yp2;
import defpackage.yy1;
import defpackage.z6;
import defpackage.z61;
import defpackage.ze3;
import defpackage.zo;
import defpackage.zy1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;
import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import ir.mservices.mybook.fragments.ProfilePagerFragment;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;
import ir.mservices.mybook.utils.VersionFeature;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.core.utils.StorageNotFoundException;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.register.RegisterActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends ac1 implements dg1.c, pi3, b33 {
    public static final /* synthetic */ int s0 = 0;
    public e1 W;
    public mm2 X;
    public jo Y;
    public ry0 Z;
    public SparseArray<hy> b0;
    public File d0;
    public int e0;
    public View g0;
    public Button h0;
    public lu i0;
    public o k0;
    public bz0 l0;
    public o33 m0;
    public GoogleSignInOptions n0;
    public final List<el2> a0 = new ArrayList();
    public boolean c0 = false;
    public boolean f0 = false;
    public boolean j0 = true;
    public final n70 o0 = new n70();
    public final h p0 = new h();

    @SuppressLint({"NonConstantResourceId"})
    public final hu1 q0 = new hu1(this);
    public i r0 = new i();

    public class a extends b72<xr3> {
        public final /* synthetic */ o a;

        public a(o oVar) {
            this.a = oVar;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            o oVar = this.a;
            if (oVar != null) {
                ((zo) oVar).a();
            }
        }

        @Override // defpackage.b72
        public final void b(xr3 xr3Var) {
            xr3 xr3Var2 = xr3Var;
            o oVar = this.a;
            if (oVar != null) {
                ((zo) oVar).a();
            }
            if (ma0.m(xr3Var2.paymentUrl)) {
                return;
            }
            ArrayList<bk2> arrayList = xr3Var2.parameters;
            if (arrayList != null) {
                Iterator<bk2> it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = it.next().key;
                }
            }
            mw3 mw3Var = new mw3();
            String str2 = xr3Var2.paymentUrl;
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 4);
            bundle.putString("URL", str2);
            mw3Var.setArguments(bundle);
            mw3Var.H = er.d;
            MainActivity.this.V(mw3Var);
        }
    }

    public class b extends m62<yj1> {
        public final /* synthetic */ boolean c;

        public b(boolean z) {
            this.c = z;
        }

        @Override // defpackage.m62
        public final void e(String str) {
            if (!this.c) {
                MainActivity.this.Y();
            }
            defpackage.d.c(MainActivity.this, R.string.server_error, null, null, null);
        }

        @Override // defpackage.m62
        public final void f(yj1 yj1Var) {
            yj1 yj1Var2 = yj1Var;
            if (!this.c) {
                MainActivity.this.Y();
            }
            if (yj1Var2 == null) {
                defpackage.d.c(MainActivity.this, R.string.server_error, null, null, null);
                return;
            }
            if (this.c) {
                MainActivity mainActivity = MainActivity.this;
                int i = MainActivity.s0;
                mainActivity.getClass();
                d10 d10Var = new d10();
                Bundle bundle = new Bundle();
                bundle.putSerializable("data", yj1Var2);
                d10Var.setArguments(bundle);
                d10Var.show(mainActivity.getSupportFragmentManager(), "");
                return;
            }
            MainActivity mainActivity2 = MainActivity.this;
            int i2 = MainActivity.s0;
            mainActivity2.getClass();
            g10 g10Var = new g10();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("data", yj1Var2);
            g10Var.setArguments(bundle2);
            mainActivity2.V(g10Var);
        }
    }

    public class c implements Callback<a61> {
        public final /* synthetic */ List a;
        public final /* synthetic */ jp b;

        public c(List list, jp jpVar) {
            this.a = list;
            this.b = jpVar;
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            MainActivity.this.Y();
            MainActivity mainActivity = MainActivity.this;
            Toast.makeText(mainActivity, mainActivity.getResources().getString(R.string.server_error), 1).show();
        }

        @Override // retrofit.Callback
        public final void success(a61 a61Var, Response response) {
            for (a61.a aVar : a61Var.getShelves()) {
                this.a.add(new qs1(aVar.getId(), aVar.getTitle(), aVar.isChecked()));
            }
            MainActivity.this.Y();
            ds3 ds3Var = new ds3();
            jp jpVar = this.b;
            List list = this.a;
            Bundle bundleSerialize = jpVar.serialize(new Bundle());
            bundleSerialize.putString("BUNDLE", new y71().h(list));
            ds3Var.setArguments(bundleSerialize);
            ds3Var.show(MainActivity.this.getSupportFragmentManager(), "");
        }
    }

    public class d implements dk2 {
        public d() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            MainActivity.this.i.d(new wv1(str));
            MainActivity.this.Y();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (!ma0.m(str)) {
                MainActivity mainActivity = MainActivity.this;
                int i = MainActivity.s0;
                mainActivity.getClass();
                Toast.makeText(MainActivity.this, str, 0).show();
            }
            MainActivity.this.i.d(new z61(str));
            MainActivity.this.Y();
        }
    }

    public class e implements wm.a {

        public class a extends n62 {
            public final /* synthetic */ fo d;

            public a(fo foVar) {
                this.d = foVar;
            }

            @Override // defpackage.n62
            public final void b() {
                MainActivity.this.Y();
                defpackage.d.c(MainActivity.this, R.string.server_error, null, null, null);
            }

            @Override // defpackage.n62
            public final void c(Bitmap bitmap) {
                MainActivity mainActivity = MainActivity.this;
                jp jpVar = this.d.book;
                int i = MainActivity.s0;
                mainActivity.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                try {
                    File fileL = my0.l(mainActivity, jpVar);
                    try {
                        fileL.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        try {
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(mainActivity, mainActivity.getString(R.string.file_provider_authority), fileL));
                            intent.addFlags(1);
                            intent.setType("image/*");
                            intent.putExtra("android.intent.extra.SUBJECT", jpVar.getTitle());
                            intent.putExtra("android.intent.extra.TEXT", jpVar.getShareText());
                            mainActivity.startActivity(Intent.createChooser(intent, mainActivity.getResources().getString(R.string.share)));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (StorageNotFoundException e3) {
                    mainActivity.U(null, e3.a, null, null);
                }
                MainActivity.this.Y();
            }
        }

        public e() {
        }

        @Override // wm.a
        public final void o() {
            MainActivity.this.Y();
            defpackage.d.c(MainActivity.this, R.string.server_error, null, null, null);
        }

        @Override // wm.a
        public final void p(fo foVar) {
            a aVar = new a(foVar);
            ew2 ew2VarH = qk2.f(MainActivity.this).b().h();
            ew2VarH.K = ma0.f(foVar.book.getShareUri(), 800, 800);
            ew2VarH.M = true;
            ew2VarH.z(aVar);
        }
    }

    public class f implements vv1 {
        public final /* synthetic */ jp a;

        public f(jp jpVar) {
            this.a = jpVar;
        }

        @Override // defpackage.vv1
        public final void m() {
            MainActivity.this.s0(this.a);
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class g extends m62<xr3> {
        public final /* synthetic */ jp c;

        public g(jp jpVar) {
            this.c = jpVar;
        }

        @Override // defpackage.m62
        public final void e(String str) {
            MainActivity.this.Y();
            if (ma0.m(str)) {
                return;
            }
            MainActivity.this.U(null, str, null, null);
        }

        @Override // defpackage.m62
        public final void f(xr3 xr3Var) {
            MainActivity.this.Y();
            mw3 mw3Var = new mw3();
            mw3Var.setArguments(mw3.S2(xr3Var.paymentUrl));
            mw3Var.H = new ir.mservices.mybook.core.a(this);
            MainActivity.this.V(mw3Var);
        }
    }

    public class h implements mg1 {
    }

    public class i implements cz2 {
        public i() {
        }

        public final Fragment a(int i) {
            if (i == 0) {
                return new v0();
            }
            if (i == 1) {
                MainActivity.this.m0 = new o33();
                MainActivity mainActivity = MainActivity.this;
                o33 o33Var = mainActivity.m0;
                o33Var.getClass();
                o33Var.s = mainActivity;
                return MainActivity.this.m0;
            }
            if (i == 2) {
                return new as1();
            }
            if (i == 3) {
                return new ch3();
            }
            if (i != 4) {
                return null;
            }
            MainActivity.this.l0 = new bz0();
            return MainActivity.this.l0;
        }
    }

    public class j implements vv1 {
        public final /* synthetic */ pk0 a;
        public final /* synthetic */ View b;
        public final /* synthetic */ boolean c;

        public j(pk0 pk0Var, View view, boolean z) {
            this.a = pk0Var;
            this.b = view;
            this.c = z;
        }

        @Override // defpackage.vv1
        public final void m() {
            MainActivity mainActivity = MainActivity.this;
            pk0 pk0Var = this.a;
            View view = this.b;
            boolean z = this.c;
            int i = MainActivity.s0;
            mainActivity.l0(pk0Var, view, z);
        }

        @Override // defpackage.vv1
        public final void o() {
            o oVar = MainActivity.this.k0;
            if (oVar != null) {
                ((zo) oVar).a();
            }
        }
    }

    public class k extends b72<xr3> {
        public final /* synthetic */ nm2 a;

        public k(nm2 nm2Var) {
            this.a = nm2Var;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            o oVar = MainActivity.this.k0;
            if (oVar != null) {
                ((zo) oVar).a();
            }
        }

        @Override // defpackage.b72
        public final void b(xr3 xr3Var) {
            xr3 xr3Var2 = xr3Var;
            o oVar = MainActivity.this.k0;
            if (oVar != null) {
                ((zo) oVar).a();
            }
            if (ma0.m(xr3Var2.paymentUrl)) {
                return;
            }
            ArrayList<bk2> arrayList = xr3Var2.parameters;
            if (arrayList != null) {
                Iterator<bk2> it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = it.next().key;
                }
            }
            mw3 mw3Var = new mw3();
            int i = this.a.type;
            int i2 = 3;
            if (i == 0) {
                i2 = 2;
            } else if (i == 1) {
                i2 = 4;
            } else if (i == 2) {
                i2 = 7;
            } else if (i != 3) {
                return;
            }
            String str2 = xr3Var2.paymentUrl;
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", i2);
            bundle.putString("URL", str2);
            mw3Var.setArguments(bundle);
            mw3Var.H = k80.g;
            MainActivity.this.V(mw3Var);
        }
    }

    public class l implements vv1 {
        public l() {
        }

        @Override // defpackage.vv1
        public final void m() {
            MainActivity.this.N0();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class m extends m62<ly2> {
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public m(int i, String str, String str2) {
            this.c = i;
            this.d = str;
            this.e = str2;
        }

        @Override // defpackage.m62
        public final void e(String str) {
            MainActivity.this.Y();
            if (ma0.m(str)) {
                return;
            }
            MainActivity.this.U(null, str, null, null);
        }

        @Override // defpackage.m62
        public final void f(ly2 ly2Var) {
            b60 b60Var;
            ly2 ly2Var2 = ly2Var;
            MainActivity.this.Y();
            if (ly2Var2 == null || (b60Var = ly2Var2.comment) == null) {
                b60Var = new b60();
            }
            b60Var.bookId = this.c;
            b60Var.bookCoverUri = this.d;
            b60Var.bookType = this.e;
            MainActivity.this.Y0(b60Var);
        }
    }

    public class n implements vv1 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ o b;

        public n(boolean z, o oVar) {
            this.a = z;
            this.b = oVar;
        }

        @Override // defpackage.vv1
        public final void m() {
            MainActivity.this.Z0(this.a, this.b);
        }

        @Override // defpackage.vv1
        public final void o() {
            o oVar = this.b;
            if (oVar != null) {
                ((zo) oVar).a();
            }
        }
    }

    public interface o {
    }

    public static void k0(MainActivity mainActivity, t10 t10Var) {
        mainActivity.getClass();
        q10 q10Var = new q10();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bundle_check_in_prize", t10Var);
        q10Var.setArguments(bundle);
        q10Var.show(mainActivity.getSupportFragmentManager(), (String) null);
        super.Y();
    }

    public final void A0(jp jpVar) {
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            gh2Var.c("ply_share_select", new Bundle());
        }
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
        } else {
            super.W();
            new wm(this.a, jpVar.getId(), jpVar.getRefId()).a(new e());
        }
    }

    public final void B0(String str) {
        ChangeUsernameDialogFragment changeUsernameDialogFragment = new ChangeUsernameDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("TITLE", str);
        changeUsernameDialogFragment.setArguments(bundle);
        changeUsernameDialogFragment.show(getSupportFragmentManager(), "");
    }

    public final void C0(String str, Intent intent) {
        try {
            boolean z = false;
            List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intent, 0);
            if (!listQueryIntentActivities.isEmpty()) {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (activityInfo != null && !activityInfo.packageName.equals(getPackageName())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                startActivity(p0(intent));
                return;
            }
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("URL", str));
            Toast.makeText(this, getString(R.string.url_pasted_to_clipboard), 1).show();
            mw3 mw3Var = new mw3();
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 6);
            bundle.putString("URL", str);
            mw3Var.setArguments(bundle);
            V(mw3Var);
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("URL", str));
            Toast.makeText(this, getString(R.string.url_pasted_to_clipboard), 1).show();
            mw3 mw3Var2 = new mw3();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("BUNDLE_KEY_TYPE", 6);
            bundle2.putString("URL", str);
            mw3Var2.setArguments(bundle2);
            V(mw3Var2);
        }
    }

    public final void D0(dg1.e eVar, qs1 qs1Var) {
        if (!wv2.m()) {
            U(null, getString(R.string.network_error_message_library_category), getString(R.string.ok), null);
            return;
        }
        qb0 qb0Var = new qb0();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CREATE_CATEGORY", eVar);
        bundle.putSerializable("USER_CATEGORY", qs1Var);
        qb0Var.setArguments(bundle);
        qb0Var.show(getSupportFragmentManager(), "");
    }

    public final void F0(boolean z) {
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
            return;
        }
        g63 g63Var = new g63();
        if (z) {
            g63Var.B2("STATE_STORE");
        } else {
            g63Var.B2("STATE_PROFILE");
        }
        g63Var.show(getSupportFragmentManager(), "");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void G0(jp jpVar) {
        kb.f(jpVar, "book");
        this.J = true;
        getSupportFragmentManager().setFragmentFactory(new kf());
        Fragment fragmentInstantiate = getSupportFragmentManager().getFragmentFactory().instantiate(getClassLoader(), ii2.class.getSimpleName());
        kb.d(fragmentInstantiate, "null cannot be cast to non-null type ir.taaghche.player.ui.fragments.index.PlayerIndexFragment");
        this.O = (ii2) fragmentInstantiate;
        AudioPlayerService audioPlayerService = this.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.r()) {
            gf gfVar = this.O;
            if (gfVar != null) {
                gfVar.e = jpVar;
            }
        } else {
            AudioPlayerService audioPlayerService2 = this.M;
            kb.c(audioPlayerService2);
            audioPlayerService2.l = jpVar;
        }
        gf gfVar2 = this.O;
        if (gfVar2 != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kb.e(supportFragmentManager, "supportFragmentManager");
            gfVar2.v2(supportFragmentManager, gfVar2, gfVar2.D2());
        }
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void H(pk0 pk0Var) {
        l0(pk0Var, null, false);
    }

    public final void H0(jp jpVar) {
        if (!wv2.m()) {
            U(null, getResources().getString(R.string.network_error_message_library_category), getResources().getString(R.string.ok), null);
            return;
        }
        super.W();
        this.a.b.Z(jpVar.getId(), new c(new ArrayList(), jpVar));
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void I() {
        super.I();
    }

    public final void I0(jp jpVar, View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jpVar);
        L0(arrayList, 0, null);
    }

    public final void J0(int i2, View view, int i3) {
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
            return;
        }
        ez1 ez1Var = new ez1(this, i3, view);
        super.X(true, null, new n90(ez1Var, 2));
        this.a.b.f(null, i2, ez1Var);
    }

    public final void K0(fo foVar) {
        jp jpVar;
        super.Y();
        if (foVar == null || (jpVar = foVar.book) == null) {
            defpackage.d.c(this, R.string.server_error, null, null, null);
        } else {
            jpVar.setDefaultTab(0);
            I0(foVar.book, null);
        }
    }

    public final void L0(ArrayList arrayList, int i2, pk0 pk0Var) {
        de1 de1Var = new de1();
        kb.f(arrayList, "startBooks");
        Bundle bundle = new Bundle();
        bundle.putSerializable(de1Var.z, arrayList);
        bundle.putInt(de1Var.A, i2);
        bundle.putSerializable(de1Var.B, pk0Var);
        de1Var.setArguments(bundle);
        V(de1Var);
    }

    public final void M0() {
        boolean z;
        int i2 = 1;
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) != 0) {
            String string = getString(R.string.gcm_title);
            String string2 = getString(R.string.get_play_services_message);
            String string3 = getString(R.string.get_play_services_title);
            e70 e70Var = new e70(this, i2);
            this.f.a.getInt("GCM_MESSAGE_STATUS", 0);
            if (!J()) {
                this.f.k("GCM_MESSAGE_STATUS", 1);
                Dialog dialog = new Dialog(this, android.R.style.Theme.Translucent.NoTitleBar);
                View viewInflate = this.n.inflate(R.layout.dialog_cancelable, (ViewGroup) null);
                dialog.requestWindowFeature(1);
                dialog.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
                dialog.setCancelable(true);
                ButtonWithLoading buttonWithLoading = (ButtonWithLoading) dialog.findViewById(R.id.btnDialogOk);
                TextView textView = (TextView) dialog.findViewById(R.id.txtDialogTitle);
                TextView textView2 = (TextView) dialog.findViewById(R.id.txtDialogDescription);
                CheckBox checkBox = (CheckBox) dialog.findViewById(R.id.chboxDontShowMessage);
                View viewFindViewById = dialog.findViewById(R.id.main_layout);
                View viewFindViewById2 = dialog.findViewById(R.id.dialogFrame);
                mc mcVarB = qk3.b();
                viewFindViewById2.setBackground(mcVarB.F(this));
                textView.setTextColor(mcVarB.Q1(this));
                textView2.setTextColor(mcVarB.S(this));
                checkBox.setTextColor(mcVarB.Q1(this));
                buttonWithLoading.setText(string3);
                textView.setText(string);
                textView2.setText(string2);
                checkBox.setVisibility(4);
                checkBox.setOnCheckedChangeListener(new m42(this));
                buttonWithLoading.setOnClickListener(new li(dialog, e70Var, i2));
                viewFindViewById.setOnClickListener(new ki(dialog, i2));
                if (!isFinishing()) {
                    dialog.show();
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (t62.c == null) {
                t62.c = new t62(this);
            }
            t62 t62Var = t62.c;
            if (ContextCompat.checkSelfPermission(t62Var.a, t62Var.b[0]) != 0 && ContextCompat.checkSelfPermission(t62Var.a, t62Var.b[1]) != 0) {
                i2 = 0;
            }
            if (i2 == 0) {
                O0(false);
                return;
            }
            if (!wv2.m()) {
                defpackage.d.c(this, R.string.network_error, null, null, null);
                return;
            }
            l lVar = new l();
            if (wv2.l()) {
                N0();
            } else {
                w(lVar);
            }
        }
    }

    public final void N0() {
        V(new w00());
    }

    public final void O0(boolean z) {
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
            return;
        }
        b bVar = new b(z);
        if (!z) {
            X(true, null, new xy0(bVar, 1));
        }
        this.a.b.Q(bVar);
    }

    public final void P0(ad adVar) {
        k10 k10Var = new k10();
        Bundle bundle = new Bundle();
        bundle.putSerializable("BUNDLE_LOCATION_RESPONSE", adVar);
        k10Var.setArguments(bundle);
        k10Var.show(getSupportFragmentManager(), (String) null);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void Q(String str, String str2, String str3, View.OnClickListener onClickListener) {
        S(str, str2, str3, true, onClickListener, null);
    }

    public final void Q0(t10 t10Var) {
        super.W();
        new Handler().postDelayed(new ty1(this, t10Var, 0), 500L);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void R(String str, String str2, String str3, View.OnClickListener onClickListener, Runnable runnable) {
        S(str, str2, str3, true, onClickListener, runnable);
    }

    public final void R0(eo2 eo2Var) {
        QuoteCommentsListFragment quoteCommentsListFragment = new QuoteCommentsListFragment();
        quoteCommentsListFragment.setArguments(eo2Var.serialize(new Bundle()));
        V(quoteCommentsListFragment);
    }

    @Override // dg1.c
    public final void S0(d92 d92Var, int i2) {
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            c1();
        }
    }

    public final void T0(jp jpVar, View view, jo joVar) {
        if (joVar == null || Build.VERSION.SDK_INT == 28) {
            I0(jpVar, view);
            return;
        }
        de1 de1Var = new de1();
        ArrayList arrayList = new ArrayList();
        Iterator<vt1> it = joVar.o.iterator();
        while (it.hasNext()) {
            jp jpVar2 = it.next().a;
            if (jpVar2 != null) {
                arrayList.add(jpVar2);
            }
        }
        int iIndexOf = arrayList.indexOf(jpVar);
        Bundle bundle = new Bundle();
        bundle.putSerializable(de1Var.z, arrayList);
        bundle.putInt(de1Var.A, iIndexOf);
        bundle.putSerializable(de1Var.C, joVar);
        de1Var.setArguments(bundle);
        V(de1Var);
    }

    public final void U0(int i2, String str) {
        es1 es1VarO0 = o0(i2);
        es1VarO0.z3(i2, str, -1);
        V(es1VarO0);
    }

    public final void V0(int i2, int i3, int i4, String str) {
        on2 on2Var = new on2();
        on2Var.setUserVisibleHint(true);
        on2Var.setArguments(on2.u3(i2, i3, i4, str));
        V(on2Var);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void W() {
        super.W();
    }

    public final void W0(boolean z) {
        RegisterActivity.z.a(this, false, z, false, null);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void X(boolean z, String str, Runnable runnable) {
        super.X(z, str, runnable);
    }

    public final void X0(int i2, String str, String str2) {
        m mVar = new m(i2, str, str2);
        X(true, null, new ry1(mVar, 0));
        this.a.b.J(i2, mVar);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void Y() {
        super.Y();
    }

    public final void Y0(b60 b60Var) {
        SendCommentNewFragment sendCommentNewFragment = new SendCommentNewFragment();
        Bundle bundle = new Bundle();
        if (b60Var != null) {
            sendCommentNewFragment.setArguments(b60Var.serialize(bundle));
        }
        V(sendCommentNewFragment);
    }

    public final void Z0(boolean z, o oVar) {
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
            return;
        }
        if (oVar != null) {
            ((zo) oVar).b();
        }
        n nVar = new n(z, oVar);
        if (!wv2.l()) {
            w(nVar);
            return;
        }
        nm2 nm2Var = new nm2("", 1, z ? -1 : 0, null, !this.j0, this.g.e());
        a aVar = new a(oVar);
        mm2 mm2Var = this.X;
        mm2Var.getClass();
        mm2Var.a(nm2Var, false, aVar);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, defpackage.yf1, defpackage.pi3
    public final void a(String str, String str2) {
        U(null, str, str2, null);
    }

    public final void a1(ry0 ry0Var, int i2) {
        tj3 tj3Var = new tj3();
        tj3Var.P2(ry0Var, 0, null, -1);
        V(tj3Var);
    }

    @Override // defpackage.yf1, defpackage.pi3
    public final boolean b() {
        return this.j0;
    }

    public final void b1(int i2, int i3, String str, String str2, boolean z) {
        ProfilePagerFragment profilePagerFragment = new ProfilePagerFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("DEFAULT_TAB", i2);
        bundle.putInt("ACCOUNT_ID", i3);
        bundle.putString("ACCOUNT_NICKNAME", str2);
        bundle.putString("ACCOUNT_IMAGE_ID", str);
        bundle.putString("PLACE_HOLDER_NAME", str2);
        bundle.putBoolean("ACCOUNT_VERIFIED", z);
        profilePagerFragment.setArguments(bundle);
        V(profilePagerFragment);
    }

    public final void c1() {
        if (((he0) this.a.c).z(this.e.d().id) == 0) {
            r72 r72Var = this.A.b;
            r72Var.getClass();
            BadgeDrawable badgeDrawable = r72Var.q.get(R.id.bottom_navigation_profile);
            o72 o72VarE = r72Var.e();
            if (o72VarE != null) {
                o72VarE.d();
            }
            if (badgeDrawable != null) {
                r72Var.q.remove(R.id.bottom_navigation_profile);
                return;
            }
            return;
        }
        r72 r72Var2 = this.A.b;
        r72Var2.getClass();
        BadgeDrawable badgeDrawableA = r72Var2.q.get(R.id.bottom_navigation_profile);
        if (badgeDrawableA == null) {
            badgeDrawableA = BadgeDrawable.a(r72Var2.getContext());
            r72Var2.q.put(R.id.bottom_navigation_profile, badgeDrawableA);
        }
        o72 o72VarE2 = r72Var2.e();
        if (o72VarE2 != null) {
            o72VarE2.setBadge(badgeDrawableA);
        }
        badgeDrawableA.h(ContextCompat.getColor(this, R.color.red));
    }

    @Override // defpackage.yf1
    public final void g(ac2 ac2Var) {
        this.i0.getClass();
        ac2Var.a();
    }

    @Override // defpackage.yf1
    public final Context getContext() {
        return this;
    }

    @Override // defpackage.pi3
    public final void j(ac2 ac2Var) {
        this.i0.getClass();
        ((q62) ac2Var).a();
    }

    @Override // defpackage.yf1
    public final void k(@NonNull vv1 vv1Var) {
        w(vv1Var);
    }

    public final void l0(pk0 pk0Var, View view, boolean z) {
        int i2 = pk0Var.type;
        if (i2 == 1) {
            jp jpVar = pk0Var.book;
            if (jpVar == null) {
                return;
            }
            I0(jpVar, null);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            tj3 tj3Var = new tj3();
            tj3Var.P2(pk0Var.filters, pk0Var.order, pk0Var.pageTitle, 2);
            V(tj3Var);
            return;
        }
        if (i2 == 3) {
            if (!wv2.m()) {
                defpackage.d.c(this, R.string.network_error, null, null, null);
                return;
            }
            if (ma0.m(pk0Var.getUrlConfig().url)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(pk0Var.getUrlConfig().url));
            if (m0(intent)) {
                C0(pk0Var.getUrlConfig().url, intent);
                return;
            } else {
                u0(pk0Var.getUrlConfig().url);
                return;
            }
        }
        if (i2 == 4) {
            t42 kw3Var = new kw3();
            String str = pk0Var.pageTitle;
            String str2 = pk0Var.message;
            Bundle bundle = new Bundle();
            bundle.putString("ESSAY_TITLE", str);
            bundle.putString("ESSAY_MESSAGE", str2);
            kw3Var.setArguments(bundle);
            V(kw3Var);
            return;
        }
        if (i2 == 15) {
            if (!wv2.m()) {
                defpackage.d.c(this, R.string.network_error, null, null, null);
                return;
            }
            CoreUrlResponse coreUrlResponseG = this.e.g();
            String strB = wv2.b(coreUrlResponseG.rooyeshWebview.booleanValue(), coreUrlResponseG.rooyeshUrl, this.e.i());
            if (!coreUrlResponseG.rooyeshWebview.booleanValue()) {
                V(new dz2());
                return;
            } else {
                if (!wv2.l()) {
                    V(new dz2());
                    return;
                }
                t42 cw3Var = new cw3();
                cw3Var.setArguments(cw3.Q2(strB));
                V(cw3Var);
                return;
            }
        }
        if (i2 == 17) {
            if (!wv2.m()) {
                defpackage.d.c(this, R.string.network_error, null, null, null);
                return;
            }
            CoreUrlResponse coreUrlResponseG2 = this.e.g();
            String strB2 = wv2.b(coreUrlResponseG2.messageBoxWebview.booleanValue(), coreUrlResponseG2.messageBoxUrl, this.e.i());
            if (!coreUrlResponseG2.messageBoxWebview.booleanValue()) {
                this.i.d(new ow0(strB2));
                return;
            }
            t42 cw3Var2 = new cw3();
            cw3Var2.setArguments(cw3.P2(strB2));
            V(cw3Var2);
            return;
        }
        if (i2 == 19) {
            if (wv2.m()) {
                V(new hk1());
                return;
            } else {
                defpackage.d.c(this, R.string.network_error, null, null, null);
                return;
            }
        }
        int i4 = 0;
        switch (i2) {
            case 8:
                if (!ma0.m(pk0Var.getUrlConfig().url)) {
                    t42 qw0Var = new qw0();
                    String str3 = pk0Var.getUrlConfig().url;
                    String str4 = pk0Var.pageTitle;
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("EXTERNAL_URL", str3);
                    bundle2.putString("EXTERNAL_TITLE", str4);
                    qw0Var.setArguments(bundle2);
                    V(qw0Var);
                    break;
                }
                break;
            case 9:
                M0();
                break;
            case 10:
                if (!wv2.m()) {
                    defpackage.d.c(this, R.string.network_error, null, null, null);
                } else {
                    vv1 jVar = new j(pk0Var, view, z);
                    if (!wv2.l()) {
                        w(jVar);
                    } else {
                        o oVar = this.k0;
                        if (oVar != null) {
                            ((zo) oVar).b();
                        }
                        nm2 nm2Var = new nm2("", pk0Var.purchaseItem, !this.j0, this.g.e());
                        k kVar = new k(nm2Var);
                        mm2 mm2Var = this.X;
                        mm2Var.getClass();
                        mm2Var.a(nm2Var, false, kVar);
                    }
                }
                break;
            case 11:
                switch (pk0Var.navigationPage) {
                    case 1:
                        L(4);
                        new Handler().postDelayed(new py1(this, i4), 100L);
                        break;
                    case 2:
                        L(3);
                        new Handler().postDelayed(new ny1(this, i4), 100L);
                        break;
                    case 3:
                        L(1);
                        new Handler().postDelayed(new my1(this, i4), 100L);
                        break;
                    case 4:
                        L(2);
                        new Handler().postDelayed(new w1(this, i3), 100L);
                        break;
                    case 5:
                        L(0);
                        new Handler().postDelayed(new d70(this, i3), 100L);
                        break;
                    case 6:
                        L(4);
                        new Handler().postDelayed(new ud2(this, i3), 100L);
                        break;
                }
                break;
            case 12:
                int i5 = pk0Var.bookId;
                if (i5 != 0) {
                    J0(i5, null, 0);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zf1
    public final void m() {
    }

    public final boolean m0(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && activityInfo.packageName.equals(getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.zf1
    public final BottomNavigationView n() {
        return this.A;
    }

    public final void n0(Runnable runnable, Runnable runnable2) {
        uy uyVar = new uy();
        uyVar.h = new ly1(this, runnable);
        uyVar.i = new wy1(runnable2);
        uyVar.show(getSupportFragmentManager(), "");
    }

    public final es1 o0(int i2) {
        return i2 != -1 ? i2 != 7 ? i2 != 9 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? new es1() : new xr1() : new l13() : new af() : new ap0() : new ek0() : new ih3() : new by();
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList, java.util.List<el2>] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 != -1) {
            if (i2 == 1116) {
                this.i.d(new t83(null));
                return;
            }
            Iterator it = this.a0.iterator();
            while (it.hasNext()) {
                ((el2) it.next()).a();
            }
            if (i2 == 1123) {
                this.i.d(new wv1(getString(R.string.google_sign_in_error)));
                return;
            }
            return;
        }
        if (i2 != 1123) {
            if (i2 == 1116) {
                this.i.d(new t83("gps"));
                return;
            }
            return;
        }
        try {
            GoogleSignInAccount result = GoogleSignIn.getSignedInAccountFromIntent(intent).getResult(ApiException.class);
            if (result == null) {
                this.i.d(new wv1(getString(R.string.google_sign_in_error)));
                return;
            }
            String idToken = result.getIdToken();
            super.W();
            this.a.b.o(idToken, new d());
        } catch (ApiException e2) {
            pa.d(e2);
            pa.i(e2);
            super.Y();
            e2.getStatusCode();
            this.i.d(new wv1(getString(R.string.google_sign_in_error)));
        }
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        try {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception e2) {
            pa.d(e2);
        }
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fcSlideUpContainer);
        if (fragmentFindFragmentById == null) {
            super.onBackPressed();
            return;
        }
        if (!fragmentFindFragmentById.isResumed()) {
            super.onBackPressed();
        } else {
            if (!(fragmentFindFragmentById instanceof gf) || ((gf) fragmentFindFragmentById).T1()) {
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // ir.taaghche.player.ui.activity.AudioPlayerActivity, ir.taaghche.generics.base.MservicesActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        MyBookApplication.o.h();
        super.onCreate(bundle);
        int i2 = 1;
        int i3 = 0;
        if (this.f.a.getBoolean("PREFS_SAVE_LIBRARY_VERSION_FLAG", true)) {
            this.e.r("");
            z6.b(this.f.a, "PREFS_SAVE_LIBRARY_VERSION_FLAG", false);
        }
        this.o0.b(this.i.b(qv1.class).a(new cz1(this, i3)));
        this.o0.b(this.i.b(rv1.class).a(new oo(this, i2)));
        this.o0.b(this.i.b(wv1.class).a(new no(this, i2)));
        this.o0.b(this.i.b(t82.class).a(new po(this, i2)));
        this.o0.b(this.i.b(mw1.class).a(new by1(this, i3)));
        this.o0.b(this.i.b(gb3.class).a(new hy1(this, i3)));
        this.o0.b(this.i.b(bi.class).a(new iy1(this, i3)));
        this.o0.b(this.i.b(gr3.class).a(new jy1(this, i3)));
        this.o0.b(this.i.b(ry.class).a(new bz1(this, i3)));
        this.o0.b(this.i.b(fb3.class).a(new ky1(this, i3)));
        this.o0.b(this.i.c(pq0.class).a(new yy1(this, i3)));
        this.o0.b(this.i.b(ne3.class).a(new fy1(this, i3)));
        this.o0.b(this.i.b(ow0.class).a(new mx(this, i2)));
        this.o0.b(this.i.b(bz.class).a(new dy1(this, i3)));
        this.o0.b(this.i.b(af3.class).a(new zy1(this, i3)));
        this.o0.b(this.i.b(ze3.class).a(new dz1(this, i3)));
        this.o0.b(this.i.b(bf3.class).a(new az1(this, i3)));
        this.o0.b(this.i.b(df3.class).a(new ey1(this, i3)));
        this.o0.b(this.i.b(cf3.class).a(new cy1(this, i3)));
        this.o0.b(this.i.b(ef3.class).a(new gy1(this, i3)));
        this.o0.b(this.i.b(ft2.class).a(new mo(this, i2)));
        pa.c("MainActivity:onCreate");
        cp cpVar = new cp(this);
        ap.f = this;
        ap.g = cpVar;
        om omVar = this.b;
        int iD = ap.d();
        int iC = ap.c();
        omVar.getClass();
        om.f = iD;
        om.g = iC;
        this.Z = new ry0();
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this);
        this.e0 = iIsGooglePlayServicesAvailable;
        if (iIsGooglePlayServicesAvailable == 0) {
            GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(getString(R.string.server_client_id)).requestScopes(new Scope("email"), new Scope(Scopes.PROFILE)).build();
            this.n0 = googleSignInOptionsBuild;
            GoogleSignIn.getClient((Activity) this, googleSignInOptionsBuild);
        }
        this.A.setOnNavigationItemSelectedListener(this.q0);
        i iVar = this.r0;
        this.q = new ir.taaghche.generics.base.c(this, new oy1(this, i3));
        ir.taaghche.generics.base.b bVar = new ir.taaghche.generics.base.b(this, iVar, this.k);
        this.z = bVar;
        bVar.k.add(this.q);
        new Handler().post(new oy1(this, 4));
        Uri uri = null;
        if (this.e.b.getApplicationContext().getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0).getBoolean("PREFS_RECOVERY_HINT", false)) {
            pa.c("MainActivity:ShowRecoveryDialog");
            this.f0 = true;
            this.e.y(false);
            this.f.a.edit().putBoolean("GUIDE_FLAG", true).apply();
            U(getString(R.string.debig_app), String.format(getString(R.string.crash_warning_applogize), getString(R.string.app_name)), getString(R.string.ok), null);
        }
        Uri data = getIntent().getData();
        if (data == null || data.toString().toLowerCase().matches(".*taaghche.(ir|com)/?")) {
            Intent intent = getIntent();
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra != null && (string = bundleExtra.getString("target_url")) != null) {
                Bundle bundle2 = new Bundle();
                Bundle bundleExtra2 = intent.getBundleExtra("al_applink_data");
                if (bundleExtra2 != null) {
                    bundle2 = new Bundle();
                    ComponentName componentNameResolveActivity = intent.resolveActivity(getPackageManager());
                    if (componentNameResolveActivity != null) {
                        bundle2.putString("class", componentNameResolveActivity.getShortClassName());
                    }
                    if (intent.getData() != null) {
                        bundle2.putString("inputURL", intent.getData().toString());
                    }
                    if (intent.getScheme() != null) {
                        bundle2.putString("inputURLScheme", intent.getScheme());
                    }
                    for (String str : bundleExtra2.keySet()) {
                        Object obj = bundleExtra2.get(str);
                        if (obj instanceof Bundle) {
                            Bundle bundle3 = (Bundle) obj;
                            for (String str2 : bundle3.keySet()) {
                                String strB = g61.b(bundle3.get(str2));
                                if (str.equals("referer_app_link")) {
                                    if (str2.equalsIgnoreCase("url")) {
                                        bundle2.putString("refererURL", strB);
                                    } else if (str2.equalsIgnoreCase("app_name")) {
                                        bundle2.putString("refererAppName", strB);
                                    } else if (str2.equalsIgnoreCase("package")) {
                                        bundle2.putString("sourceApplication", strB);
                                    }
                                }
                                bundle2.putString(str + "/" + str2, strB);
                            }
                        } else {
                            String strB2 = g61.b(obj);
                            if (str.equals("target_url")) {
                                Uri uri2 = Uri.parse(strB2);
                                bundle2.putString("targetURL", uri2.toString());
                                bundle2.putString("targetURLHost", uri2.getHost());
                            } else {
                                bundle2.putString(str, strB2);
                            }
                        }
                    }
                } else {
                    Uri data2 = intent.getData();
                    if (data2 != null) {
                        bundle2.putString("intentData", data2.toString());
                    }
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        for (String str3 : extras.keySet()) {
                            bundle2.putString(str3, g61.b(extras.get(str3)));
                        }
                    }
                }
                Context applicationContext = getApplicationContext();
                try {
                    int i4 = LocalBroadcastManager.MSG_EXEC_PENDING_BROADCASTS;
                    Method method = LocalBroadcastManager.class.getMethod("getInstance", Context.class);
                    Method method2 = LocalBroadcastManager.class.getMethod("sendBroadcast", Intent.class);
                    Object objInvoke = method.invoke(null, applicationContext);
                    Intent intent2 = new Intent("com.parse.bolts.measurement_event");
                    intent2.putExtra("event_name", "al_nav_in");
                    intent2.putExtra("event_args", bundle2);
                    method2.invoke(objInvoke, intent2);
                } catch (Exception unused) {
                }
                uri = Uri.parse(string);
            }
            if (uri != null && !ma0.m(uri.toString())) {
                this.f0 = true;
                qw0 qw0Var = new qw0();
                qw0Var.setArguments(qw0.Q2(uri.toString()));
                MyBookApplication.k(new mu1(this, qw0Var, i2));
            }
        } else {
            this.f0 = true;
            final qw0 qw0Var2 = new qw0();
            qw0Var2.setArguments(qw0.Q2(data.toString()));
            MyBookApplication.k(new Runnable() { // from class: vy1
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity mainActivity = this.a;
                    qw0 qw0Var3 = qw0Var2;
                    int i5 = MainActivity.s0;
                    mainActivity.V(qw0Var3);
                }
            });
        }
        if (getIntent().getIntExtra("FIRST_FRAGMENT", -1) != -1) {
            MyBookApplication.k(new dx(this, i2));
        }
        ay1 ay1Var = new ay1(this);
        int i5 = hc.d;
        int i6 = at3.a;
        String strK = us3.k(this);
        at3.b(strK, "applicationId");
        com.facebook.c.b().execute(new gc(getApplicationContext(), strK, ay1Var));
        if (!this.f0 && MyBookApplication.q && this.f.a.getBoolean("NEW_FEATURES_INDICATOR", false)) {
            pa.c("MainActivity::showNewFeaturesDialog");
            this.f0 = true;
            MyBookApplication.k(new qy1(this, i3));
        }
        this.a.b.q(new fz1(this));
        this.g0 = findViewById(R.id.currencyPanel);
        this.h0 = (Button) findViewById(R.id.currencyPanelArzBtn);
        Button button = (Button) findViewById(R.id.currencyPanelRialBtn);
        this.h0.setOnClickListener(new xx(this, i2));
        button.setOnClickListener(new lg3(this, i2));
        if (!this.g.f() && this.g.e()) {
            pa.c("MainActivity::showCurrencyPanel");
            this.g0.setVisibility(0);
            this.h0.setText(this.g.d());
        }
        this.a.b.K(new hz1(this));
        this.i0 = new lu(this, this.p0, this.a);
        c1();
        this.X = new mm2(this, this.a);
        ChooseProfileAvatarViewModel chooseProfileAvatarViewModel = (ChooseProfileAvatarViewModel) new ViewModelProvider(this).get(ChooseProfileAvatarViewModel.class);
        chooseProfileAvatarViewModel.getClass();
        if (wv2.m() && wv2.l()) {
            chooseProfileAvatarViewModel.a(new v20(chooseProfileAvatarViewModel));
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashSet, java.util.Set<ir.taaghche.core.session.ConnectivityMonitor$a>] */
    @Override // ir.taaghche.player.ui.activity.AudioPlayerActivity, ir.taaghche.generics.base.MservicesActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        um1 um1Var;
        super.onDestroy();
        this.o0.a();
        ((he0) this.a.c).a0(this);
        this.f.i();
        q0().delete();
        bz0 bz0Var = this.l0;
        if (bz0Var != null) {
            ConnectivityMonitor connectivityMonitor = bz0Var.r0;
            if (connectivityMonitor != null) {
                connectivityMonitor.c.remove(bz0Var);
                try {
                    bz0Var.h.unregisterReceiver(bz0Var.r0);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                bz0Var.r0 = null;
            }
            mq2 mq2Var = this.l0.v0;
            if (mq2Var != null) {
                jp2 jp2Var = mq2Var.j;
                if (jp2Var != null) {
                    jp2Var.i.a();
                }
                yp2 yp2Var = mq2Var.k;
                if (yp2Var != null) {
                    yp2Var.c.a();
                }
                db3 db3Var = mq2Var.i;
                if (db3Var == null || (um1Var = db3Var.c) == null) {
                    return;
                }
                st0.a(um1Var);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data != null && !data.toString().toLowerCase().matches(".*taaghche.(ir|com)/?")) {
            qw0 qw0Var = new qw0();
            qw0Var.setArguments(qw0.Q2(data.toString()));
            V(qw0Var);
        }
        int intExtra = intent.getIntExtra("FIRST_FRAGMENT", -1);
        if (intExtra == 1004) {
            jp jpVarDeserialize = jp.deserialize(intent.getExtras());
            if (jpVarDeserialize.isAudioBook() && jpVarDeserialize.getDefaultTab() == 2) {
                return;
            }
            I0(jpVarDeserialize, null);
            return;
        }
        if (intExtra == 1018) {
            pk0 pk0VarDeserialize = pk0.deserialize(intent.getExtras());
            int intExtra2 = intent.getIntExtra("NOTIFY_ID", -1);
            l0(pk0VarDeserialize, null, true);
            d92 d92VarY = ((he0) this.a.c).y(intExtra2);
            if (d92VarY != null) {
                he0 he0Var = (he0) this.a.c;
                synchronized (he0Var) {
                    d92VarY.setSeen(true);
                    he0Var.N(d92VarY, null);
                }
            }
            f5 f5VarA = f5.a(this);
            getString(R.string.notif);
            getString(R.string.notif_opend);
            f5VarA.getClass();
            return;
        }
        if (intExtra == 1022) {
            hr3 hr3Var = new hr3();
            Bundle bundle = new Bundle();
            bundle.putString("UPDATE_MSG", null);
            bundle.putString("UPDATE_URL", null);
            hr3Var.setArguments(bundle);
            hr3Var.show(getSupportFragmentManager(), (String) null);
            return;
        }
        if (intExtra != 1048) {
            return;
        }
        this.i.e(new cu2());
        ReminderAlarmService.a aVar = ReminderAlarmService.f;
        Intent intent2 = new Intent(this, (Class<?>) ReminderAlarmService.class);
        intent2.setAction("ActionRemoveAlarm");
        ReminderAlarmService.f.a(this, intent2);
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.c0 = true;
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (iArr.length == 0 && i2 == 1115) {
            this.f.m("LOCATION_PREF", true);
            this.i.d(new cg2(-1));
            return;
        }
        if (i2 == 1115) {
            this.i.d(new wy());
            if (iArr.length <= 0 || iArr[0] != 0) {
                this.f.m("LOCATION_PREF", true);
                this.i.d(new cg2(-1));
                return;
            } else {
                this.f.m("LOCATION_PREF", false);
                this.i.d(new cg2(0));
                return;
            }
        }
        if (i2 != 1122) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            this.f.m("READ_EXTERNAL_STORAGE_PREF", true);
            return;
        }
        this.f.m("READ_EXTERNAL_STORAGE_PREF", false);
        try {
            startActivityForResult(new Intent("android.intent.action.GET_CONTENT").setType("image/*"), 9162);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this, R.string.crop__pick_error, 0).show();
        }
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.c0 = false;
        ((he0) this.a.c).I(this);
    }

    public final Intent p0(Intent intent) throws Exception {
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(intent, 0);
        if (!listQueryIntentActivities.isEmpty()) {
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && !activityInfo.packageName.equals(getPackageName())) {
                    Intent intent2 = (Intent) intent.clone();
                    intent2.setPackage(resolveInfo.activityInfo.packageName);
                    ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                    intent2.setClassName(activityInfo2.packageName, activityInfo2.name);
                    arrayList.add(intent2);
                }
            }
            if (!arrayList.isEmpty()) {
                Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(0), getString(R.string.open_link_with));
                intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                return intentCreateChooser;
            }
        }
        throw new Exception();
    }

    public final File q0() {
        if (this.d0 == null) {
            this.d0 = new File(getFilesDir().getPath() + "/cropped");
        }
        if (!this.d0.exists()) {
            this.f.i();
        }
        return this.d0;
    }

    @Override // defpackage.zf1
    public final SlidingUpPanelLayout r() {
        return this.G;
    }

    public final String r0(List<VersionFeature> list) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (VersionFeature versionFeature : list) {
            sb.append(z ? "" : "<br/><br/>");
            sb.append("<font color='#199693'><b><big>");
            sb.append(getString(R.string.version));
            sb.append(" ");
            sb.append(tf3.a(versionFeature.version));
            sb.append("</big></b></font><br/>");
            for (String str : versionFeature.features) {
                sb.append("   • ");
                sb.append(str);
                sb.append("<br/>");
            }
            z = false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) sb);
        StringBuilder sbA = p12.a("<br/><br/><small>");
        sbA.append(getString(R.string.new_features_footer));
        sbA.append("</small></font>");
        sb2.append(sbA.toString());
        return sb2.toString();
    }

    public final void s0(jp jpVar) {
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            gh2Var.c("ply_gift_select", new Bundle());
        }
        if (!wv2.m()) {
            defpackage.d.c(this, R.string.network_error, null, null, null);
            return;
        }
        f fVar = new f(jpVar);
        if (!wv2.l()) {
            w(fVar);
            return;
        }
        g gVar = new g(jpVar);
        super.X(true, null, new m90(gVar, 2));
        this.X.a(new nm2("", 3, jpVar.getId(), jpVar.getRefId(), !this.j0, this.g.e()), true, gVar);
    }

    @Override // defpackage.yf1
    public final void t(String str, String str2, tc2 tc2Var, p62.d<uc2> dVar) {
        mw3 mw3Var = new mw3();
        mw3Var.setArguments(mw3.R2(str, str2, tc2Var));
        mw3Var.H = dVar;
        V(mw3Var);
    }

    public final void t0() {
        c72 c72Var = this.h.a;
        c72Var.getClass();
        c72Var.b = "";
        this.e.s(null, 0L);
        this.e.x(null);
        this.e.p(g1.LoggedOutState());
        this.d.e(true);
    }

    @Override // defpackage.pi3
    public final void u(int i2) {
        Intent intent = new Intent(getApplicationContext(), (Class<?>) EpubReaderActivity.class);
        intent.putExtra("id", i2);
        startActivity(intent);
    }

    public final void u0(String str) {
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            str = th3.a("http://", str);
        }
        Uri uri = Uri.parse(str);
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
        builder.setToolbarColor(ContextCompat.getColor(this, R.color.white));
        builder.setSecondaryToolbarColor(ContextCompat.getColor(this, R.color.gray_light));
        builder.build().launchUrl(this, uri);
    }

    @Override // defpackage.pi3
    public final void v(int i2) {
        Intent intent = new Intent(getApplicationContext(), (Class<?>) NewPDFReaderActivity.class);
        intent.putExtra("id", i2);
        startActivity(intent);
    }

    public final void v0(jp jpVar, boolean z) {
        super.W();
        this.a.b.j0(new tc2("", !z ? 1 : 0, jpVar.getId(), jpVar.getRefId(), !this.j0, this.g.e(), qk3.b().id()), true, new gz1(this, z, jpVar));
    }

    @Override // defpackage.pi3
    public final void w(vv1 vv1Var) {
        lt2 lt2Var = new lt2();
        lt2Var.j = vv1Var;
        lt2Var.show(getSupportFragmentManager(), "");
    }

    public final View w0() {
        return findViewById(R.id.flSlideUpContentFragment);
    }

    @Override // defpackage.pi3
    public final void x(String str, String str2, tc2 tc2Var, p62.d<uc2> dVar) {
        mw3 mw3Var = new mw3();
        mw3Var.setArguments(mw3.R2(str, str2, tc2Var));
        mw3Var.H = dVar;
        V(mw3Var);
    }

    public final void x0(boolean z, boolean z2) {
        this.g.h(z);
        xx2 xx2Var = this.g;
        xx2Var.getClass();
        if (xx2.b == null) {
            xx2.b = xx2Var.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        z6.b(xx2.b, "PREF_IS_RESTRICTED_CONFIGED", true);
        this.g0.setVisibility(8);
        if (z2) {
            U(null, getResources().getString(R.string.restricted_config_msg), getResources().getString(R.string.ok), null);
        }
        this.i.d(new wy());
    }

    public final void y0(String str) {
        try {
            g51 g51Var = defpackage.l.g;
            if (g51Var != null) {
                Bundle bundle = new Bundle();
                bundle.putString("tab", str);
                g51Var.c("tg_click_tab", bundle);
            }
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
        }
    }

    public final void z0(ry0 ry0Var) {
        if (ry0Var == null) {
            this.Z = new ry0();
        } else {
            this.Z = ry0Var;
        }
    }
}

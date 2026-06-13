package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.ViewKt;
import com.google.android.material.card.MaterialCardView;
import io.realm.l;
import io.realm.log.RealmLog;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.LayoutHeaderShortcutTagBinding;
import ir.mservices.mybook.databinding.LayoutReadingTimeBinding;
import ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel;
import ir.mservices.presentation.components.expandableLayout.ExpandableLayout;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class mq2 extends LinearLayout implements oo2 {
    public static final /* synthetic */ int l = 0;
    public AudioPlayerActivity a;
    public LayoutReadingTimeBinding b;
    public LayoutHeaderShortcutTagBinding c;
    public ReadingTimeViewModel d;
    public LayoutReadingTimeNoConnectionBinding e;
    public um1 f;
    public ReadingDeskViewModel g;
    public ReadingReportViewModel h;
    public db3 i;
    public jp2 j;
    public yp2 k;

    public mq2(AudioPlayerActivity audioPlayerActivity, ReadingTimeViewModel readingTimeViewModel, ReadingDeskViewModel readingDeskViewModel, ReadingReportViewModel readingReportViewModel) {
        kb.f(audioPlayerActivity, "parentActivity");
        kb.f(readingTimeViewModel, "readingTimeViewModel");
        kb.f(readingDeskViewModel, "readingDeskViewModel");
        kb.f(readingReportViewModel, "readingReportViewModel");
        new LinkedHashMap();
        super(audioPlayerActivity);
        setParentActivity(audioPlayerActivity);
        this.d = readingTimeViewModel;
        this.g = readingDeskViewModel;
        this.h = readingReportViewModel;
    }

    private final bz0 getParentFragment() {
        Fragment fragmentFindFragment = ViewKt.findFragment(this);
        kb.d(fragmentFindFragment, "null cannot be cast to non-null type ir.mservices.mybook.fragments.FirstPageFragment");
        return (bz0) fragmentFindFragment;
    }

    @Override // defpackage.oo2
    public final void a(jp jpVar) {
        kb.f(jpVar, "book");
        if (!wv2.m()) {
            getParentActivity().a(getParentActivity().getResources().getString(R.string.remove_from_read_offline_error), null);
            return;
        }
        getParentActivity().W();
        ReadingTimeViewModel readingTimeViewModel = this.d;
        if (readingTimeViewModel != null) {
            AudioPlayerActivity parentActivity = getParentActivity();
            int id = jpVar.getId();
            kb.f(parentActivity, "parentActivity");
            readingTimeViewModel.c.T(id, new oq2(parentActivity, readingTimeViewModel, id));
        }
    }

    @Override // defpackage.oo2
    public final void b(b60 b60Var, boolean z) {
        if (!wv2.m()) {
            getParentActivity().a(getParentActivity().getResources().getString(R.string.network_error), null);
            return;
        }
        if (this.d != null) {
            AudioPlayerActivity parentActivity = getParentActivity();
            kb.d(parentActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
            MainActivity mainActivity = (MainActivity) parentActivity;
            if (z) {
                mainActivity.Y0(b60Var);
            } else {
                mainActivity.X0(b60Var.bookId, b60Var.bookCoverUri, b60Var.bookType);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r11 = this;
            ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding r0 = r11.e
            r1 = 1
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            if (r0 == 0) goto L1b
            int r4 = r11.indexOfChild(r0)
            if (r4 == r2) goto L15
            r4 = 1
            goto L16
        L15:
            r4 = 0
        L16:
            if (r4 == 0) goto L1b
            r11.removeView(r0)
        L1b:
            r0 = 2
            int[] r4 = new int[r0]
            ir.mservices.mybook.databinding.LayoutReadingTimeBinding r5 = r11.b
            if (r5 == 0) goto L2b
            com.google.android.material.card.MaterialCardView r5 = r5.getRoot()
            if (r5 == 0) goto L2b
            r5.getLocationOnScreen(r4)
        L2b:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r11.getParentActivity()
            int r5 = defpackage.qk2.i(r5)
            r1 = r4[r1]
            float r1 = (float) r1
            ir.mservices.mybook.databinding.LayoutReadingTimeBinding r4 = r11.b
            if (r4 == 0) goto L45
            com.google.android.material.card.MaterialCardView r4 = r4.getRoot()
            if (r4 == 0) goto L45
            int r4 = r4.getHeight()
            goto L46
        L45:
            r4 = 0
        L46:
            ir.mservices.mybook.databinding.LayoutReadingTimeBinding r6 = r11.b
            r7 = 0
            if (r6 == 0) goto L62
            com.google.android.material.card.MaterialCardView r6 = r6.getRoot()
            if (r6 == 0) goto L62
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            boolean r8 = r6 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L5c
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            goto L5d
        L5c:
            r6 = r7
        L5d:
            if (r6 == 0) goto L62
            int r6 = r6.bottomMargin
            goto L63
        L62:
            r6 = 0
        L63:
            ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding r8 = r11.e
            if (r8 == 0) goto L72
            androidx.constraintlayout.widget.ConstraintLayout r8 = r8.getRoot()
            if (r8 == 0) goto L72
            int r8 = r8.getHeight()
            goto L73
        L72:
            r8 = 0
        L73:
            android.content.res.Resources r9 = r11.getResources()
            r10 = 2131166718(0x7f0705fe, float:1.794769E38)
            float r9 = r9.getDimension(r10)
            float r5 = (float) r5
            float r5 = r5 - r1
            float r1 = (float) r4
            float r5 = r5 - r1
            float r1 = (float) r6
            float r5 = r5 - r1
            float r5 = r5 - r9
            float r1 = (float) r8
            float r5 = r5 - r1
            int r1 = (int) r5
            int r1 = r1 / r0
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r0.<init>(r2, r2)
            if (r1 <= 0) goto L94
            r0.setMargins(r3, r1, r3, r1)
            goto L99
        L94:
            r1 = 36
            r0.setMargins(r3, r1, r3, r1)
        L99:
            ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding r1 = r11.e
            if (r1 == 0) goto La2
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.getRoot()
            goto La3
        La2:
            r1 = r7
        La3:
            if (r1 != 0) goto La6
            goto La9
        La6:
            r1.setLayoutParams(r0)
        La9:
            ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding r0 = r11.e
            if (r0 == 0) goto Lb2
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            goto Lb3
        Lb2:
            r0 = r7
        Lb3:
            r11.addView(r0)
            bz0 r0 = r11.getParentFragment()
            ir.mservices.mybook.databinding.LayoutReadingTimeNoConnectionBinding r1 = r11.e
            if (r1 == 0) goto Lc2
            androidx.constraintlayout.widget.ConstraintLayout r7 = r1.getRoot()
        Lc2:
            r0.d3(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq2.c():void");
    }

    public final void d() {
        MaterialCardView root;
        if (f()) {
            e();
            return;
        }
        jq2 jq2Var = new jq2(this, null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(150L, jq2Var, null), 3);
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        if (layoutReadingTimeBinding == null || (root = layoutReadingTimeBinding.getRoot()) == null) {
            return;
        }
        ((ExpandableLayout) root.findViewById(R.id.readingDeskExpandableContainer)).b(true);
        AppCompatImageView appCompatImageView = (AppCompatImageView) root.findViewById(R.id.imgDeskCollapseIcon);
        kb.e(appCompatImageView, "it.imgDeskCollapseIcon");
        k(appCompatImageView, true);
        ((ExpandableLayout) root.findViewById(R.id.readingReportExpandableContainer)).b(false);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) root.findViewById(R.id.imgReportCollapseIcon);
        kb.e(appCompatImageView2, "it.imgReportCollapseIcon");
        k(appCompatImageView2, false);
    }

    public final void e() {
        MaterialCardView root;
        if (h()) {
            d();
            return;
        }
        kq2 kq2Var = new kq2(this, null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(150L, kq2Var, null), 3);
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        if (layoutReadingTimeBinding == null || (root = layoutReadingTimeBinding.getRoot()) == null) {
            return;
        }
        ((ExpandableLayout) root.findViewById(R.id.readingReportExpandableContainer)).b(true);
        AppCompatImageView appCompatImageView = (AppCompatImageView) root.findViewById(R.id.imgReportCollapseIcon);
        kb.e(appCompatImageView, "it.imgReportCollapseIcon");
        k(appCompatImageView, true);
        ((ExpandableLayout) root.findViewById(R.id.readingDeskExpandableContainer)).b(false);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) root.findViewById(R.id.imgDeskCollapseIcon);
        kb.e(appCompatImageView2, "it.imgDeskCollapseIcon");
        k(appCompatImageView2, false);
    }

    public final boolean f() {
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        kb.c(layoutReadingTimeBinding);
        return ((ExpandableLayout) layoutReadingTimeBinding.getRoot().findViewById(R.id.readingDeskExpandableContainer)).a();
    }

    public final boolean g() {
        View viewFindViewById = findViewById(R.id.cvReadingTimeRoot);
        if ((viewFindViewById != null ? viewFindViewById.getParent() : null) == null) {
            View viewFindViewById2 = findViewById(R.id.readingTimeShortcutRoot);
            if ((viewFindViewById2 != null ? viewFindViewById2.getParent() : null) == null) {
                return false;
            }
        }
        return true;
    }

    public final AudioPlayerActivity getParentActivity() {
        AudioPlayerActivity audioPlayerActivity = this.a;
        if (audioPlayerActivity != null) {
            return audioPlayerActivity;
        }
        kb.m("parentActivity");
        throw null;
    }

    public final LayoutReadingTimeBinding getReadingTimeBinding() {
        return this.b;
    }

    public final ReadingTimeViewModel getReadingTimeViewModel() {
        return this.d;
    }

    public final LayoutHeaderShortcutTagBinding getShortcutBinding() {
        return this.c;
    }

    public final boolean h() {
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        kb.c(layoutReadingTimeBinding);
        return ((ExpandableLayout) layoutReadingTimeBinding.getRoot().findViewById(R.id.readingReportExpandableContainer)).a();
    }

    public final void i() {
        ConstraintLayout root;
        LayoutReadingTimeNoConnectionBinding layoutReadingTimeNoConnectionBinding = this.e;
        if (layoutReadingTimeNoConnectionBinding != null && (root = layoutReadingTimeNoConnectionBinding.getRoot()) != null) {
            if (wv2.m()) {
                if (indexOfChild(root) != -1) {
                    removeView(root);
                }
            } else {
                if (!(indexOfChild(root) != -1)) {
                    c();
                }
            }
        }
        jp2 jp2Var = this.j;
        if (jp2Var != null) {
            if (wv2.m()) {
                jp2Var.s();
                jp2Var.b.f();
            } else {
                jp2Var.t();
            }
        }
        yp2 yp2Var = this.k;
        if (yp2Var != null) {
            yp2Var.d();
            yp2Var.e();
        }
        db3 db3Var = this.i;
        if (db3Var != null) {
            db3Var.d.clear();
            db3Var.b();
        }
    }

    public final void j() {
        ConstraintLayout root;
        MaterialCardView root2;
        MaterialCardView materialCardView;
        ConstraintLayout root3;
        View viewFindViewById;
        jp2 jp2Var = this.j;
        if (jp2Var != null) {
            jp2Var.v();
        }
        yp2 yp2Var = this.k;
        if (yp2Var != null) {
            yp2Var.h();
        }
        db3 db3Var = this.i;
        if (db3Var != null) {
            mc mcVarB = qk3.b();
            LayoutHeaderShortcutTagBinding shortcutBinding = db3Var.a.getShortcutBinding();
            if (shortcutBinding != null && (root3 = shortcutBinding.getRoot()) != null && (viewFindViewById = root3.findViewById(R.id.categoryTagsTopSeparator)) != null) {
                viewFindViewById.setBackgroundColor(mcVarB.r1(db3Var.a.getContext()));
            }
        }
        if (this.b == null) {
            qk3.b().l0(getContext());
            return;
        }
        int iL0 = f() ? qk3.b().l0(getContext()) : qk3.b().w1(getContext());
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        if (layoutReadingTimeBinding != null && (root2 = layoutReadingTimeBinding.getRoot()) != null && (materialCardView = (MaterialCardView) root2.findViewById(R.id.cvReadingTimeRoot)) != null) {
            materialCardView.setCardBackgroundColor(iL0);
        }
        LayoutReadingTimeNoConnectionBinding layoutReadingTimeNoConnectionBinding = this.e;
        if (layoutReadingTimeNoConnectionBinding == null || (root = layoutReadingTimeNoConnectionBinding.getRoot()) == null) {
            return;
        }
        if (indexOfChild(root) != -1) {
            root.setBackgroundColor(qk3.b().S1(getContext()));
            ImageView imageView = (ImageView) root.findViewById(R.id.icon);
            if (imageView != null) {
                mc mcVarB2 = qk3.b();
                getContext();
                imageView.setImageResource(mcVarB2.h0());
            }
            TextView textView = (TextView) root.findViewById(R.id.title);
            if (textView != null) {
                textView.setTextColor(qk3.b().Q1(getContext()));
            }
        }
    }

    public final void k(AppCompatImageView appCompatImageView, boolean z) {
        if (z) {
            appCompatImageView.animate().rotation(-90.0f).setDuration(300L).setListener(new i7());
        } else {
            appCompatImageView.animate().rotation(0.0f).setDuration(300L).setListener(new j7());
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MaterialCardView root;
        carbon.widget.LinearLayout linearLayout;
        MaterialCardView root2;
        carbon.widget.LinearLayout linearLayout2;
        MaterialCardView root3;
        ShimmerFrameLayout shimmerFrameLayout;
        MaterialCardView root4;
        ConstraintLayout root5;
        super.onAttachedToWindow();
        if (g()) {
            return;
        }
        setOrientation(1);
        int i = 0;
        this.c = LayoutHeaderShortcutTagBinding.inflate(LayoutInflater.from(getContext()), this, false);
        this.b = LayoutReadingTimeBinding.inflate(LayoutInflater.from(getContext()), this, false);
        this.e = LayoutReadingTimeNoConnectionBinding.inflate(LayoutInflater.from(getContext()), this, false);
        LayoutHeaderShortcutTagBinding layoutHeaderShortcutTagBinding = this.c;
        if (layoutHeaderShortcutTagBinding != null && (root5 = layoutHeaderShortcutTagBinding.getRoot()) != null) {
            if (indexOfChild(root5) != -1) {
                removeView(root5);
            }
            LayoutHeaderShortcutTagBinding layoutHeaderShortcutTagBinding2 = this.c;
            addView(layoutHeaderShortcutTagBinding2 != null ? layoutHeaderShortcutTagBinding2.getRoot() : null);
        }
        db3 db3Var = new db3(this);
        this.i = db3Var;
        db3Var.b();
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.b;
        if (layoutReadingTimeBinding != null && (root4 = layoutReadingTimeBinding.getRoot()) != null) {
            if (indexOfChild(root4) != -1) {
                removeView(root4);
            }
            addView(root4);
        }
        ReadingDeskViewModel readingDeskViewModel = this.g;
        this.j = readingDeskViewModel != null ? new jp2(this, readingDeskViewModel) : null;
        ReadingReportViewModel readingReportViewModel = this.h;
        this.k = readingReportViewModel != null ? new yp2(this, readingReportViewModel) : null;
        jp2 jp2Var = this.j;
        if (jp2Var != null) {
            jp2Var.i.b(jp2Var.b.k.b(wj0.class).a(new rp2(jp2Var)));
            jp2Var.i.b(jp2Var.b.k.b(pj0.class).a(new kp2(jp2Var)));
            qk3.a().observe(jp2Var.a.getParentActivity(), new gp2(jp2Var, i));
            jp2Var.i.b(jp2Var.b.k.b(ne3.class).a(new pp2(jp2Var)));
            jp2Var.i.b(jp2Var.b.k.c(pq0.class).a(new np2(jp2Var)));
            jp2Var.i.b(jp2Var.b.k.c(yn.class).a(new mp2(jp2Var)));
            jp2Var.i.b(jp2Var.b.k.b(rm.class).a(new lp2(jp2Var)));
            jp2Var.i.b(jp2Var.b.k.b(mv2.class).a(new op2(jp2Var)));
        }
        jp2 jp2Var2 = this.j;
        if (jp2Var2 != null) {
            ArrayList<jp> arrayListJ = jp2Var2.j();
            jp2Var2.h = arrayListJ;
            if (arrayListJ.size() > 0) {
                jp2Var2.k();
                jp2Var2.u();
                if (wv2.m()) {
                    jp2Var2.s();
                    jp2Var2.b.f();
                }
                if (jp2Var2.h == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                if (!r5.isEmpty()) {
                    jp2Var2.i();
                } else {
                    jp2Var2.h(jp2Var2.b.e());
                }
            } else {
                jp2Var2.b.f();
                ArrayList<jp> arrayList = new ArrayList<>();
                for (int i2 = 0; i2 < 10; i2++) {
                    jp jpVar = new jp();
                    jpVar.setTitle("shimmer");
                    arrayList.add(jpVar);
                }
                jp2Var2.h = arrayList;
                jp2Var2.k();
                nk0 nk0Var = jp2Var2.j;
                if (nk0Var != null) {
                    nk0Var.h = true;
                }
                LayoutReadingTimeBinding readingTimeBinding = jp2Var2.a.getReadingTimeBinding();
                if (readingTimeBinding != null && (root3 = readingTimeBinding.getRoot()) != null && (shimmerFrameLayout = (ShimmerFrameLayout) root3.findViewById(R.id.deskShimmerContainer)) != null) {
                    shimmerFrameLayout.d();
                }
            }
        }
        yp2 yp2Var = this.k;
        if (yp2Var != null) {
            yp2Var.c.b(yp2Var.b.h.c(pq0.class).a(new cq2(yp2Var)));
            n70 n70Var = yp2Var.c;
            ot0 ot0VarC = yp2Var.b.h.c(eu2.class);
            ot0VarC.b.f = true;
            n70Var.b(ot0VarC.a(new aq2(yp2Var)));
            n70 n70Var2 = yp2Var.c;
            ot0 ot0VarC2 = yp2Var.b.h.c(cu2.class);
            ot0VarC2.b.f = true;
            n70Var2.b(ot0VarC2.a(new dq2(yp2Var)));
        }
        yp2 yp2Var2 = this.k;
        if (yp2Var2 != null) {
            ReadingReportViewModel readingReportViewModel2 = yp2Var2.b;
            Application application = readingReportViewModel2.i;
            kb.f(application, "context");
            if (!application.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyReminderInitiated", false)) {
                uu2 uu2Var = new uu2();
                uu2Var.setId(0);
                uu2Var.setTitle(uu2.INITIATE_TITLE);
                uu2Var.setHour(20);
                uu2Var.setMinute(0);
                uu2Var.setRepeating(false);
                he0 he0Var = readingReportViewModel2.d;
                synchronized (he0Var) {
                    try {
                        l lVarB = he0Var.a.b();
                        try {
                            lVarB.beginTransaction();
                            try {
                                lVarB.m0(uu2.class);
                                lVarB.k0(uu2Var);
                                lVarB.g();
                                lVarB.close();
                            } catch (Throwable th) {
                                if (lVarB.N()) {
                                    lVarB.a();
                                } else {
                                    RealmLog.b("Could not cancel transaction, not currently in a transaction.", new Object[0]);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            if (lVarB != null) {
                                try {
                                    lVarB.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                    }
                }
                Application application2 = readingReportViewModel2.i;
                kb.f(application2, "context");
                application2.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderInitiated", true).apply();
            }
            zp2 zp2Var = new zp2(yp2Var2, readingReportViewModel2);
            if (wv2.m()) {
                v9 v9Var = readingReportViewModel2.c;
                xa2<ox2<su2>> xa2VarD = v9Var.b.i().d();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                xa2VarD.i().d(v5.a()).h(c23.c).f(new x9(v9Var.c, v9Var.a.getApplicationContext(), zp2Var));
            }
            yp2Var2.d();
            yp2Var2.e();
        }
        bz0 parentFragment = getParentFragment();
        ConnectivityMonitor connectivityMonitor = parentFragment.r0;
        if (connectivityMonitor == null) {
            connectivityMonitor.c.add(parentFragment);
            parentFragment.h.registerReceiver(parentFragment.r0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding2 = this.b;
        int i3 = 6;
        if (layoutReadingTimeBinding2 != null && (root2 = layoutReadingTimeBinding2.getRoot()) != null && (linearLayout2 = (carbon.widget.LinearLayout) root2.findViewById(R.id.llReadingReportContainer)) != null) {
            linearLayout2.setOnClickListener(new xo(this, i3));
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding3 = this.b;
        if (layoutReadingTimeBinding3 != null && (root = layoutReadingTimeBinding3.getRoot()) != null && (linearLayout = (carbon.widget.LinearLayout) root.findViewById(R.id.llReadingDeskContainer)) != null) {
            linearLayout.setOnClickListener(new tq1(this, i3));
        }
        j();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (wv2.m()) {
            return;
        }
        bz0 parentFragment = getParentFragment();
        parentFragment.k.post(new xy0(parentFragment, 5));
        if (getParentFragment().X2() > 1) {
            getParentFragment().n3();
        }
        post(new xy0(this, 4));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (wv2.m()) {
            return;
        }
        xs2 xs2Var = new xs2();
        int i5 = 1;
        if (getParentFragment().X2() > 1 || xs2Var.a) {
            return;
        }
        post(new rf(this, xs2Var, i5));
    }

    public final void setParentActivity(AudioPlayerActivity audioPlayerActivity) {
        kb.f(audioPlayerActivity, "<set-?>");
        this.a = audioPlayerActivity;
    }

    public final void setReadingTimeBinding(LayoutReadingTimeBinding layoutReadingTimeBinding) {
        this.b = layoutReadingTimeBinding;
    }

    public final void setReadingTimeViewModel(ReadingTimeViewModel readingTimeViewModel) {
        this.d = readingTimeViewModel;
    }

    public final void setShortcutBinding(LayoutHeaderShortcutTagBinding layoutHeaderShortcutTagBinding) {
        this.c = layoutHeaderShortcutTagBinding;
    }

    public mq2(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet);
    }

    public mq2(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet, i);
    }
}

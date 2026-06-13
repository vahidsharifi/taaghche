package ir.mservices.mybook.readingtime.viewmodel;

import android.app.Application;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.ab2;
import defpackage.b60;
import defpackage.bg;
import defpackage.c23;
import defpackage.c61;
import defpackage.cp1;
import defpackage.cp2;
import defpackage.dk2;
import defpackage.dp2;
import defpackage.dy0;
import defpackage.ed3;
import defpackage.eg3;
import defpackage.fd3;
import defpackage.fm1;
import defpackage.fp2;
import defpackage.g60;
import defpackage.gd3;
import defpackage.gp1;
import defpackage.he0;
import defpackage.hy;
import defpackage.j50;
import defpackage.jp;
import defpackage.kb;
import defpackage.kx3;
import defpackage.ly2;
import defpackage.m21;
import defpackage.m62;
import defpackage.oi3;
import defpackage.oj0;
import defpackage.om;
import defpackage.ox2;
import defpackage.pa;
import defpackage.qo2;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.s51;
import defpackage.s6;
import defpackage.sk;
import defpackage.sp2;
import defpackage.t51;
import defpackage.t6;
import defpackage.tl1;
import defpackage.tx;
import defpackage.u73;
import defpackage.v5;
import defpackage.v9;
import defpackage.vr2;
import defpackage.w61;
import defpackage.w8;
import defpackage.wj0;
import defpackage.wv2;
import defpackage.xa2;
import defpackage.zn;
import io.realm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ReadingDeskViewModel extends sk {
    public final v9 c;
    public final he0 d;
    public final w8 e;
    public final oi3 f;
    public final rm0 g;
    public final om h;
    public final g60 i;
    public final kx3 j;
    public final rt0 k;
    public boolean l;
    public String m;
    public final ArrayList<tl1> n;
    public gp1 o;
    public gp1 p;
    public long q;

    public final class a extends t51<dp2> {
        public a() {
            super(ReadingDeskViewModel.this.e, ReadingDeskViewModel.this.i, ReadingDeskViewModel.this.j, true);
        }

        @Override // defpackage.t51
        public final void a() {
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            ReadingDeskViewModel.this.k.d(new wj0(false, 0));
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            tl1 next;
            dp2 dp2Var = (dp2) s51Var;
            ReadingDeskViewModel.this.l = dp2Var.getHasMore();
            ReadingDeskViewModel.this.m = dp2Var.getNextOffset();
            ReadingDeskViewModel.this.q = dp2Var.getSubscriptionExpirationTime();
            ReadingDeskViewModel.this.n.addAll(dp2Var.getItems());
            ReadingDeskViewModel readingDeskViewModel = ReadingDeskViewModel.this;
            if (readingDeskViewModel.l) {
                readingDeskViewModel.f();
                return;
            }
            if (dp2Var.getTotalItems() == ReadingDeskViewModel.this.n.size()) {
                ReadingDeskViewModel readingDeskViewModel2 = ReadingDeskViewModel.this;
                List<jp> listI = readingDeskViewModel2.d.i();
                if (!listI.isEmpty()) {
                    for (jp jpVar : listI) {
                        ArrayList<tl1> arrayList = readingDeskViewModel2.n;
                        int id = jpVar.getId();
                        kb.f(arrayList, FirebaseAnalytics.Param.ITEMS);
                        Iterator<tl1> it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next.getBook().getId() == id) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next == null) {
                            readingDeskViewModel2.d.Q(jpVar.getId(), false);
                        }
                    }
                }
                for (tl1 tl1Var : readingDeskViewModel2.n) {
                    jp jpVarP = readingDeskViewModel2.d.p(tl1Var.getBook().getId());
                    if (jpVarP == null) {
                        jp jpVarA = readingDeskViewModel2.a(tl1Var.getBook().getId());
                        if (jpVarA == null) {
                            jpVarA = new jp();
                        }
                        jpVarA.setId(tl1Var.getBook().getId());
                        jpVarA.setOwnershipState(tl1Var.getStatus());
                        jpVarA.setRead(tl1Var.isRead());
                        jpVarA.setOnDesk(true);
                        jpVarA.setPinnedToDesk(tl1Var.isPinned());
                        jpVarA.setCreationTime(tl1Var.getCreationTime());
                        jpVarA.setLastActivityTime(tl1Var.getLastActivityTime());
                        jpVarA.setFinishTime(tl1Var.getFinishTime());
                        jpVarA.setFinishDate(tl1Var.getFinishDate());
                        List<qo2> rates = tl1Var.getBook().getRates();
                        kb.d(rates, "null cannot be cast to non-null type java.util.ArrayList<ir.taaghche.dataprovider.data.netobject.RateWrapper>{ kotlin.collections.TypeAliasesKt.ArrayList<ir.taaghche.dataprovider.data.netobject.RateWrapper> }");
                        jpVarA.setRates((ArrayList) rates);
                        List<bg> authors = tl1Var.getBook().getAuthors();
                        kb.d(authors, "null cannot be cast to non-null type java.util.ArrayList<ir.taaghche.dataprovider.data.netobject.AuthorWrapper>{ kotlin.collections.TypeAliasesKt.ArrayList<ir.taaghche.dataprovider.data.netobject.AuthorWrapper> }");
                        jpVarA.setAuthors((ArrayList) authors);
                        jpVarA.setTitle(tl1Var.getBook().getTitle());
                        jpVarA.setDescription(tl1Var.getBook().getDescription());
                        jpVarA.setPublisherID(tl1Var.getBook().getPublisherID());
                        jpVarA.setPrice(tl1Var.getBook().getPrice());
                        jpVarA.setNumberOfPages(tl1Var.getBook().getNumberOfPages());
                        jpVarA.setRating((float) tl1Var.getBook().getRating());
                        jpVarA.setBeforeOffPrice(tl1Var.getBook().getBeforeOffPrice());
                        jpVarA.setSubscriptionAvailable(tl1Var.getBook().getSubscriptionAvailable());
                        jpVarA.setType(tl1Var.getBook().getType());
                        jpVarA.setISBN(tl1Var.getBook().getISBN());
                        jpVarA.setPhysicalPrice(tl1Var.getBook().getPhysicalPrice());
                        jpVarA.setRtl(tl1Var.getBook().isRtl());
                        jpVarA.setPublisher(tl1Var.getBook().getPublisher());
                        jpVarA.setShowOverlay(tl1Var.getBook().getShowOverlay());
                        jpVarA.setHtmlDescription(tl1Var.getBook().getHtmlDescription());
                        jpVarA.setCoverUri(tl1Var.getBook().getCoverUri());
                        jpVarA.setShareUri(tl1Var.getBook().getShareUri());
                        jpVarA.setPublishDate(tl1Var.getBook().getPublishDate());
                        List<cp1> labels = tl1Var.getBook().getLabels();
                        if (!(labels == null || labels.isEmpty())) {
                            List<cp1> labels2 = tl1Var.getBook().getLabels();
                            ArrayList<w61> arrayList2 = new ArrayList<>();
                            for (cp1 cp1Var : labels2) {
                                w61 w61Var = new w61();
                                w61Var.setTagID(cp1Var.getTagID());
                                w61Var.setTag(cp1Var.getTag());
                                arrayList2.add(w61Var);
                            }
                            jpVarA.setLabels(arrayList2);
                        }
                        List<dy0> files = tl1Var.getBook().getFiles();
                        if (!(files == null || files.isEmpty())) {
                            List<dy0> files2 = tl1Var.getBook().getFiles();
                            ArrayList<zn> arrayList3 = new ArrayList<>();
                            for (dy0 dy0Var : files2) {
                                zn znVar = new zn();
                                znVar.setId(dy0Var.getId());
                                znVar.setSize(dy0Var.getSize());
                                znVar.setType(dy0Var.getType());
                                znVar.setSequenceNo(dy0Var.getSequenceNo());
                            }
                            jpVarA.setFiles(arrayList3);
                        }
                        List<tx> categories = tl1Var.getBook().getCategories();
                        if (!(categories == null || categories.isEmpty())) {
                            List<tx> categories2 = tl1Var.getBook().getCategories();
                            ArrayList<hy> arrayList4 = new ArrayList<>();
                            for (tx txVar : categories2) {
                                hy hyVar = new hy();
                                hyVar.id = txVar.getId();
                                hyVar.parent = txVar.getParent();
                                hyVar.title = txVar.getTitle();
                                arrayList4.add(hyVar);
                            }
                            jpVarA.setCategories(arrayList4);
                        }
                        if (jpVarA.getLastReadingTime() < tl1Var.getLastReadingTime()) {
                            jpVarA.setLastReadingTime(tl1Var.getLastReadingTime());
                        }
                        readingDeskViewModel2.h.a(jpVarA, true);
                        readingDeskViewModel2.d.b0(jpVarA);
                    } else {
                        int id2 = jpVarP.getId();
                        readingDeskViewModel2.d.Q(id2, true);
                        readingDeskViewModel2.d.S(id2, tl1Var.isPinned());
                        readingDeskViewModel2.d.R(id2, tl1Var.getLastReadingTime());
                    }
                }
                ReadingDeskViewModel.this.k.d(new wj0(true, dp2Var.getTotalItems()));
                ReadingDeskViewModel.this.n.clear();
                ReadingDeskViewModel readingDeskViewModel3 = ReadingDeskViewModel.this;
                readingDeskViewModel3.l = false;
                readingDeskViewModel3.m = "0";
            }
        }
    }

    public final class b extends t51<s51> {
        public b(ReadingDeskViewModel readingDeskViewModel) {
            super(readingDeskViewModel.e, readingDeskViewModel.i, readingDeskViewModel.j, true);
        }

        @Override // defpackage.t51
        public final void a() {
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
        }
    }

    public static final class c extends m62<ly2> {
        public final /* synthetic */ jp d;

        public c(jp jpVar) {
            this.d = jpVar;
        }

        @Override // defpackage.m62
        public final void e(String str) {
            kb.f(str, "message");
            ReadingDeskViewModel.this.k.d(new c61(false, str, null));
        }

        @Override // defpackage.m62
        public final void f(ly2 ly2Var) {
            ly2 ly2Var2 = ly2Var;
            kb.f(ly2Var2, "response");
            b60 b60Var = ly2Var2.comment;
            if (b60Var == null) {
                b60Var = new b60();
            }
            b60Var.bookId = this.d.getId();
            b60Var.bookType = this.d.getType();
            b60Var.bookCoverUri = this.d.getCoverUri();
            ReadingDeskViewModel.this.k.d(new c61(true, null, ly2Var2.comment));
        }
    }

    public static final class d implements dk2 {
        public final /* synthetic */ b60 b;

        public d(b60 b60Var) {
            this.b = b60Var;
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            kb.f(str, "msg");
            ReadingDeskViewModel.this.k.d(new u73(false, str, null));
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            kb.f(str, "msg");
            ReadingDeskViewModel.this.k.d(new u73(true, str, this.b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadingDeskViewModel(v9 v9Var, he0 he0Var, w8 w8Var, oi3 oi3Var, rm0 rm0Var, om omVar, g60 g60Var, kx3 kx3Var, rt0 rt0Var, Application application) {
        super(application);
        kb.f(he0Var, "dbRepository");
        kb.f(oi3Var, "appRepository");
        kb.f(rm0Var, "downloadHandler");
        kb.f(omVar, "bookCoverRepository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workManager");
        kb.f(rt0Var, "eventFlowBus");
        this.c = v9Var;
        this.d = he0Var;
        this.e = w8Var;
        this.f = oi3Var;
        this.g = rm0Var;
        this.h = omVar;
        this.i = g60Var;
        this.j = kx3Var;
        this.k = rt0Var;
        this.m = "0";
        this.n = new ArrayList<>();
        this.q = -1L;
    }

    public final jp a(int i) {
        return this.d.p(i);
    }

    public final ArrayList b() {
        List listAsList;
        List<jp> listI = this.d.i();
        gd3 gd3Var = new gd3(new fd3(new ed3()));
        if (listI.size() <= 1) {
            listAsList = j50.F(listI);
        } else {
            Object[] array = listI.toArray(new Object[0]);
            kb.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            if (array.length > 1) {
                Arrays.sort(array, gd3Var);
            }
            listAsList = Arrays.asList(array);
            kb.e(listAsList, "asList(this)");
        }
        return new ArrayList(j50.C(listAsList));
    }

    public final int c() {
        return this.d.i().size();
    }

    public final jp d() {
        he0 he0Var = this.d;
        synchronized (he0Var) {
            try {
                l lVarB = he0Var.a.b();
                try {
                    vr2 vr2VarM0 = lVarB.m0(jp.class);
                    vr2VarM0.g(jp.COL_IS_PINNED_TO_DESK, Boolean.TRUE);
                    jp jpVar = (jp) vr2VarM0.p();
                    if (jpVar == null) {
                        lVarB.close();
                        return null;
                    }
                    jp jpVar2 = (jp) lVarB.Z(jpVar);
                    lVarB.close();
                    return jpVar2;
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
                return null;
            }
        }
    }

    public final boolean e() {
        return this.d.k() + this.d.m() > 0;
    }

    public final void f() {
        if (wv2.m()) {
            xa2<ox2<dp2>> xa2VarE = this.e.i().e(this.m);
            m21 m21Var = m21.a;
            xa2VarE.getClass();
            xa2 xa2VarD = new ab2(xa2VarE, m21Var).h(c23.c).d(v5.a());
            gp1 gp1Var = new gp1(new a(), new sp2(this, 0));
            xa2VarD.f(gp1Var);
            this.o = gp1Var;
        }
    }

    public final void g(jp jpVar) {
        kb.f(jpVar, "book");
        if (wv2.m()) {
            this.c.J(jpVar.getId(), new c(jpVar));
        }
    }

    public final void h(b60 b60Var) {
        kb.f(b60Var, "commentWrapper");
        if (wv2.m()) {
            this.c.r0(b60Var.bookId, b60Var.comment, b60Var.rate, new d(b60Var));
        }
    }

    public final void i(List<cp2> list) {
        if (wv2.m()) {
            xa2<ox2<s51>> xa2VarC = this.e.i().c(new fp2(list));
            s6 s6Var = s6.h;
            xa2VarC.getClass();
            xa2 xa2VarH = new ab2(xa2VarC, s6Var).d(v5.a()).h(c23.c);
            gp1 gp1Var = new gp1(new b(this), t6.f);
            xa2VarH.f(gp1Var);
            this.p = gp1Var;
        }
    }

    public final void j(jp jpVar, oj0 oj0Var, boolean z) {
        kb.f(jpVar, "book");
        kb.f(oj0Var, "callback");
        jpVar.setOnDesk(z);
        this.d.Q(jpVar.getId(), z);
        ArrayList arrayListE = fm1.e(Integer.valueOf(jpVar.getId()));
        if (!wv2.m()) {
            if (z) {
                oj0Var.b(jpVar);
                Application application = getApplication();
                kb.e(application, "getApplication()");
                int id = jpVar.getId();
                String strValueOf = String.valueOf(application.getSharedPreferences(" ir.mservices.mybook.readingtime.persistence.ReadingDeskWorkerStorage", 0).getString("keyOfflineAddedBookIds", ""));
                if (eg3.y(strValueOf, String.valueOf(id))) {
                    return;
                }
                application.getSharedPreferences(" ir.mservices.mybook.readingtime.persistence.ReadingDeskWorkerStorage", 0).edit().putString("keyOfflineAddedBookIds", strValueOf + id + ',').apply();
                return;
            }
            return;
        }
        if (z) {
            oj0Var.b(jpVar);
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                arrayList.add(new cp2(((Number) it.next()).intValue(), cp2.TYPE_ADD));
            }
            i(arrayList);
            return;
        }
        oj0Var.c(jpVar);
        if (jpVar.isPinnedToDesk()) {
            k(jpVar, oj0Var, false, false);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayListE.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new cp2(((Number) it2.next()).intValue(), cp2.TYPE_REMOVE));
        }
        i(arrayList2);
    }

    public final void k(jp jpVar, oj0 oj0Var, boolean z, boolean z2) {
        kb.f(jpVar, "book");
        kb.f(oj0Var, "callback");
        jpVar.setPinnedToDesk(z);
        this.d.S(jpVar.getId(), z);
        if (z) {
            oj0Var.d(jpVar);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cp2(jpVar.getId(), cp2.TYPE_PIN));
            i(arrayList);
            return;
        }
        oj0Var.a(jpVar, z2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new cp2(jpVar.getId(), cp2.TYPE_UNPIN));
        i(arrayList2);
    }
}

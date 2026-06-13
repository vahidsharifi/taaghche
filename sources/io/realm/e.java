package io.realm;

import defpackage.fr2;
import defpackage.gr2;
import defpackage.h0;
import defpackage.i0;
import defpackage.jp;
import defpackage.lr2;
import defpackage.mp;
import defpackage.nr2;
import defpackage.qs1;
import defpackage.qz2;
import defpackage.r50;
import defpackage.ui1;
import defpackage.vl2;
import defpackage.w61;
import defpackage.zn;
import io.realm.a;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends jp implements nr2 {
    public static final OsObjectSchemaInfo f;
    public static final List<String> g;
    public a a;
    public vl2<jp> b;
    public fr2<zn> c;
    public fr2<w61> d;
    public fr2<qs1> e;

    public static final class a extends r50 {
        public long A;
        public long B;
        public long C;
        public long D;
        public long E;
        public long F;
        public long G;
        public long H;
        public long I;
        public long J;
        public long K;
        public long L;
        public long M;
        public long N;
        public long O;
        public long P;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public long l;
        public long m;
        public long n;
        public long o;
        public long p;
        public long q;
        public long r;
        public long s;
        public long t;
        public long u;
        public long v;
        public long w;
        public long x;
        public long y;
        public long z;

        public a(OsSchemaInfo osSchemaInfo) {
            super(40);
            OsObjectSchemaInfo osObjectSchemaInfoA = osSchemaInfo.a(jp.BOOK_WRAPPER_CLASS);
            this.c = a("id", osObjectSchemaInfoA);
            this.d = a("type", osObjectSchemaInfoA);
            this.e = a("title", osObjectSchemaInfoA);
            this.f = a("description", osObjectSchemaInfoA);
            this.g = a(jp.COL_PUBLISHER, osObjectSchemaInfoA);
            this.h = a(jp.COL_PUBLISHER_ID, osObjectSchemaInfoA);
            this.i = a(jp.COL_IS_RTL, osObjectSchemaInfoA);
            this.j = a(jp.COL_NUMBER_OF_PAGES, osObjectSchemaInfoA);
            this.k = a("price", osObjectSchemaInfoA);
            this.l = a(jp.COL_CURRENCY_PRICE, osObjectSchemaInfoA);
            this.m = a(jp.COL_PHYSICAL_PRICE, osObjectSchemaInfoA);
            this.n = a(jp.COL_RATING, osObjectSchemaInfoA);
            this.o = a(jp.COL_ISBN, osObjectSchemaInfoA);
            this.p = a(jp.COL_FIRST_PUBLISH_DATE, osObjectSchemaInfoA);
            this.q = a(jp.COL_PUBLISH_DATE, osObjectSchemaInfoA);
            this.r = a(jp.COL_IS_ON_DESK, osObjectSchemaInfoA);
            this.s = a(jp.COL_IS_PINNED_TO_DESK, osObjectSchemaInfoA);
            this.t = a(jp.COL_ARE_AUDIO_FILSE_DOWNLOADED, osObjectSchemaInfoA);
            this.u = a(jp.COL_DOWNLOAD_DATE, osObjectSchemaInfoA);
            this.v = a(jp.COL_CREATION_TIME, osObjectSchemaInfoA);
            this.w = a(jp.COL_READ_PORTION, osObjectSchemaInfoA);
            this.x = a("lastReadPage", osObjectSchemaInfoA);
            this.y = a(jp.COL_EPUB_LAST_READ_PAGE, osObjectSchemaInfoA);
            this.z = a(jp.COL_PRESENT_FILE_FILTER, osObjectSchemaInfoA);
            this.A = a("ratesJSON", osObjectSchemaInfoA);
            this.B = a("authorsJSON", osObjectSchemaInfoA);
            this.C = a(jp.COL_FILE_REFS, osObjectSchemaInfoA);
            this.D = a(jp.COL_TAG_REFS, osObjectSchemaInfoA);
            this.E = a(jp.COL_USER_CATEGORY, osObjectSchemaInfoA);
            this.F = a(jp.COL_LAST_AUDIO_FILE_INDEX, osObjectSchemaInfoA);
            this.G = a(jp.COL_LAST_AUDIO_FILE_POSITION, osObjectSchemaInfoA);
            this.H = a(jp.COL_IS_SUBSCRIPTION_AVAILABLE, osObjectSchemaInfoA);
            this.I = a(jp.COL_SHOW_OVERLAY, osObjectSchemaInfoA);
            this.J = a(jp.COL_HIGHLIGHT_VERSION_NUMBER, osObjectSchemaInfoA);
            this.K = a(jp.COL_OWNERSHIP_STATE, osObjectSchemaInfoA);
            this.L = a(jp.COL_READ, osObjectSchemaInfoA);
            this.M = a(jp.COL_DONE_DATE, osObjectSchemaInfoA);
            this.N = a(jp.COL_DONE_TIME, osObjectSchemaInfoA);
            this.O = a(jp.COL_LAST_READING_TIME, osObjectSchemaInfoA);
            this.P = a(jp.COL_LAST_ACTIVITY_TIME, osObjectSchemaInfoA);
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            a aVar = (a) r50Var;
            a aVar2 = (a) r50Var2;
            aVar2.c = aVar.c;
            aVar2.d = aVar.d;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
            aVar2.z = aVar.z;
            aVar2.A = aVar.A;
            aVar2.B = aVar.B;
            aVar2.C = aVar.C;
            aVar2.D = aVar.D;
            aVar2.E = aVar.E;
            aVar2.F = aVar.F;
            aVar2.G = aVar.G;
            aVar2.H = aVar.H;
            aVar2.I = aVar.I;
            aVar2.J = aVar.J;
            aVar2.K = aVar.K;
            aVar2.L = aVar.L;
            aVar2.M = aVar.M;
            aVar2.N = aVar.N;
            aVar2.O = aVar.O;
            aVar2.P = aVar.P;
        }
    }

    static {
        OsObjectSchemaInfo.a aVar = new OsObjectSchemaInfo.a(jp.BOOK_WRAPPER_CLASS, 40);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        aVar.b("id", realmFieldType, true, true, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        aVar.b("type", realmFieldType2, false, false, false);
        aVar.b("title", realmFieldType2, false, false, false);
        aVar.b("description", realmFieldType2, false, false, false);
        aVar.b(jp.COL_PUBLISHER, realmFieldType2, false, false, false);
        aVar.b(jp.COL_PUBLISHER_ID, realmFieldType, false, false, true);
        RealmFieldType realmFieldType3 = RealmFieldType.BOOLEAN;
        aVar.b(jp.COL_IS_RTL, realmFieldType3, false, false, true);
        aVar.b(jp.COL_NUMBER_OF_PAGES, realmFieldType, false, false, true);
        aVar.b("price", realmFieldType, false, false, true);
        RealmFieldType realmFieldType4 = RealmFieldType.FLOAT;
        aVar.b(jp.COL_CURRENCY_PRICE, realmFieldType4, false, false, true);
        aVar.b(jp.COL_PHYSICAL_PRICE, realmFieldType, false, false, true);
        aVar.b(jp.COL_RATING, realmFieldType4, false, false, true);
        aVar.b(jp.COL_ISBN, realmFieldType2, false, false, false);
        aVar.b(jp.COL_FIRST_PUBLISH_DATE, realmFieldType2, false, false, false);
        aVar.b(jp.COL_PUBLISH_DATE, realmFieldType2, false, false, false);
        aVar.b(jp.COL_IS_ON_DESK, realmFieldType3, false, false, true);
        aVar.b(jp.COL_IS_PINNED_TO_DESK, realmFieldType3, false, false, true);
        aVar.b(jp.COL_ARE_AUDIO_FILSE_DOWNLOADED, realmFieldType3, false, false, true);
        aVar.b(jp.COL_DOWNLOAD_DATE, RealmFieldType.DATE, false, false, false);
        aVar.b(jp.COL_CREATION_TIME, realmFieldType, false, false, true);
        aVar.b(jp.COL_READ_PORTION, RealmFieldType.DOUBLE, false, false, true);
        aVar.b("lastReadPage", realmFieldType, false, false, true);
        aVar.b(jp.COL_EPUB_LAST_READ_PAGE, realmFieldType2, false, false, false);
        aVar.b(jp.COL_PRESENT_FILE_FILTER, realmFieldType, false, false, true);
        aVar.b("ratesJSON", realmFieldType2, false, false, false);
        aVar.b("authorsJSON", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType5 = RealmFieldType.LIST;
        aVar.a(jp.COL_FILE_REFS, realmFieldType5, zn.BOOK_FILE_CLASS);
        aVar.a(jp.COL_TAG_REFS, realmFieldType5, "GlobalTag");
        aVar.a(jp.COL_USER_CATEGORY, realmFieldType5, qs1.CLASS_NAME);
        aVar.b(jp.COL_LAST_AUDIO_FILE_INDEX, realmFieldType, false, false, true);
        aVar.b(jp.COL_LAST_AUDIO_FILE_POSITION, realmFieldType, false, false, true);
        aVar.b(jp.COL_IS_SUBSCRIPTION_AVAILABLE, realmFieldType3, false, false, true);
        aVar.b(jp.COL_SHOW_OVERLAY, realmFieldType3, false, false, true);
        aVar.b(jp.COL_HIGHLIGHT_VERSION_NUMBER, realmFieldType2, false, false, false);
        aVar.b(jp.COL_OWNERSHIP_STATE, realmFieldType, false, false, true);
        aVar.b(jp.COL_READ, realmFieldType3, false, false, true);
        aVar.b(jp.COL_DONE_DATE, realmFieldType2, false, false, false);
        aVar.b(jp.COL_DONE_TIME, realmFieldType, false, false, true);
        aVar.b(jp.COL_LAST_READING_TIME, realmFieldType, false, false, true);
        aVar.b(jp.COL_LAST_ACTIVITY_TIME, realmFieldType, false, false, true);
        f = aVar.c();
        ArrayList arrayList = new ArrayList(40);
        arrayList.add("id");
        arrayList.add("type");
        arrayList.add("title");
        arrayList.add("description");
        arrayList.add(jp.COL_PUBLISHER);
        arrayList.add(jp.COL_PUBLISHER_ID);
        arrayList.add(jp.COL_IS_RTL);
        arrayList.add(jp.COL_NUMBER_OF_PAGES);
        arrayList.add("price");
        arrayList.add(jp.COL_CURRENCY_PRICE);
        arrayList.add(jp.COL_PHYSICAL_PRICE);
        arrayList.add(jp.COL_RATING);
        arrayList.add(jp.COL_ISBN);
        arrayList.add(jp.COL_FIRST_PUBLISH_DATE);
        arrayList.add(jp.COL_PUBLISH_DATE);
        arrayList.add(jp.COL_IS_ON_DESK);
        arrayList.add(jp.COL_IS_PINNED_TO_DESK);
        arrayList.add(jp.COL_ARE_AUDIO_FILSE_DOWNLOADED);
        arrayList.add(jp.COL_DOWNLOAD_DATE);
        arrayList.add(jp.COL_CREATION_TIME);
        arrayList.add(jp.COL_READ_PORTION);
        arrayList.add("lastReadPage");
        arrayList.add(jp.COL_EPUB_LAST_READ_PAGE);
        arrayList.add(jp.COL_PRESENT_FILE_FILTER);
        arrayList.add("ratesJSON");
        arrayList.add("authorsJSON");
        arrayList.add(jp.COL_FILE_REFS);
        arrayList.add(jp.COL_TAG_REFS);
        arrayList.add(jp.COL_USER_CATEGORY);
        arrayList.add(jp.COL_LAST_AUDIO_FILE_INDEX);
        arrayList.add(jp.COL_LAST_AUDIO_FILE_POSITION);
        arrayList.add(jp.COL_IS_SUBSCRIPTION_AVAILABLE);
        arrayList.add(jp.COL_SHOW_OVERLAY);
        arrayList.add(jp.COL_HIGHLIGHT_VERSION_NUMBER);
        arrayList.add(jp.COL_OWNERSHIP_STATE);
        arrayList.add(jp.COL_READ);
        arrayList.add(jp.COL_DONE_DATE);
        arrayList.add(jp.COL_DONE_TIME);
        arrayList.add(jp.COL_LAST_READING_TIME);
        arrayList.add(jp.COL_LAST_ACTIVITY_TIME);
        g = Collections.unmodifiableList(arrayList);
    }

    public e() {
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, jp, mp] */
    /* JADX WARN: Type inference failed for: r2v35, types: [jp] */
    public static jp c(l lVar, jp jpVar, boolean z, Map<gr2, nr2> map) {
        boolean z2;
        mp mpVar;
        if (jpVar instanceof nr2) {
            nr2 nr2Var = (nr2) jpVar;
            if (nr2Var.b().e != null) {
                io.realm.a aVar = nr2Var.b().e;
                if (aVar.a != lVar.a) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (aVar.b.c.equals(lVar.b.c)) {
                    return jpVar;
                }
            }
        }
        a.c cVar = io.realm.a.i.get();
        HashMap map2 = (HashMap) map;
        gr2 gr2Var = (nr2) map2.get(jpVar);
        if (gr2Var != null) {
            return (jp) gr2Var;
        }
        e eVar = null;
        int i = 0;
        if (z) {
            Table tableI0 = lVar.i0(jp.class);
            long jE = tableI0.e(((a) lVar.j.b(jp.class)).c, jpVar.realmGet$id());
            if (jE == -1) {
                z2 = false;
            } else {
                try {
                    cVar.b(lVar, tableI0.o(jE), lVar.j.b(jp.class), Collections.emptyList());
                    eVar = new e();
                    map2.put(jpVar, eVar);
                    z2 = z;
                } finally {
                    cVar.a();
                }
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            gr2 gr2Var2 = (nr2) map2.get(jpVar);
            if (gr2Var2 != null) {
                mpVar = (jp) gr2Var2;
            } else {
                mpVar = (jp) lVar.d0(jp.class, Integer.valueOf(jpVar.realmGet$id()), Collections.emptyList());
                map2.put(jpVar, (nr2) mpVar);
                mpVar.realmSet$type(jpVar.realmGet$type());
                mpVar.realmSet$title(jpVar.realmGet$title());
                mpVar.realmSet$description(jpVar.realmGet$description());
                mpVar.realmSet$publisher(jpVar.realmGet$publisher());
                mpVar.realmSet$PublisherID(jpVar.realmGet$PublisherID());
                mpVar.realmSet$isRtl(jpVar.realmGet$isRtl());
                mpVar.realmSet$numberOfPages(jpVar.realmGet$numberOfPages());
                mpVar.realmSet$price(jpVar.realmGet$price());
                mpVar.realmSet$currencyPrice(jpVar.realmGet$currencyPrice());
                mpVar.realmSet$PhysicalPrice(jpVar.realmGet$PhysicalPrice());
                mpVar.realmSet$rating(jpVar.realmGet$rating());
                mpVar.realmSet$ISBN(jpVar.realmGet$ISBN());
                mpVar.realmSet$firstPublishDate(jpVar.realmGet$firstPublishDate());
                mpVar.realmSet$publishDate(jpVar.realmGet$publishDate());
                mpVar.realmSet$isOnDesk(jpVar.realmGet$isOnDesk());
                mpVar.realmSet$isPinnedToDesk(jpVar.realmGet$isPinnedToDesk());
                mpVar.realmSet$areAudioFilesDownloaded(jpVar.realmGet$areAudioFilesDownloaded());
                mpVar.realmSet$downloadDate(jpVar.realmGet$downloadDate());
                mpVar.realmSet$creationTime(jpVar.realmGet$creationTime());
                mpVar.realmSet$readPortion(jpVar.realmGet$readPortion());
                mpVar.realmSet$lastReadPage(jpVar.realmGet$lastReadPage());
                mpVar.realmSet$epubLastReadPage(jpVar.realmGet$epubLastReadPage());
                mpVar.realmSet$presentFileFilter(jpVar.realmGet$presentFileFilter());
                mpVar.realmSet$ratesJSON(jpVar.realmGet$ratesJSON());
                mpVar.realmSet$authorsJSON(jpVar.realmGet$authorsJSON());
                fr2<zn> fr2VarRealmGet$fileRefs = jpVar.realmGet$fileRefs();
                if (fr2VarRealmGet$fileRefs != null) {
                    fr2<zn> fr2VarRealmGet$fileRefs2 = mpVar.realmGet$fileRefs();
                    fr2VarRealmGet$fileRefs2.clear();
                    for (int i2 = 0; i2 < fr2VarRealmGet$fileRefs.size(); i2++) {
                        zn znVar = fr2VarRealmGet$fileRefs.get(i2);
                        zn znVar2 = (zn) map2.get(znVar);
                        if (znVar2 != null) {
                            fr2VarRealmGet$fileRefs2.add(znVar2);
                        } else {
                            fr2VarRealmGet$fileRefs2.add(c.c(lVar, znVar, z, map));
                        }
                    }
                }
                fr2<w61> fr2VarRealmGet$tagRefs = jpVar.realmGet$tagRefs();
                if (fr2VarRealmGet$tagRefs != null) {
                    fr2<w61> fr2VarRealmGet$tagRefs2 = mpVar.realmGet$tagRefs();
                    fr2VarRealmGet$tagRefs2.clear();
                    for (int i3 = 0; i3 < fr2VarRealmGet$tagRefs.size(); i3++) {
                        w61 w61Var = fr2VarRealmGet$tagRefs.get(i3);
                        w61 w61Var2 = (w61) map2.get(w61Var);
                        if (w61Var2 != null) {
                            fr2VarRealmGet$tagRefs2.add(w61Var2);
                        } else {
                            fr2VarRealmGet$tagRefs2.add(g.c(lVar, w61Var, z, map));
                        }
                    }
                }
                fr2<qs1> fr2VarRealmGet$libraryUserCategories = jpVar.realmGet$libraryUserCategories();
                if (fr2VarRealmGet$libraryUserCategories != null) {
                    fr2<qs1> fr2VarRealmGet$libraryUserCategories2 = mpVar.realmGet$libraryUserCategories();
                    fr2VarRealmGet$libraryUserCategories2.clear();
                    while (i < fr2VarRealmGet$libraryUserCategories.size()) {
                        qs1 qs1Var = fr2VarRealmGet$libraryUserCategories.get(i);
                        qs1 qs1Var2 = (qs1) map2.get(qs1Var);
                        if (qs1Var2 != null) {
                            fr2VarRealmGet$libraryUserCategories2.add(qs1Var2);
                        } else {
                            fr2VarRealmGet$libraryUserCategories2.add(h.c(lVar, qs1Var, z, map));
                        }
                        i++;
                    }
                }
                mpVar.realmSet$lastAudioFileIndex(jpVar.realmGet$lastAudioFileIndex());
                mpVar.realmSet$lastAudioFilePosition(jpVar.realmGet$lastAudioFilePosition());
                mpVar.realmSet$subscriptionAvailable(jpVar.realmGet$subscriptionAvailable());
                mpVar.realmSet$showOverlay(jpVar.realmGet$showOverlay());
                mpVar.realmSet$highlightVersionNumber(jpVar.realmGet$highlightVersionNumber());
                mpVar.realmSet$ownershipState(jpVar.realmGet$ownershipState());
                mpVar.realmSet$read(jpVar.realmGet$read());
                mpVar.realmSet$doneDate(jpVar.realmGet$doneDate());
                mpVar.realmSet$doneTime(jpVar.realmGet$doneTime());
                mpVar.realmSet$lastReadingTime(jpVar.realmGet$lastReadingTime());
                mpVar.realmSet$lastActivityTime(jpVar.realmGet$lastActivityTime());
            }
            return mpVar;
        }
        eVar.realmSet$type(jpVar.realmGet$type());
        eVar.realmSet$title(jpVar.realmGet$title());
        eVar.realmSet$description(jpVar.realmGet$description());
        eVar.realmSet$publisher(jpVar.realmGet$publisher());
        eVar.realmSet$PublisherID(jpVar.realmGet$PublisherID());
        eVar.realmSet$isRtl(jpVar.realmGet$isRtl());
        eVar.realmSet$numberOfPages(jpVar.realmGet$numberOfPages());
        eVar.realmSet$price(jpVar.realmGet$price());
        eVar.realmSet$currencyPrice(jpVar.realmGet$currencyPrice());
        eVar.realmSet$PhysicalPrice(jpVar.realmGet$PhysicalPrice());
        eVar.realmSet$rating(jpVar.realmGet$rating());
        eVar.realmSet$ISBN(jpVar.realmGet$ISBN());
        eVar.realmSet$firstPublishDate(jpVar.realmGet$firstPublishDate());
        eVar.realmSet$publishDate(jpVar.realmGet$publishDate());
        eVar.realmSet$isOnDesk(jpVar.realmGet$isOnDesk());
        eVar.realmSet$isPinnedToDesk(jpVar.realmGet$isPinnedToDesk());
        eVar.realmSet$areAudioFilesDownloaded(jpVar.realmGet$areAudioFilesDownloaded());
        eVar.realmSet$downloadDate(jpVar.realmGet$downloadDate());
        eVar.realmSet$creationTime(jpVar.realmGet$creationTime());
        eVar.realmSet$readPortion(jpVar.realmGet$readPortion());
        eVar.realmSet$lastReadPage(jpVar.realmGet$lastReadPage());
        eVar.realmSet$epubLastReadPage(jpVar.realmGet$epubLastReadPage());
        eVar.realmSet$presentFileFilter(jpVar.realmGet$presentFileFilter());
        eVar.realmSet$ratesJSON(jpVar.realmGet$ratesJSON());
        eVar.realmSet$authorsJSON(jpVar.realmGet$authorsJSON());
        fr2<zn> fr2VarRealmGet$fileRefs3 = jpVar.realmGet$fileRefs();
        fr2<zn> fr2VarRealmGet$fileRefs4 = eVar.realmGet$fileRefs();
        if (fr2VarRealmGet$fileRefs3 == null || fr2VarRealmGet$fileRefs3.size() != fr2VarRealmGet$fileRefs4.size()) {
            fr2VarRealmGet$fileRefs4.clear();
            if (fr2VarRealmGet$fileRefs3 != null) {
                for (int i4 = 0; i4 < fr2VarRealmGet$fileRefs3.size(); i4++) {
                    zn znVar3 = fr2VarRealmGet$fileRefs3.get(i4);
                    zn znVar4 = (zn) map2.get(znVar3);
                    if (znVar4 != null) {
                        fr2VarRealmGet$fileRefs4.add(znVar4);
                    } else {
                        fr2VarRealmGet$fileRefs4.add(c.c(lVar, znVar3, true, map));
                    }
                }
            }
        } else {
            int size = fr2VarRealmGet$fileRefs3.size();
            for (int i5 = 0; i5 < size; i5++) {
                zn znVar5 = fr2VarRealmGet$fileRefs3.get(i5);
                zn znVar6 = (zn) map2.get(znVar5);
                if (znVar6 != null) {
                    fr2VarRealmGet$fileRefs4.set(i5, znVar6);
                } else {
                    fr2VarRealmGet$fileRefs4.set(i5, c.c(lVar, znVar5, true, map));
                }
            }
        }
        fr2<w61> fr2VarRealmGet$tagRefs3 = jpVar.realmGet$tagRefs();
        fr2<w61> fr2VarRealmGet$tagRefs4 = eVar.realmGet$tagRefs();
        if (fr2VarRealmGet$tagRefs3 == null || fr2VarRealmGet$tagRefs3.size() != fr2VarRealmGet$tagRefs4.size()) {
            fr2VarRealmGet$tagRefs4.clear();
            if (fr2VarRealmGet$tagRefs3 != null) {
                for (int i6 = 0; i6 < fr2VarRealmGet$tagRefs3.size(); i6++) {
                    w61 w61Var3 = fr2VarRealmGet$tagRefs3.get(i6);
                    w61 w61Var4 = (w61) map2.get(w61Var3);
                    if (w61Var4 != null) {
                        fr2VarRealmGet$tagRefs4.add(w61Var4);
                    } else {
                        fr2VarRealmGet$tagRefs4.add(g.c(lVar, w61Var3, true, map));
                    }
                }
            }
        } else {
            int size2 = fr2VarRealmGet$tagRefs3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                w61 w61Var5 = fr2VarRealmGet$tagRefs3.get(i7);
                w61 w61Var6 = (w61) map2.get(w61Var5);
                if (w61Var6 != null) {
                    fr2VarRealmGet$tagRefs4.set(i7, w61Var6);
                } else {
                    fr2VarRealmGet$tagRefs4.set(i7, g.c(lVar, w61Var5, true, map));
                }
            }
        }
        fr2<qs1> fr2VarRealmGet$libraryUserCategories3 = jpVar.realmGet$libraryUserCategories();
        fr2<qs1> fr2VarRealmGet$libraryUserCategories4 = eVar.realmGet$libraryUserCategories();
        if (fr2VarRealmGet$libraryUserCategories3 == null || fr2VarRealmGet$libraryUserCategories3.size() != fr2VarRealmGet$libraryUserCategories4.size()) {
            fr2VarRealmGet$libraryUserCategories4.clear();
            if (fr2VarRealmGet$libraryUserCategories3 != null) {
                while (i < fr2VarRealmGet$libraryUserCategories3.size()) {
                    qs1 qs1Var3 = fr2VarRealmGet$libraryUserCategories3.get(i);
                    qs1 qs1Var4 = (qs1) map2.get(qs1Var3);
                    if (qs1Var4 != null) {
                        fr2VarRealmGet$libraryUserCategories4.add(qs1Var4);
                    } else {
                        fr2VarRealmGet$libraryUserCategories4.add(h.c(lVar, qs1Var3, true, map));
                    }
                    i++;
                }
            }
        } else {
            int size3 = fr2VarRealmGet$libraryUserCategories3.size();
            while (i < size3) {
                qs1 qs1Var5 = fr2VarRealmGet$libraryUserCategories3.get(i);
                qs1 qs1Var6 = (qs1) map2.get(qs1Var5);
                if (qs1Var6 != null) {
                    fr2VarRealmGet$libraryUserCategories4.set(i, qs1Var6);
                } else {
                    fr2VarRealmGet$libraryUserCategories4.set(i, h.c(lVar, qs1Var5, true, map));
                }
                i++;
            }
        }
        eVar.realmSet$lastAudioFileIndex(jpVar.realmGet$lastAudioFileIndex());
        eVar.realmSet$lastAudioFilePosition(jpVar.realmGet$lastAudioFilePosition());
        eVar.realmSet$subscriptionAvailable(jpVar.realmGet$subscriptionAvailable());
        eVar.realmSet$showOverlay(jpVar.realmGet$showOverlay());
        eVar.realmSet$highlightVersionNumber(jpVar.realmGet$highlightVersionNumber());
        eVar.realmSet$ownershipState(jpVar.realmGet$ownershipState());
        eVar.realmSet$read(jpVar.realmGet$read());
        eVar.realmSet$doneDate(jpVar.realmGet$doneDate());
        eVar.realmSet$doneTime(jpVar.realmGet$doneTime());
        eVar.realmSet$lastReadingTime(jpVar.realmGet$lastReadingTime());
        eVar.realmSet$lastActivityTime(jpVar.realmGet$lastActivityTime());
        return eVar;
    }

    public static jp d(jp jpVar, int i, Map map) {
        jp jpVar2;
        if (i > Integer.MAX_VALUE || jpVar == null) {
            return null;
        }
        HashMap map2 = (HashMap) map;
        nr2.a aVar = (nr2.a) map2.get(jpVar);
        if (aVar == null) {
            jpVar2 = new jp();
            map2.put(jpVar, new nr2.a(i, jpVar2));
        } else {
            if (i >= aVar.a) {
                return (jp) aVar.b;
            }
            jp jpVar3 = (jp) aVar.b;
            aVar.a = i;
            jpVar2 = jpVar3;
        }
        jpVar2.realmSet$id(jpVar.realmGet$id());
        jpVar2.realmSet$type(jpVar.realmGet$type());
        jpVar2.realmSet$title(jpVar.realmGet$title());
        jpVar2.realmSet$description(jpVar.realmGet$description());
        jpVar2.realmSet$publisher(jpVar.realmGet$publisher());
        jpVar2.realmSet$PublisherID(jpVar.realmGet$PublisherID());
        jpVar2.realmSet$isRtl(jpVar.realmGet$isRtl());
        jpVar2.realmSet$numberOfPages(jpVar.realmGet$numberOfPages());
        jpVar2.realmSet$price(jpVar.realmGet$price());
        jpVar2.realmSet$currencyPrice(jpVar.realmGet$currencyPrice());
        jpVar2.realmSet$PhysicalPrice(jpVar.realmGet$PhysicalPrice());
        jpVar2.realmSet$rating(jpVar.realmGet$rating());
        jpVar2.realmSet$ISBN(jpVar.realmGet$ISBN());
        jpVar2.realmSet$firstPublishDate(jpVar.realmGet$firstPublishDate());
        jpVar2.realmSet$publishDate(jpVar.realmGet$publishDate());
        jpVar2.realmSet$isOnDesk(jpVar.realmGet$isOnDesk());
        jpVar2.realmSet$isPinnedToDesk(jpVar.realmGet$isPinnedToDesk());
        jpVar2.realmSet$areAudioFilesDownloaded(jpVar.realmGet$areAudioFilesDownloaded());
        jpVar2.realmSet$downloadDate(jpVar.realmGet$downloadDate());
        jpVar2.realmSet$creationTime(jpVar.realmGet$creationTime());
        jpVar2.realmSet$readPortion(jpVar.realmGet$readPortion());
        jpVar2.realmSet$lastReadPage(jpVar.realmGet$lastReadPage());
        jpVar2.realmSet$epubLastReadPage(jpVar.realmGet$epubLastReadPage());
        jpVar2.realmSet$presentFileFilter(jpVar.realmGet$presentFileFilter());
        jpVar2.realmSet$ratesJSON(jpVar.realmGet$ratesJSON());
        jpVar2.realmSet$authorsJSON(jpVar.realmGet$authorsJSON());
        if (i == Integer.MAX_VALUE) {
            jpVar2.realmSet$fileRefs(null);
        } else {
            fr2<zn> fr2VarRealmGet$fileRefs = jpVar.realmGet$fileRefs();
            fr2<zn> fr2Var = new fr2<>();
            jpVar2.realmSet$fileRefs(fr2Var);
            int i2 = i + 1;
            int size = fr2VarRealmGet$fileRefs.size();
            for (int i3 = 0; i3 < size; i3++) {
                fr2Var.add(c.d(fr2VarRealmGet$fileRefs.get(i3), i2, map));
            }
        }
        if (i == Integer.MAX_VALUE) {
            jpVar2.realmSet$tagRefs(null);
        } else {
            fr2<w61> fr2VarRealmGet$tagRefs = jpVar.realmGet$tagRefs();
            fr2<w61> fr2Var2 = new fr2<>();
            jpVar2.realmSet$tagRefs(fr2Var2);
            int i4 = i + 1;
            int size2 = fr2VarRealmGet$tagRefs.size();
            for (int i5 = 0; i5 < size2; i5++) {
                fr2Var2.add(g.d(fr2VarRealmGet$tagRefs.get(i5), i4, map));
            }
        }
        if (i == Integer.MAX_VALUE) {
            jpVar2.realmSet$libraryUserCategories(null);
        } else {
            fr2<qs1> fr2VarRealmGet$libraryUserCategories = jpVar.realmGet$libraryUserCategories();
            fr2<qs1> fr2Var3 = new fr2<>();
            jpVar2.realmSet$libraryUserCategories(fr2Var3);
            int i6 = i + 1;
            int size3 = fr2VarRealmGet$libraryUserCategories.size();
            for (int i7 = 0; i7 < size3; i7++) {
                fr2Var3.add(h.d(fr2VarRealmGet$libraryUserCategories.get(i7), i6, map));
            }
        }
        jpVar2.realmSet$lastAudioFileIndex(jpVar.realmGet$lastAudioFileIndex());
        jpVar2.realmSet$lastAudioFilePosition(jpVar.realmGet$lastAudioFilePosition());
        jpVar2.realmSet$subscriptionAvailable(jpVar.realmGet$subscriptionAvailable());
        jpVar2.realmSet$showOverlay(jpVar.realmGet$showOverlay());
        jpVar2.realmSet$highlightVersionNumber(jpVar.realmGet$highlightVersionNumber());
        jpVar2.realmSet$ownershipState(jpVar.realmGet$ownershipState());
        jpVar2.realmSet$read(jpVar.realmGet$read());
        jpVar2.realmSet$doneDate(jpVar.realmGet$doneDate());
        jpVar2.realmSet$doneTime(jpVar.realmGet$doneTime());
        jpVar2.realmSet$lastReadingTime(jpVar.realmGet$lastReadingTime());
        jpVar2.realmSet$lastActivityTime(jpVar.realmGet$lastActivityTime());
        return jpVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(l lVar, jp jpVar, Map<gr2, Long> map) {
        HashMap map2;
        long j;
        HashMap map3;
        long j2;
        if (jpVar instanceof nr2) {
            nr2 nr2Var = (nr2) jpVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(jp.class);
        long j3 = tableI0.a;
        a aVar = (a) lVar.j.b(jp.class);
        long j4 = aVar.c;
        Integer numValueOf = Integer.valueOf(jpVar.realmGet$id());
        if ((numValueOf != null ? Table.nativeFindFirstInt(j3, j4, jpVar.realmGet$id()) : -1L) != -1) {
            Table.D(numValueOf);
            throw null;
        }
        long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j4, Integer.valueOf(jpVar.realmGet$id()));
        HashMap map4 = (HashMap) map;
        map4.put(jpVar, Long.valueOf(jCreateRowWithPrimaryKey));
        String strRealmGet$type = jpVar.realmGet$type();
        if (strRealmGet$type != null) {
            map2 = map4;
            j = jCreateRowWithPrimaryKey;
            Table.nativeSetString(j3, aVar.d, jCreateRowWithPrimaryKey, strRealmGet$type, false);
        } else {
            map2 = map4;
            j = jCreateRowWithPrimaryKey;
        }
        String strRealmGet$title = jpVar.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j3, aVar.e, j, strRealmGet$title, false);
        }
        String strRealmGet$description = jpVar.realmGet$description();
        if (strRealmGet$description != null) {
            Table.nativeSetString(j3, aVar.f, j, strRealmGet$description, false);
        }
        String strRealmGet$publisher = jpVar.realmGet$publisher();
        if (strRealmGet$publisher != null) {
            Table.nativeSetString(j3, aVar.g, j, strRealmGet$publisher, false);
        }
        long j5 = j;
        Table.nativeSetLong(j3, aVar.h, j5, jpVar.realmGet$PublisherID(), false);
        Table.nativeSetBoolean(j3, aVar.i, j5, jpVar.realmGet$isRtl(), false);
        Table.nativeSetLong(j3, aVar.j, j5, jpVar.realmGet$numberOfPages(), false);
        Table.nativeSetLong(j3, aVar.k, j5, jpVar.realmGet$price(), false);
        Table.nativeSetFloat(j3, aVar.l, j5, jpVar.realmGet$currencyPrice(), false);
        Table.nativeSetLong(j3, aVar.m, j5, jpVar.realmGet$PhysicalPrice(), false);
        Table.nativeSetFloat(j3, aVar.n, j5, jpVar.realmGet$rating(), false);
        String strRealmGet$ISBN = jpVar.realmGet$ISBN();
        if (strRealmGet$ISBN != null) {
            Table.nativeSetString(j3, aVar.o, j, strRealmGet$ISBN, false);
        }
        String strRealmGet$firstPublishDate = jpVar.realmGet$firstPublishDate();
        if (strRealmGet$firstPublishDate != null) {
            Table.nativeSetString(j3, aVar.p, j, strRealmGet$firstPublishDate, false);
        }
        String strRealmGet$publishDate = jpVar.realmGet$publishDate();
        if (strRealmGet$publishDate != null) {
            Table.nativeSetString(j3, aVar.q, j, strRealmGet$publishDate, false);
        }
        long j6 = j;
        Table.nativeSetBoolean(j3, aVar.r, j6, jpVar.realmGet$isOnDesk(), false);
        Table.nativeSetBoolean(j3, aVar.s, j6, jpVar.realmGet$isPinnedToDesk(), false);
        Table.nativeSetBoolean(j3, aVar.t, j6, jpVar.realmGet$areAudioFilesDownloaded(), false);
        Date dateRealmGet$downloadDate = jpVar.realmGet$downloadDate();
        if (dateRealmGet$downloadDate != null) {
            Table.nativeSetTimestamp(j3, aVar.u, j, dateRealmGet$downloadDate.getTime(), false);
        }
        long j7 = j;
        Table.nativeSetLong(j3, aVar.v, j7, jpVar.realmGet$creationTime(), false);
        Table.nativeSetDouble(j3, aVar.w, j7, jpVar.realmGet$readPortion(), false);
        Table.nativeSetLong(j3, aVar.x, j7, jpVar.realmGet$lastReadPage(), false);
        String strRealmGet$epubLastReadPage = jpVar.realmGet$epubLastReadPage();
        if (strRealmGet$epubLastReadPage != null) {
            Table.nativeSetString(j3, aVar.y, j, strRealmGet$epubLastReadPage, false);
        }
        Table.nativeSetLong(j3, aVar.z, j, jpVar.realmGet$presentFileFilter(), false);
        String strRealmGet$ratesJSON = jpVar.realmGet$ratesJSON();
        if (strRealmGet$ratesJSON != null) {
            Table.nativeSetString(j3, aVar.A, j, strRealmGet$ratesJSON, false);
        }
        String strRealmGet$authorsJSON = jpVar.realmGet$authorsJSON();
        if (strRealmGet$authorsJSON != null) {
            Table.nativeSetString(j3, aVar.B, j, strRealmGet$authorsJSON, false);
        }
        fr2<zn> fr2VarRealmGet$fileRefs = jpVar.realmGet$fileRefs();
        if (fr2VarRealmGet$fileRefs != null) {
            j2 = j;
            OsList osList = new OsList(tableI0.o(j2), aVar.C);
            for (zn znVar : fr2VarRealmGet$fileRefs) {
                HashMap map5 = map2;
                Long lValueOf = (Long) map5.get(znVar);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(c.g(lVar, znVar, map));
                }
                osList.h(lValueOf.longValue());
                map2 = map5;
            }
            map3 = map2;
        } else {
            map3 = map2;
            j2 = j;
        }
        fr2<w61> fr2VarRealmGet$tagRefs = jpVar.realmGet$tagRefs();
        if (fr2VarRealmGet$tagRefs != null) {
            OsList osList2 = new OsList(tableI0.o(j2), aVar.D);
            for (w61 w61Var : fr2VarRealmGet$tagRefs) {
                Long lValueOf2 = (Long) map3.get(w61Var);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(g.g(lVar, w61Var, map));
                }
                osList2.h(lValueOf2.longValue());
            }
        }
        fr2<qs1> fr2VarRealmGet$libraryUserCategories = jpVar.realmGet$libraryUserCategories();
        if (fr2VarRealmGet$libraryUserCategories != null) {
            OsList osList3 = new OsList(tableI0.o(j2), aVar.E);
            for (qs1 qs1Var : fr2VarRealmGet$libraryUserCategories) {
                Long lValueOf3 = (Long) map3.get(qs1Var);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(h.g(lVar, qs1Var, map));
                }
                osList3.h(lValueOf3.longValue());
            }
        }
        long j8 = j2;
        Table.nativeSetLong(j3, aVar.F, j2, jpVar.realmGet$lastAudioFileIndex(), false);
        Table.nativeSetLong(j3, aVar.G, j8, jpVar.realmGet$lastAudioFilePosition(), false);
        Table.nativeSetBoolean(j3, aVar.H, j8, jpVar.realmGet$subscriptionAvailable(), false);
        Table.nativeSetBoolean(j3, aVar.I, j8, jpVar.realmGet$showOverlay(), false);
        String strRealmGet$highlightVersionNumber = jpVar.realmGet$highlightVersionNumber();
        if (strRealmGet$highlightVersionNumber != null) {
            Table.nativeSetString(j3, aVar.J, j8, strRealmGet$highlightVersionNumber, false);
        }
        Table.nativeSetLong(j3, aVar.K, j8, jpVar.realmGet$ownershipState(), false);
        Table.nativeSetBoolean(j3, aVar.L, j8, jpVar.realmGet$read(), false);
        String strRealmGet$doneDate = jpVar.realmGet$doneDate();
        if (strRealmGet$doneDate != null) {
            Table.nativeSetString(j3, aVar.M, j8, strRealmGet$doneDate, false);
        }
        Table.nativeSetLong(j3, aVar.N, j8, jpVar.realmGet$doneTime(), false);
        Table.nativeSetLong(j3, aVar.O, j8, jpVar.realmGet$lastReadingTime(), false);
        Table.nativeSetLong(j3, aVar.P, j8, jpVar.realmGet$lastActivityTime(), false);
        return j8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long h(l lVar, jp jpVar, Map<gr2, Long> map) {
        HashMap map2;
        long j;
        long j2;
        HashMap map3;
        long j3;
        HashMap map4;
        if (jpVar instanceof nr2) {
            nr2 nr2Var = (nr2) jpVar;
            if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                return nr2Var.b().c.a();
            }
        }
        Table tableI0 = lVar.i0(jp.class);
        long j4 = tableI0.a;
        a aVar = (a) lVar.j.b(jp.class);
        long j5 = aVar.c;
        long jNativeFindFirstInt = Integer.valueOf(jpVar.realmGet$id()) != null ? Table.nativeFindFirstInt(j4, j5, jpVar.realmGet$id()) : -1L;
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableI0, j5, Integer.valueOf(jpVar.realmGet$id()));
        }
        long j6 = jNativeFindFirstInt;
        HashMap map5 = (HashMap) map;
        map5.put(jpVar, Long.valueOf(j6));
        String strRealmGet$type = jpVar.realmGet$type();
        if (strRealmGet$type != null) {
            map2 = map5;
            j = j6;
            Table.nativeSetString(j4, aVar.d, j6, strRealmGet$type, false);
        } else {
            map2 = map5;
            j = j6;
            Table.nativeSetNull(j4, aVar.d, j, false);
        }
        String strRealmGet$title = jpVar.realmGet$title();
        if (strRealmGet$title != null) {
            Table.nativeSetString(j4, aVar.e, j, strRealmGet$title, false);
        } else {
            Table.nativeSetNull(j4, aVar.e, j, false);
        }
        String strRealmGet$description = jpVar.realmGet$description();
        if (strRealmGet$description != null) {
            Table.nativeSetString(j4, aVar.f, j, strRealmGet$description, false);
        } else {
            Table.nativeSetNull(j4, aVar.f, j, false);
        }
        String strRealmGet$publisher = jpVar.realmGet$publisher();
        if (strRealmGet$publisher != null) {
            Table.nativeSetString(j4, aVar.g, j, strRealmGet$publisher, false);
        } else {
            Table.nativeSetNull(j4, aVar.g, j, false);
        }
        long j7 = j;
        Table.nativeSetLong(j4, aVar.h, j7, jpVar.realmGet$PublisherID(), false);
        Table.nativeSetBoolean(j4, aVar.i, j7, jpVar.realmGet$isRtl(), false);
        Table.nativeSetLong(j4, aVar.j, j7, jpVar.realmGet$numberOfPages(), false);
        Table.nativeSetLong(j4, aVar.k, j7, jpVar.realmGet$price(), false);
        Table.nativeSetFloat(j4, aVar.l, j7, jpVar.realmGet$currencyPrice(), false);
        Table.nativeSetLong(j4, aVar.m, j7, jpVar.realmGet$PhysicalPrice(), false);
        Table.nativeSetFloat(j4, aVar.n, j7, jpVar.realmGet$rating(), false);
        String strRealmGet$ISBN = jpVar.realmGet$ISBN();
        if (strRealmGet$ISBN != null) {
            Table.nativeSetString(j4, aVar.o, j, strRealmGet$ISBN, false);
        } else {
            Table.nativeSetNull(j4, aVar.o, j, false);
        }
        String strRealmGet$firstPublishDate = jpVar.realmGet$firstPublishDate();
        if (strRealmGet$firstPublishDate != null) {
            Table.nativeSetString(j4, aVar.p, j, strRealmGet$firstPublishDate, false);
        } else {
            Table.nativeSetNull(j4, aVar.p, j, false);
        }
        String strRealmGet$publishDate = jpVar.realmGet$publishDate();
        if (strRealmGet$publishDate != null) {
            Table.nativeSetString(j4, aVar.q, j, strRealmGet$publishDate, false);
        } else {
            Table.nativeSetNull(j4, aVar.q, j, false);
        }
        long j8 = j;
        Table.nativeSetBoolean(j4, aVar.r, j8, jpVar.realmGet$isOnDesk(), false);
        Table.nativeSetBoolean(j4, aVar.s, j8, jpVar.realmGet$isPinnedToDesk(), false);
        Table.nativeSetBoolean(j4, aVar.t, j8, jpVar.realmGet$areAudioFilesDownloaded(), false);
        Date dateRealmGet$downloadDate = jpVar.realmGet$downloadDate();
        if (dateRealmGet$downloadDate != null) {
            Table.nativeSetTimestamp(j4, aVar.u, j, dateRealmGet$downloadDate.getTime(), false);
        } else {
            Table.nativeSetNull(j4, aVar.u, j, false);
        }
        long j9 = j;
        Table.nativeSetLong(j4, aVar.v, j9, jpVar.realmGet$creationTime(), false);
        Table.nativeSetDouble(j4, aVar.w, j9, jpVar.realmGet$readPortion(), false);
        Table.nativeSetLong(j4, aVar.x, j9, jpVar.realmGet$lastReadPage(), false);
        String strRealmGet$epubLastReadPage = jpVar.realmGet$epubLastReadPage();
        if (strRealmGet$epubLastReadPage != null) {
            Table.nativeSetString(j4, aVar.y, j, strRealmGet$epubLastReadPage, false);
        } else {
            Table.nativeSetNull(j4, aVar.y, j, false);
        }
        Table.nativeSetLong(j4, aVar.z, j, jpVar.realmGet$presentFileFilter(), false);
        String strRealmGet$ratesJSON = jpVar.realmGet$ratesJSON();
        if (strRealmGet$ratesJSON != null) {
            Table.nativeSetString(j4, aVar.A, j, strRealmGet$ratesJSON, false);
        } else {
            Table.nativeSetNull(j4, aVar.A, j, false);
        }
        String strRealmGet$authorsJSON = jpVar.realmGet$authorsJSON();
        if (strRealmGet$authorsJSON != null) {
            Table.nativeSetString(j4, aVar.B, j, strRealmGet$authorsJSON, false);
        } else {
            Table.nativeSetNull(j4, aVar.B, j, false);
        }
        long j10 = j;
        OsList osList = new OsList(tableI0.o(j10), aVar.C);
        fr2<zn> fr2VarRealmGet$fileRefs = jpVar.realmGet$fileRefs();
        if (fr2VarRealmGet$fileRefs == null || fr2VarRealmGet$fileRefs.size() != osList.K()) {
            j2 = j10;
            map3 = map2;
            osList.A();
            if (fr2VarRealmGet$fileRefs != null) {
                for (zn znVar : fr2VarRealmGet$fileRefs) {
                    Long lValueOf = (Long) map3.get(znVar);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(c.h(lVar, znVar, map));
                    }
                    osList.h(lValueOf.longValue());
                }
            }
        } else {
            int size = fr2VarRealmGet$fileRefs.size();
            int i = 0;
            while (i < size) {
                zn znVar2 = fr2VarRealmGet$fileRefs.get(i);
                HashMap map6 = map2;
                Long lValueOf2 = (Long) map6.get(znVar2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(c.h(lVar, znVar2, map));
                }
                osList.I(i, lValueOf2.longValue());
                i++;
                map2 = map6;
                size = size;
                j10 = j10;
            }
            j2 = j10;
            map3 = map2;
        }
        long j11 = j2;
        OsList osList2 = new OsList(tableI0.o(j11), aVar.D);
        fr2<w61> fr2VarRealmGet$tagRefs = jpVar.realmGet$tagRefs();
        if (fr2VarRealmGet$tagRefs == null || fr2VarRealmGet$tagRefs.size() != osList2.K()) {
            HashMap map7 = map3;
            j3 = j4;
            osList2.A();
            if (fr2VarRealmGet$tagRefs != null) {
                for (w61 w61Var : fr2VarRealmGet$tagRefs) {
                    HashMap map8 = map7;
                    Long lValueOf3 = (Long) map8.get(w61Var);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(g.h(lVar, w61Var, map));
                    }
                    osList2.h(lValueOf3.longValue());
                    map7 = map8;
                }
            }
            map4 = map7;
        } else {
            int size2 = fr2VarRealmGet$tagRefs.size();
            int i2 = 0;
            while (i2 < size2) {
                w61 w61Var2 = fr2VarRealmGet$tagRefs.get(i2);
                Long lValueOf4 = (Long) map3.get(w61Var2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(g.h(lVar, w61Var2, map));
                }
                osList2.I(i2, lValueOf4.longValue());
                i2++;
                map3 = map3;
                j4 = j4;
            }
            j3 = j4;
            map4 = map3;
        }
        OsList osList3 = new OsList(tableI0.o(j11), aVar.E);
        fr2<qs1> fr2VarRealmGet$libraryUserCategories = jpVar.realmGet$libraryUserCategories();
        if (fr2VarRealmGet$libraryUserCategories == null || fr2VarRealmGet$libraryUserCategories.size() != osList3.K()) {
            osList3.A();
            if (fr2VarRealmGet$libraryUserCategories != null) {
                for (qs1 qs1Var : fr2VarRealmGet$libraryUserCategories) {
                    Long lValueOf5 = (Long) map4.get(qs1Var);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(h.h(lVar, qs1Var, map));
                    }
                    osList3.h(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = fr2VarRealmGet$libraryUserCategories.size();
            for (int i3 = 0; i3 < size3; i3++) {
                qs1 qs1Var2 = fr2VarRealmGet$libraryUserCategories.get(i3);
                Long lValueOf6 = (Long) map4.get(qs1Var2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(h.h(lVar, qs1Var2, map));
                }
                osList3.I(i3, lValueOf6.longValue());
            }
        }
        Table.nativeSetLong(j3, aVar.F, j11, jpVar.realmGet$lastAudioFileIndex(), false);
        long j12 = j3;
        Table.nativeSetLong(j12, aVar.G, j11, jpVar.realmGet$lastAudioFilePosition(), false);
        Table.nativeSetBoolean(j12, aVar.H, j11, jpVar.realmGet$subscriptionAvailable(), false);
        Table.nativeSetBoolean(j12, aVar.I, j11, jpVar.realmGet$showOverlay(), false);
        String strRealmGet$highlightVersionNumber = jpVar.realmGet$highlightVersionNumber();
        if (strRealmGet$highlightVersionNumber != null) {
            Table.nativeSetString(j3, aVar.J, j11, strRealmGet$highlightVersionNumber, false);
        } else {
            Table.nativeSetNull(j3, aVar.J, j11, false);
        }
        long j13 = j3;
        Table.nativeSetLong(j13, aVar.K, j11, jpVar.realmGet$ownershipState(), false);
        Table.nativeSetBoolean(j13, aVar.L, j11, jpVar.realmGet$read(), false);
        String strRealmGet$doneDate = jpVar.realmGet$doneDate();
        if (strRealmGet$doneDate != null) {
            Table.nativeSetString(j3, aVar.M, j11, strRealmGet$doneDate, false);
        } else {
            Table.nativeSetNull(j3, aVar.M, j11, false);
        }
        long j14 = j3;
        Table.nativeSetLong(j14, aVar.N, j11, jpVar.realmGet$doneTime(), false);
        Table.nativeSetLong(j14, aVar.O, j11, jpVar.realmGet$lastReadingTime(), false);
        Table.nativeSetLong(j14, aVar.P, j11, jpVar.realmGet$lastActivityTime(), false);
        return j11;
    }

    @Override // defpackage.nr2
    public final void a() {
        if (this.b != null) {
            return;
        }
        a.c cVar = io.realm.a.i.get();
        this.a = (a) cVar.c;
        vl2<jp> vl2Var = new vl2<>(this);
        this.b = vl2Var;
        vl2Var.e = cVar.a;
        vl2Var.c = cVar.b;
        vl2Var.f = cVar.d;
        vl2Var.g = cVar.e;
    }

    @Override // defpackage.nr2
    public final vl2<?> b() {
        return this.b;
    }

    public final int hashCode() {
        vl2<jp> vl2Var = this.b;
        String str = vl2Var.e.b.c;
        String strM = vl2Var.c.d().m();
        long jA = this.b.c.a();
        return ((((527 + (str != null ? str.hashCode() : 0)) * 31) + (strM != null ? strM.hashCode() : 0)) * 31) + ((int) ((jA >>> 32) ^ jA));
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$ISBN() {
        this.b.e.b();
        return this.b.c.H0(this.a.o);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$PhysicalPrice() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.m);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$PublisherID() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.h);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$areAudioFilesDownloaded() {
        this.b.e.b();
        return this.b.c.i(this.a.t);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$authorsJSON() {
        this.b.e.b();
        return this.b.c.H0(this.a.B);
    }

    @Override // defpackage.jp, defpackage.mp
    public final long realmGet$creationTime() {
        this.b.e.b();
        return this.b.c.j(this.a.v);
    }

    @Override // defpackage.jp, defpackage.mp
    public final float realmGet$currencyPrice() {
        this.b.e.b();
        return this.b.c.G0(this.a.l);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$description() {
        this.b.e.b();
        return this.b.c.H0(this.a.f);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$doneDate() {
        this.b.e.b();
        return this.b.c.H0(this.a.M);
    }

    @Override // defpackage.jp, defpackage.mp
    public final long realmGet$doneTime() {
        this.b.e.b();
        return this.b.c.j(this.a.N);
    }

    @Override // defpackage.jp, defpackage.mp
    public final Date realmGet$downloadDate() {
        this.b.e.b();
        if (this.b.c.V(this.a.u)) {
            return null;
        }
        return this.b.c.R(this.a.u);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$epubLastReadPage() {
        this.b.e.b();
        return this.b.c.H0(this.a.y);
    }

    @Override // defpackage.jp, defpackage.mp
    public final fr2<zn> realmGet$fileRefs() {
        this.b.e.b();
        fr2<zn> fr2Var = this.c;
        if (fr2Var != null) {
            return fr2Var;
        }
        fr2<zn> fr2Var2 = new fr2<>((Class<zn>) zn.class, this.b.c.x(this.a.C), this.b.e);
        this.c = fr2Var2;
        return fr2Var2;
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$firstPublishDate() {
        this.b.e.b();
        return this.b.c.H0(this.a.p);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$highlightVersionNumber() {
        this.b.e.b();
        return this.b.c.H0(this.a.J);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$id() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.c);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$isOnDesk() {
        this.b.e.b();
        return this.b.c.i(this.a.r);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$isPinnedToDesk() {
        this.b.e.b();
        return this.b.c.i(this.a.s);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$isRtl() {
        this.b.e.b();
        return this.b.c.i(this.a.i);
    }

    @Override // defpackage.jp, defpackage.mp
    public final long realmGet$lastActivityTime() {
        this.b.e.b();
        return this.b.c.j(this.a.P);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$lastAudioFileIndex() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.F);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$lastAudioFilePosition() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.G);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$lastReadPage() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.x);
    }

    @Override // defpackage.jp, defpackage.mp
    public final long realmGet$lastReadingTime() {
        this.b.e.b();
        return this.b.c.j(this.a.O);
    }

    @Override // defpackage.jp, defpackage.mp
    public final fr2<qs1> realmGet$libraryUserCategories() {
        this.b.e.b();
        fr2<qs1> fr2Var = this.e;
        if (fr2Var != null) {
            return fr2Var;
        }
        fr2<qs1> fr2Var2 = new fr2<>((Class<qs1>) qs1.class, this.b.c.x(this.a.E), this.b.e);
        this.e = fr2Var2;
        return fr2Var2;
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$numberOfPages() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.j);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$ownershipState() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.K);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$presentFileFilter() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.z);
    }

    @Override // defpackage.jp, defpackage.mp
    public final int realmGet$price() {
        this.b.e.b();
        return (int) this.b.c.j(this.a.k);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$publishDate() {
        this.b.e.b();
        return this.b.c.H0(this.a.q);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$publisher() {
        this.b.e.b();
        return this.b.c.H0(this.a.g);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$ratesJSON() {
        this.b.e.b();
        return this.b.c.H0(this.a.A);
    }

    @Override // defpackage.jp, defpackage.mp
    public final float realmGet$rating() {
        this.b.e.b();
        return this.b.c.G0(this.a.n);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$read() {
        this.b.e.b();
        return this.b.c.i(this.a.L);
    }

    @Override // defpackage.jp, defpackage.mp
    public final double realmGet$readPortion() {
        this.b.e.b();
        return this.b.c.w0(this.a.w);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$showOverlay() {
        this.b.e.b();
        return this.b.c.i(this.a.I);
    }

    @Override // defpackage.jp, defpackage.mp
    public final boolean realmGet$subscriptionAvailable() {
        this.b.e.b();
        return this.b.c.i(this.a.H);
    }

    @Override // defpackage.jp, defpackage.mp
    public final fr2<w61> realmGet$tagRefs() {
        this.b.e.b();
        fr2<w61> fr2Var = this.d;
        if (fr2Var != null) {
            return fr2Var;
        }
        fr2<w61> fr2Var2 = new fr2<>((Class<w61>) w61.class, this.b.c.x(this.a.D), this.b.e);
        this.d = fr2Var2;
        return fr2Var2;
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$title() {
        this.b.e.b();
        return this.b.c.H0(this.a.e);
    }

    @Override // defpackage.jp, defpackage.mp
    public final String realmGet$type() {
        this.b.e.b();
        return this.b.c.H0(this.a.d);
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$ISBN(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.o);
                return;
            } else {
                this.b.c.b(this.a.o, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.o, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.o, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$PhysicalPrice(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.m, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.m, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$PublisherID(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.h, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.h, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$areAudioFilesDownloaded(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.t, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.t, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$authorsJSON(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.B);
                return;
            } else {
                this.b.c.b(this.a.B, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.B, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.B, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$creationTime(long j) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.v, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.v, qz2Var.a(), j);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$currencyPrice(float f2) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.c(this.a.l, f2);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            Table tableD = qz2Var.d();
            long j = this.a.l;
            long jA = qz2Var.a();
            tableD.d();
            Table.nativeSetFloat(tableD.a, j, jA, f2, true);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$description(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.f);
                return;
            } else {
                this.b.c.b(this.a.f, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.f, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.f, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$doneDate(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.M);
                return;
            } else {
                this.b.c.b(this.a.M, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.M, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.M, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$doneTime(long j) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.N, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.N, qz2Var.a(), j);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$downloadDate(Date date) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (date == null) {
                this.b.c.o0(this.a.u);
                return;
            } else {
                this.b.c.L0(this.a.u, date);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (date == null) {
                qz2Var.d().A(this.a.u, qz2Var.a());
            } else {
                qz2Var.d().x(this.a.u, qz2Var.a(), date);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$epubLastReadPage(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.y);
                return;
            } else {
                this.b.c.b(this.a.y, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.y, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.y, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$fileRefs(fr2<zn> fr2Var) {
        vl2<jp> vl2Var = this.b;
        if (vl2Var.b) {
            if (!vl2Var.f || vl2Var.g.contains(jp.COL_FILE_REFS)) {
                return;
            }
            if (fr2Var != null && !fr2Var.k()) {
                l lVar = (l) this.b.e;
                fr2<zn> fr2Var2 = new fr2<>();
                for (zn znVar : fr2Var) {
                    if (znVar == null || lr2.isManaged(znVar)) {
                        fr2Var2.add(znVar);
                    } else {
                        fr2Var2.add((zn) lVar.c0(znVar));
                    }
                }
                fr2Var = fr2Var2;
            }
        }
        this.b.e.b();
        OsList osListX = this.b.c.x(this.a.C);
        int i = 0;
        if (fr2Var != null && fr2Var.size() == osListX.K()) {
            int size = fr2Var.size();
            while (i < size) {
                gr2 gr2Var = (zn) fr2Var.get(i);
                this.b.a(gr2Var);
                osListX.I(i, ((nr2) gr2Var).b().c.a());
                i++;
            }
            return;
        }
        osListX.A();
        if (fr2Var == null) {
            return;
        }
        int size2 = fr2Var.size();
        while (i < size2) {
            gr2 gr2Var2 = (zn) fr2Var.get(i);
            this.b.a(gr2Var2);
            osListX.h(((nr2) gr2Var2).b().c.a());
            i++;
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$firstPublishDate(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.p);
                return;
            } else {
                this.b.c.b(this.a.p, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.p, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.p, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$highlightVersionNumber(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.J);
                return;
            } else {
                this.b.c.b(this.a.J, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.J, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.J, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$id(int i) {
        vl2<jp> vl2Var = this.b;
        if (vl2Var.b) {
            return;
        }
        vl2Var.e.b();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$isOnDesk(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.r, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.r, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$isPinnedToDesk(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.s, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.s, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$isRtl(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.i, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.i, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$lastActivityTime(long j) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.P, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.P, qz2Var.a(), j);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$lastAudioFileIndex(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.F, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.F, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$lastAudioFilePosition(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.G, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.G, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$lastReadPage(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.x, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.x, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$lastReadingTime(long j) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.O, j);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.O, qz2Var.a(), j);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$libraryUserCategories(fr2<qs1> fr2Var) {
        vl2<jp> vl2Var = this.b;
        if (vl2Var.b) {
            if (!vl2Var.f || vl2Var.g.contains(jp.COL_USER_CATEGORY)) {
                return;
            }
            if (fr2Var != null && !fr2Var.k()) {
                l lVar = (l) this.b.e;
                fr2<qs1> fr2Var2 = new fr2<>();
                for (qs1 qs1Var : fr2Var) {
                    if (qs1Var == null || lr2.isManaged(qs1Var)) {
                        fr2Var2.add(qs1Var);
                    } else {
                        fr2Var2.add((qs1) lVar.c0(qs1Var));
                    }
                }
                fr2Var = fr2Var2;
            }
        }
        this.b.e.b();
        OsList osListX = this.b.c.x(this.a.E);
        int i = 0;
        if (fr2Var != null && fr2Var.size() == osListX.K()) {
            int size = fr2Var.size();
            while (i < size) {
                gr2 gr2Var = (qs1) fr2Var.get(i);
                this.b.a(gr2Var);
                osListX.I(i, ((nr2) gr2Var).b().c.a());
                i++;
            }
            return;
        }
        osListX.A();
        if (fr2Var == null) {
            return;
        }
        int size2 = fr2Var.size();
        while (i < size2) {
            gr2 gr2Var2 = (qs1) fr2Var.get(i);
            this.b.a(gr2Var2);
            osListX.h(((nr2) gr2Var2).b().c.a());
            i++;
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$numberOfPages(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.j, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.j, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$ownershipState(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.K, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.K, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$presentFileFilter(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.z, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.z, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$price(int i) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.y(this.a.k, i);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().z(this.a.k, qz2Var.a(), i);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$publishDate(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.q);
                return;
            } else {
                this.b.c.b(this.a.q, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.q, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.q, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$publisher(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.g);
                return;
            } else {
                this.b.c.b(this.a.g, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.g, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.g, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$ratesJSON(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.A);
                return;
            } else {
                this.b.c.b(this.a.A, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.A, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.A, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$rating(float f2) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.c(this.a.n, f2);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            Table tableD = qz2Var.d();
            long j = this.a.n;
            long jA = qz2Var.a();
            tableD.d();
            Table.nativeSetFloat(tableD.a, j, jA, f2, true);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$read(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.L, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.L, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$readPortion(double d) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.S0(this.a.w, d);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            Table tableD = qz2Var.d();
            long j = this.a.w;
            long jA = qz2Var.a();
            tableD.d();
            Table.nativeSetDouble(tableD.a, j, jA, d, true);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$showOverlay(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.I, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.I, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$subscriptionAvailable(boolean z) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            this.b.c.h(this.a.H, z);
        } else if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            qz2Var.d().w(this.a.H, qz2Var.a(), z);
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$tagRefs(fr2<w61> fr2Var) {
        vl2<jp> vl2Var = this.b;
        if (vl2Var.b) {
            if (!vl2Var.f || vl2Var.g.contains(jp.COL_TAG_REFS)) {
                return;
            }
            if (fr2Var != null && !fr2Var.k()) {
                l lVar = (l) this.b.e;
                fr2<w61> fr2Var2 = new fr2<>();
                for (w61 w61Var : fr2Var) {
                    if (w61Var == null || lr2.isManaged(w61Var)) {
                        fr2Var2.add(w61Var);
                    } else {
                        fr2Var2.add((w61) lVar.c0(w61Var));
                    }
                }
                fr2Var = fr2Var2;
            }
        }
        this.b.e.b();
        OsList osListX = this.b.c.x(this.a.D);
        int i = 0;
        if (fr2Var != null && fr2Var.size() == osListX.K()) {
            int size = fr2Var.size();
            while (i < size) {
                gr2 gr2Var = (w61) fr2Var.get(i);
                this.b.a(gr2Var);
                osListX.I(i, ((nr2) gr2Var).b().c.a());
                i++;
            }
            return;
        }
        osListX.A();
        if (fr2Var == null) {
            return;
        }
        int size2 = fr2Var.size();
        while (i < size2) {
            gr2 gr2Var2 = (w61) fr2Var.get(i);
            this.b.a(gr2Var2);
            osListX.h(((nr2) gr2Var2).b().c.a());
            i++;
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$title(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.e);
                return;
            } else {
                this.b.c.b(this.a.e, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.e, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.e, qz2Var.a(), str);
            }
        }
    }

    @Override // defpackage.jp, defpackage.mp
    public final void realmSet$type(String str) {
        vl2<jp> vl2Var = this.b;
        if (!vl2Var.b) {
            vl2Var.e.b();
            if (str == null) {
                this.b.c.o0(this.a.d);
                return;
            } else {
                this.b.c.b(this.a.d, str);
                return;
            }
        }
        if (vl2Var.f) {
            qz2 qz2Var = vl2Var.c;
            if (str == null) {
                qz2Var.d().A(this.a.d, qz2Var.a());
            } else {
                qz2Var.d().B(this.a.d, qz2Var.a(), str);
            }
        }
    }

    public final String toString() {
        if (!lr2.isValid(this)) {
            return "Invalid object";
        }
        StringBuilder sbB = ui1.b("BookWrapper = proxy[", "{id:");
        sbB.append(realmGet$id());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{type:");
        i0.d(sbB, realmGet$type() != null ? realmGet$type() : "null", "}", ",", "{title:");
        i0.d(sbB, realmGet$title() != null ? realmGet$title() : "null", "}", ",", "{description:");
        i0.d(sbB, realmGet$description() != null ? realmGet$description() : "null", "}", ",", "{publisher:");
        i0.d(sbB, realmGet$publisher() != null ? realmGet$publisher() : "null", "}", ",", "{PublisherID:");
        sbB.append(realmGet$PublisherID());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{isRtl:");
        sbB.append(realmGet$isRtl());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{numberOfPages:");
        sbB.append(realmGet$numberOfPages());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{price:");
        sbB.append(realmGet$price());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{currencyPrice:");
        sbB.append(realmGet$currencyPrice());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{PhysicalPrice:");
        sbB.append(realmGet$PhysicalPrice());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{rating:");
        sbB.append(realmGet$rating());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{ISBN:");
        i0.d(sbB, realmGet$ISBN() != null ? realmGet$ISBN() : "null", "}", ",", "{firstPublishDate:");
        i0.d(sbB, realmGet$firstPublishDate() != null ? realmGet$firstPublishDate() : "null", "}", ",", "{publishDate:");
        i0.d(sbB, realmGet$publishDate() != null ? realmGet$publishDate() : "null", "}", ",", "{isOnDesk:");
        sbB.append(realmGet$isOnDesk());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{isPinnedToDesk:");
        sbB.append(realmGet$isPinnedToDesk());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{areAudioFilesDownloaded:");
        sbB.append(realmGet$areAudioFilesDownloaded());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{downloadDate:");
        sbB.append(realmGet$downloadDate() != null ? realmGet$downloadDate() : "null");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{creationTime:");
        sbB.append(realmGet$creationTime());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{readPortion:");
        sbB.append(realmGet$readPortion());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{lastReadPage:");
        sbB.append(realmGet$lastReadPage());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{epubLastReadPage:");
        i0.d(sbB, realmGet$epubLastReadPage() != null ? realmGet$epubLastReadPage() : "null", "}", ",", "{presentFileFilter:");
        sbB.append(realmGet$presentFileFilter());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{ratesJSON:");
        i0.d(sbB, realmGet$ratesJSON() != null ? realmGet$ratesJSON() : "null", "}", ",", "{authorsJSON:");
        i0.d(sbB, realmGet$authorsJSON() != null ? realmGet$authorsJSON() : "null", "}", ",", "{fileRefs:");
        sbB.append("RealmList<BookFile>[");
        sbB.append(realmGet$fileRefs().size());
        sbB.append("]");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{tagRefs:");
        sbB.append("RealmList<GlobalTag>[");
        sbB.append(realmGet$tagRefs().size());
        i0.d(sbB, "]", "}", ",", "{libraryUserCategories:");
        sbB.append("RealmList<LibraryUserCategory>[");
        sbB.append(realmGet$libraryUserCategories().size());
        sbB.append("]");
        sbB.append("}");
        sbB.append(",");
        sbB.append("{lastAudioFileIndex:");
        sbB.append(realmGet$lastAudioFileIndex());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{lastAudioFilePosition:");
        sbB.append(realmGet$lastAudioFilePosition());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{subscriptionAvailable:");
        sbB.append(realmGet$subscriptionAvailable());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{showOverlay:");
        sbB.append(realmGet$showOverlay());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{highlightVersionNumber:");
        i0.d(sbB, realmGet$highlightVersionNumber() != null ? realmGet$highlightVersionNumber() : "null", "}", ",", "{ownershipState:");
        sbB.append(realmGet$ownershipState());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{read:");
        sbB.append(realmGet$read());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{doneDate:");
        i0.d(sbB, realmGet$doneDate() != null ? realmGet$doneDate() : "null", "}", ",", "{doneTime:");
        sbB.append(realmGet$doneTime());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{lastReadingTime:");
        sbB.append(realmGet$lastReadingTime());
        sbB.append("}");
        sbB.append(",");
        sbB.append("{lastActivityTime:");
        sbB.append(realmGet$lastActivityTime());
        return h0.a(sbB, "}", "]");
    }
}

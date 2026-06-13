package io.realm;

import defpackage.Cdo;
import defpackage.bx3;
import defpackage.d92;
import defpackage.dx3;
import defpackage.e92;
import defpackage.eo;
import defpackage.fr2;
import defpackage.gr2;
import defpackage.h43;
import defpackage.jp;
import defpackage.l43;
import defpackage.np;
import defpackage.nr2;
import defpackage.qs1;
import defpackage.qz2;
import defpackage.r50;
import defpackage.u23;
import defpackage.up2;
import defpackage.ur2;
import defpackage.uu2;
import defpackage.vp2;
import defpackage.vu2;
import defpackage.w23;
import defpackage.w61;
import defpackage.zn;
import io.realm.a;
import io.realm.annotations.RealmModule;
import io.realm.c;
import io.realm.d;
import io.realm.e;
import io.realm.f;
import io.realm.g;
import io.realm.h;
import io.realm.i;
import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.j;
import io.realm.n;
import io.realm.o;
import io.realm.p;
import io.realm.q;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RealmModule
class DefaultRealmModuleMediator extends ur2 {
    public static final Set<Class<? extends gr2>> a;

    static {
        HashSet hashSet = new HashSet(12);
        hashSet.add(d92.class);
        hashSet.add(u23.class);
        hashSet.add(np.class);
        hashSet.add(w61.class);
        hashSet.add(jp.class);
        hashSet.add(qs1.class);
        hashSet.add(bx3.class);
        hashSet.add(Cdo.class);
        hashSet.add(h43.class);
        hashSet.add(up2.class);
        hashSet.add(uu2.class);
        hashSet.add(zn.class);
        a = Collections.unmodifiableSet(hashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b1  */
    @Override // defpackage.ur2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <E extends defpackage.gr2> E b(io.realm.l r18, E r19, boolean r20, java.util.Map<defpackage.gr2, defpackage.nr2> r21) {
        /*
            Method dump skipped, instruction units count: 2274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.realm.DefaultRealmModuleMediator.b(io.realm.l, gr2, boolean, java.util.Map):gr2");
    }

    @Override // defpackage.ur2
    public final r50 c(Class<? extends gr2> cls, OsSchemaInfo osSchemaInfo) {
        ur2.a(cls);
        if (cls.equals(d92.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo = i.c;
            return new i.a(osSchemaInfo);
        }
        if (cls.equals(u23.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo2 = o.c;
            return new o.a(osSchemaInfo);
        }
        if (cls.equals(np.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo3 = f.c;
            return new f.a(osSchemaInfo);
        }
        if (cls.equals(w61.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo4 = g.c;
            return new g.a(osSchemaInfo);
        }
        if (cls.equals(jp.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo5 = e.f;
            return new e.a(osSchemaInfo);
        }
        if (cls.equals(qs1.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo6 = h.d;
            return new h.a(osSchemaInfo);
        }
        if (cls.equals(bx3.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo7 = q.c;
            return new q.a(osSchemaInfo);
        }
        if (cls.equals(Cdo.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo8 = d.c;
            return new d.a(osSchemaInfo);
        }
        if (cls.equals(h43.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo9 = p.c;
            return new p.a(osSchemaInfo);
        }
        if (cls.equals(up2.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo10 = j.c;
            return new j.a(osSchemaInfo);
        }
        if (cls.equals(uu2.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo11 = n.d;
            return new n.a(osSchemaInfo);
        }
        if (!cls.equals(zn.class)) {
            throw ur2.f(cls);
        }
        OsObjectSchemaInfo osObjectSchemaInfo12 = c.d;
        return new c.a(osSchemaInfo);
    }

    @Override // defpackage.ur2
    public final gr2 d(gr2 gr2Var, Map map) {
        uu2 uu2Var;
        uu2 uu2Var2;
        up2 up2Var;
        up2 up2Var2;
        h43 h43Var;
        h43 h43Var2;
        Cdo cdo;
        Cdo cdo2;
        bx3 bx3Var;
        bx3 bx3Var2;
        u23 u23Var;
        u23 u23Var2;
        d92 d92Var;
        d92 d92Var2;
        Class<? super Object> superclass = gr2Var.getClass().getSuperclass();
        if (superclass.equals(d92.class)) {
            d92 d92Var3 = (d92) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo = i.c;
            HashMap map2 = (HashMap) map;
            nr2.a aVar = (nr2.a) map2.get(d92Var3);
            if (aVar == null) {
                d92Var = new d92();
                map2.put(d92Var3, new nr2.a(0, d92Var));
            } else {
                if (aVar.a <= 0) {
                    d92Var2 = (d92) aVar.b;
                    return (gr2) superclass.cast(d92Var2);
                }
                d92 d92Var4 = (d92) aVar.b;
                aVar.a = 0;
                d92Var = d92Var4;
            }
            d92Var.realmSet$id(d92Var3.realmGet$id());
            d92Var.realmSet$creationDate(d92Var3.realmGet$creationDate());
            d92Var.realmSet$seen(d92Var3.realmGet$seen());
            d92Var.realmSet$title(d92Var3.realmGet$title());
            d92Var.realmSet$description(d92Var3.realmGet$description());
            d92Var.realmSet$imageType(d92Var3.realmGet$imageType());
            d92Var.realmSet$image(d92Var3.realmGet$image());
            d92Var.realmSet$msg(d92Var3.realmGet$msg());
            d92Var.realmSet$url(d92Var3.realmGet$url());
            d92Var.realmSet$userId(d92Var3.realmGet$userId());
            d92Var2 = d92Var;
            return (gr2) superclass.cast(d92Var2);
        }
        if (superclass.equals(u23.class)) {
            u23 u23Var3 = (u23) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo2 = o.c;
            HashMap map3 = (HashMap) map;
            nr2.a aVar2 = (nr2.a) map3.get(u23Var3);
            if (aVar2 == null) {
                u23Var = new u23();
                map3.put(u23Var3, new nr2.a(0, u23Var));
            } else {
                if (aVar2.a <= 0) {
                    u23Var2 = (u23) aVar2.b;
                    return (gr2) superclass.cast(u23Var2);
                }
                u23 u23Var4 = (u23) aVar2.b;
                aVar2.a = 0;
                u23Var = u23Var4;
            }
            u23Var.realmSet$id(u23Var3.realmGet$id());
            u23Var.realmSet$bookId(u23Var3.realmGet$bookId());
            u23Var.realmSet$book(e.d(u23Var3.realmGet$book(), 1, map));
            u23Var2 = u23Var;
            return (gr2) superclass.cast(u23Var2);
        }
        if (superclass.equals(np.class)) {
            return (gr2) superclass.cast(f.d((np) gr2Var, 0, map));
        }
        if (superclass.equals(w61.class)) {
            return (gr2) superclass.cast(g.d((w61) gr2Var, 0, map));
        }
        if (superclass.equals(jp.class)) {
            return (gr2) superclass.cast(e.d((jp) gr2Var, 0, map));
        }
        if (superclass.equals(qs1.class)) {
            return (gr2) superclass.cast(h.d((qs1) gr2Var, 0, map));
        }
        if (superclass.equals(bx3.class)) {
            bx3 bx3Var3 = (bx3) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo3 = q.c;
            HashMap map4 = (HashMap) map;
            nr2.a aVar3 = (nr2.a) map4.get(bx3Var3);
            if (aVar3 == null) {
                bx3Var = new bx3();
                map4.put(bx3Var3, new nr2.a(0, bx3Var));
            } else {
                if (aVar3.a <= 0) {
                    bx3Var2 = (bx3) aVar3.b;
                    return (gr2) superclass.cast(bx3Var2);
                }
                bx3 bx3Var4 = (bx3) aVar3.b;
                aVar3.a = 0;
                bx3Var = bx3Var4;
            }
            bx3Var.realmSet$bookId(bx3Var3.realmGet$bookId());
            bx3Var2 = bx3Var;
            return (gr2) superclass.cast(bx3Var2);
        }
        if (superclass.equals(Cdo.class)) {
            Cdo cdo3 = (Cdo) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo4 = d.c;
            HashMap map5 = (HashMap) map;
            nr2.a aVar4 = (nr2.a) map5.get(cdo3);
            if (aVar4 == null) {
                cdo = new Cdo();
                map5.put(cdo3, new nr2.a(0, cdo));
            } else {
                if (aVar4.a <= 0) {
                    cdo2 = (Cdo) aVar4.b;
                    return (gr2) superclass.cast(cdo2);
                }
                Cdo cdo4 = (Cdo) aVar4.b;
                aVar4.a = 0;
                cdo = cdo4;
            }
            cdo.realmSet$id(cdo3.realmGet$id());
            cdo.realmSet$accountId(cdo3.realmGet$accountId());
            cdo.realmSet$bookId(cdo3.realmGet$bookId());
            cdo.realmSet$serverId(cdo3.realmGet$serverId());
            cdo.realmSet$localId(cdo3.realmGet$localId());
            cdo.realmSet$note(cdo3.realmGet$note());
            cdo.realmSet$chapterIndex(cdo3.realmGet$chapterIndex());
            cdo.realmSet$startAtomId(cdo3.realmGet$startAtomId());
            cdo.realmSet$startOffset(cdo3.realmGet$startOffset());
            cdo.realmSet$endAtomId(cdo3.realmGet$endAtomId());
            cdo.realmSet$endOffset(cdo3.realmGet$endOffset());
            cdo.realmSet$creationDate(cdo3.realmGet$creationDate());
            cdo.realmSet$colorIndex(cdo3.realmGet$colorIndex());
            cdo.realmSet$isChangesCommitted(cdo3.realmGet$isChangesCommitted());
            cdo.realmSet$state(cdo3.realmGet$state());
            cdo2 = cdo;
            return (gr2) superclass.cast(cdo2);
        }
        if (superclass.equals(h43.class)) {
            h43 h43Var3 = (h43) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo5 = p.c;
            HashMap map6 = (HashMap) map;
            nr2.a aVar5 = (nr2.a) map6.get(h43Var3);
            if (aVar5 == null) {
                h43Var = new h43();
                map6.put(h43Var3, new nr2.a(0, h43Var));
            } else {
                if (aVar5.a <= 0) {
                    h43Var2 = (h43) aVar5.b;
                    return (gr2) superclass.cast(h43Var2);
                }
                h43 h43Var4 = (h43) aVar5.b;
                aVar5.a = 0;
                h43Var = h43Var4;
            }
            h43Var.realmSet$id(h43Var3.realmGet$id());
            h43Var.realmSet$searchId(h43Var3.realmGet$searchId());
            h43Var.realmSet$searchType(h43Var3.realmGet$searchType());
            h43Var.realmSet$searchValue(h43Var3.realmGet$searchValue());
            h43Var2 = h43Var;
            return (gr2) superclass.cast(h43Var2);
        }
        if (superclass.equals(up2.class)) {
            up2 up2Var3 = (up2) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo6 = j.c;
            HashMap map7 = (HashMap) map;
            nr2.a aVar6 = (nr2.a) map7.get(up2Var3);
            if (aVar6 == null) {
                up2Var = new up2();
                map7.put(up2Var3, new nr2.a(0, up2Var));
            } else {
                if (aVar6.a <= 0) {
                    up2Var2 = (up2) aVar6.b;
                    return (gr2) superclass.cast(up2Var2);
                }
                up2 up2Var4 = (up2) aVar6.b;
                aVar6.a = 0;
                up2Var = up2Var4;
            }
            up2Var.realmSet$id(up2Var3.realmGet$id());
            up2Var.realmSet$localId(up2Var3.realmGet$localId());
            up2Var.realmSet$accountId(up2Var3.realmGet$accountId());
            up2Var.realmSet$bookId(up2Var3.realmGet$bookId());
            up2Var.realmSet$openedTime(up2Var3.realmGet$openedTime());
            up2Var.realmSet$closedTime(up2Var3.realmGet$closedTime());
            up2Var.realmSet$openedPosition(up2Var3.realmGet$openedPosition());
            up2Var.realmSet$closedPosition(up2Var3.realmGet$closedPosition());
            up2Var.realmSet$readTimeSec(up2Var3.realmGet$readTimeSec());
            up2Var.realmSet$fileType(up2Var3.realmGet$fileType());
            up2Var.realmSet$sign(up2Var3.realmGet$sign());
            up2Var2 = up2Var;
            return (gr2) superclass.cast(up2Var2);
        }
        if (!superclass.equals(uu2.class)) {
            if (superclass.equals(zn.class)) {
                return (gr2) superclass.cast(c.d((zn) gr2Var, 0, map));
            }
            throw ur2.f(superclass);
        }
        uu2 uu2Var3 = (uu2) gr2Var;
        OsObjectSchemaInfo osObjectSchemaInfo7 = n.d;
        HashMap map8 = (HashMap) map;
        nr2.a aVar7 = (nr2.a) map8.get(uu2Var3);
        if (aVar7 == null) {
            uu2Var = new uu2();
            map8.put(uu2Var3, new nr2.a(0, uu2Var));
        } else {
            if (aVar7.a <= 0) {
                uu2Var2 = (uu2) aVar7.b;
                return (gr2) superclass.cast(uu2Var2);
            }
            uu2 uu2Var4 = (uu2) aVar7.b;
            aVar7.a = 0;
            uu2Var = uu2Var4;
        }
        uu2Var.realmSet$id(uu2Var3.realmGet$id());
        uu2Var.realmSet$title(uu2Var3.realmGet$title());
        uu2Var.realmSet$hour(uu2Var3.realmGet$hour());
        uu2Var.realmSet$minute(uu2Var3.realmGet$minute());
        uu2Var.realmSet$repeatingDays(new fr2<>());
        uu2Var.realmGet$repeatingDays().addAll(uu2Var3.realmGet$repeatingDays());
        uu2Var.realmSet$hasRepeating(uu2Var3.realmGet$hasRepeating());
        uu2Var2 = uu2Var;
        return (gr2) superclass.cast(uu2Var2);
    }

    @Override // defpackage.ur2
    public final Map<Class<? extends gr2>, OsObjectSchemaInfo> e() {
        HashMap map = new HashMap(12);
        map.put(d92.class, i.c);
        map.put(u23.class, o.c);
        map.put(np.class, f.c);
        map.put(w61.class, g.c);
        map.put(jp.class, e.f);
        map.put(qs1.class, h.d);
        map.put(bx3.class, q.c);
        map.put(Cdo.class, d.c);
        map.put(h43.class, p.c);
        map.put(up2.class, j.c);
        map.put(uu2.class, n.d);
        map.put(zn.class, c.d);
        return map;
    }

    @Override // defpackage.ur2
    public final Set<Class<? extends gr2>> g() {
        return a;
    }

    @Override // defpackage.ur2
    public final String i(Class<? extends gr2> cls) {
        if (cls.equals(d92.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo = i.c;
            return d92.CLASS_NAME;
        }
        if (cls.equals(u23.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo2 = o.c;
            return u23.SEARCH_BOOK_HISTORY_CLASS;
        }
        if (cls.equals(np.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo3 = f.c;
            return "Bookmark";
        }
        if (cls.equals(w61.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo4 = g.c;
            return "GlobalTag";
        }
        if (cls.equals(jp.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo5 = e.f;
            return jp.BOOK_WRAPPER_CLASS;
        }
        if (cls.equals(qs1.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo6 = h.d;
            return qs1.CLASS_NAME;
        }
        if (cls.equals(bx3.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo7 = q.c;
            return bx3.WISHLIST_CLASS;
        }
        if (cls.equals(Cdo.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo8 = d.c;
            return Cdo.BOOK_HIGHLIGHT_CLASS;
        }
        if (cls.equals(h43.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo9 = p.c;
            return h43.SEARCH_INPUT_HISTORY_CLASS;
        }
        if (cls.equals(up2.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo10 = j.c;
            return up2.READING_EVENT_CLASS;
        }
        if (cls.equals(uu2.class)) {
            OsObjectSchemaInfo osObjectSchemaInfo11 = n.d;
            return uu2.REMINDER_WRAPPER_CLASS;
        }
        if (!cls.equals(zn.class)) {
            throw ur2.f(cls);
        }
        OsObjectSchemaInfo osObjectSchemaInfo12 = c.d;
        return zn.BOOK_FILE_CLASS;
    }

    @Override // defpackage.ur2
    public final void j(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        long j;
        long jNativeFindFirstInt;
        long j2;
        long jNativeFindFirstInt2;
        long j3;
        long jNativeFindFirstInt3;
        long j4;
        long jNativeFindFirstInt4;
        long j5;
        long jNativeFindFirstInt5;
        long j6;
        long jNativeFindFirstInt6;
        Class<?> superclass = gr2Var instanceof nr2 ? gr2Var.getClass().getSuperclass() : gr2Var.getClass();
        if (superclass.equals(d92.class)) {
            e92 e92Var = (d92) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo = i.c;
            if (e92Var instanceof nr2) {
                nr2 nr2Var = (nr2) e92Var;
                if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var.b().c.a();
                    return;
                }
            }
            Table tableI0 = lVar.i0(d92.class);
            long j7 = tableI0.a;
            i.a aVar = (i.a) lVar.j.b(d92.class);
            long j8 = aVar.c;
            Integer numValueOf = Integer.valueOf(e92Var.realmGet$id());
            if (numValueOf != null) {
                j6 = j8;
                jNativeFindFirstInt6 = Table.nativeFindFirstInt(j7, j8, e92Var.realmGet$id());
            } else {
                j6 = j8;
                jNativeFindFirstInt6 = -1;
            }
            if (jNativeFindFirstInt6 != -1) {
                Table.D(numValueOf);
                throw null;
            }
            long jCreateRowWithPrimaryKey = OsObject.createRowWithPrimaryKey(tableI0, j6, Integer.valueOf(e92Var.realmGet$id()));
            ((HashMap) map).put(e92Var, Long.valueOf(jCreateRowWithPrimaryKey));
            String strRealmGet$creationDate = e92Var.realmGet$creationDate();
            if (strRealmGet$creationDate != null) {
                Table.nativeSetString(j7, aVar.d, jCreateRowWithPrimaryKey, strRealmGet$creationDate, false);
            }
            Table.nativeSetBoolean(j7, aVar.e, jCreateRowWithPrimaryKey, e92Var.realmGet$seen(), false);
            String strRealmGet$title = e92Var.realmGet$title();
            if (strRealmGet$title != null) {
                Table.nativeSetString(j7, aVar.f, jCreateRowWithPrimaryKey, strRealmGet$title, false);
            }
            String strRealmGet$description = e92Var.realmGet$description();
            if (strRealmGet$description != null) {
                Table.nativeSetString(j7, aVar.g, jCreateRowWithPrimaryKey, strRealmGet$description, false);
            }
            Table.nativeSetLong(j7, aVar.h, jCreateRowWithPrimaryKey, e92Var.realmGet$imageType(), false);
            String strRealmGet$image = e92Var.realmGet$image();
            if (strRealmGet$image != null) {
                Table.nativeSetString(j7, aVar.i, jCreateRowWithPrimaryKey, strRealmGet$image, false);
            }
            String strRealmGet$msg = e92Var.realmGet$msg();
            if (strRealmGet$msg != null) {
                Table.nativeSetString(j7, aVar.j, jCreateRowWithPrimaryKey, strRealmGet$msg, false);
            }
            String strRealmGet$url = e92Var.realmGet$url();
            if (strRealmGet$url != null) {
                Table.nativeSetString(j7, aVar.k, jCreateRowWithPrimaryKey, strRealmGet$url, false);
            }
            Table.nativeSetLong(j7, aVar.l, jCreateRowWithPrimaryKey, e92Var.realmGet$userId(), false);
            return;
        }
        if (superclass.equals(u23.class)) {
            w23 w23Var = (u23) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo2 = o.c;
            if (w23Var instanceof nr2) {
                nr2 nr2Var2 = (nr2) w23Var;
                if (nr2Var2.b().e != null && nr2Var2.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var2.b().c.a();
                    return;
                }
            }
            Table tableI02 = lVar.i0(u23.class);
            long j9 = tableI02.a;
            o.a aVar2 = (o.a) lVar.j.b(u23.class);
            long j10 = aVar2.c;
            Integer numValueOf2 = Integer.valueOf(w23Var.realmGet$id());
            if (numValueOf2 != null) {
                j5 = j10;
                jNativeFindFirstInt5 = Table.nativeFindFirstInt(j9, j10, w23Var.realmGet$id());
            } else {
                j5 = j10;
                jNativeFindFirstInt5 = -1;
            }
            if (jNativeFindFirstInt5 != -1) {
                Table.D(numValueOf2);
                throw null;
            }
            long jCreateRowWithPrimaryKey2 = OsObject.createRowWithPrimaryKey(tableI02, j5, Integer.valueOf(w23Var.realmGet$id()));
            HashMap map2 = (HashMap) map;
            map2.put(w23Var, Long.valueOf(jCreateRowWithPrimaryKey2));
            Table.nativeSetLong(j9, aVar2.d, jCreateRowWithPrimaryKey2, w23Var.realmGet$bookId(), false);
            jp jpVarRealmGet$book = w23Var.realmGet$book();
            if (jpVarRealmGet$book != null) {
                Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(e.g(lVar, jpVarRealmGet$book, map));
                }
                Table.nativeSetLink(j9, aVar2.e, jCreateRowWithPrimaryKey2, lValueOf.longValue(), false);
                return;
            }
            return;
        }
        if (superclass.equals(np.class)) {
            f.g(lVar, (np) gr2Var, map);
            return;
        }
        if (superclass.equals(w61.class)) {
            g.g(lVar, (w61) gr2Var, map);
            return;
        }
        if (superclass.equals(jp.class)) {
            e.g(lVar, (jp) gr2Var, map);
            return;
        }
        if (superclass.equals(qs1.class)) {
            h.g(lVar, (qs1) gr2Var, map);
            return;
        }
        if (superclass.equals(bx3.class)) {
            dx3 dx3Var = (bx3) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo3 = q.c;
            if (dx3Var instanceof nr2) {
                nr2 nr2Var3 = (nr2) dx3Var;
                if (nr2Var3.b().e != null && nr2Var3.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var3.b().c.a();
                    return;
                }
            }
            Table tableI03 = lVar.i0(bx3.class);
            long j11 = tableI03.a;
            long j12 = ((q.a) lVar.j.b(bx3.class)).c;
            Integer numValueOf3 = Integer.valueOf(dx3Var.realmGet$bookId());
            if ((numValueOf3 != null ? Table.nativeFindFirstInt(j11, j12, dx3Var.realmGet$bookId()) : -1L) == -1) {
                ((HashMap) map).put(dx3Var, Long.valueOf(OsObject.createRowWithPrimaryKey(tableI03, j12, Integer.valueOf(dx3Var.realmGet$bookId()))));
                return;
            } else {
                Table.D(numValueOf3);
                throw null;
            }
        }
        if (superclass.equals(Cdo.class)) {
            eo eoVar = (Cdo) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo4 = d.c;
            if (eoVar instanceof nr2) {
                nr2 nr2Var4 = (nr2) eoVar;
                if (nr2Var4.b().e != null && nr2Var4.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var4.b().c.a();
                    return;
                }
            }
            Table tableI04 = lVar.i0(Cdo.class);
            long j13 = tableI04.a;
            d.a aVar3 = (d.a) lVar.j.b(Cdo.class);
            long j14 = aVar3.c;
            Integer numValueOf4 = Integer.valueOf(eoVar.realmGet$id());
            if (numValueOf4 != null) {
                j4 = j14;
                jNativeFindFirstInt4 = Table.nativeFindFirstInt(j13, j14, eoVar.realmGet$id());
            } else {
                j4 = j14;
                jNativeFindFirstInt4 = -1;
            }
            if (jNativeFindFirstInt4 != -1) {
                Table.D(numValueOf4);
                throw null;
            }
            long jCreateRowWithPrimaryKey3 = OsObject.createRowWithPrimaryKey(tableI04, j4, Integer.valueOf(eoVar.realmGet$id()));
            ((HashMap) map).put(eoVar, Long.valueOf(jCreateRowWithPrimaryKey3));
            Table.nativeSetLong(j13, aVar3.d, jCreateRowWithPrimaryKey3, eoVar.realmGet$accountId(), false);
            Table.nativeSetLong(j13, aVar3.e, jCreateRowWithPrimaryKey3, eoVar.realmGet$bookId(), false);
            String strRealmGet$serverId = eoVar.realmGet$serverId();
            if (strRealmGet$serverId != null) {
                Table.nativeSetString(j13, aVar3.f, jCreateRowWithPrimaryKey3, strRealmGet$serverId, false);
            }
            String strRealmGet$localId = eoVar.realmGet$localId();
            if (strRealmGet$localId != null) {
                Table.nativeSetString(j13, aVar3.g, jCreateRowWithPrimaryKey3, strRealmGet$localId, false);
            }
            String strRealmGet$note = eoVar.realmGet$note();
            if (strRealmGet$note != null) {
                Table.nativeSetString(j13, aVar3.h, jCreateRowWithPrimaryKey3, strRealmGet$note, false);
            }
            Table.nativeSetLong(j13, aVar3.i, jCreateRowWithPrimaryKey3, eoVar.realmGet$chapterIndex(), false);
            Table.nativeSetLong(j13, aVar3.j, jCreateRowWithPrimaryKey3, eoVar.realmGet$startAtomId(), false);
            Table.nativeSetLong(j13, aVar3.k, jCreateRowWithPrimaryKey3, eoVar.realmGet$startOffset(), false);
            Table.nativeSetLong(j13, aVar3.l, jCreateRowWithPrimaryKey3, eoVar.realmGet$endAtomId(), false);
            Table.nativeSetLong(j13, aVar3.m, jCreateRowWithPrimaryKey3, eoVar.realmGet$endOffset(), false);
            Date dateRealmGet$creationDate = eoVar.realmGet$creationDate();
            if (dateRealmGet$creationDate != null) {
                Table.nativeSetTimestamp(j13, aVar3.n, jCreateRowWithPrimaryKey3, dateRealmGet$creationDate.getTime(), false);
            }
            Table.nativeSetLong(j13, aVar3.o, jCreateRowWithPrimaryKey3, eoVar.realmGet$colorIndex(), false);
            Table.nativeSetBoolean(j13, aVar3.p, jCreateRowWithPrimaryKey3, eoVar.realmGet$isChangesCommitted(), false);
            Table.nativeSetLong(j13, aVar3.q, jCreateRowWithPrimaryKey3, eoVar.realmGet$state(), false);
            return;
        }
        if (superclass.equals(h43.class)) {
            l43 l43Var = (h43) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo5 = p.c;
            if (l43Var instanceof nr2) {
                nr2 nr2Var5 = (nr2) l43Var;
                if (nr2Var5.b().e != null && nr2Var5.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var5.b().c.a();
                    return;
                }
            }
            Table tableI05 = lVar.i0(h43.class);
            long j15 = tableI05.a;
            p.a aVar4 = (p.a) lVar.j.b(h43.class);
            long j16 = aVar4.c;
            Integer numValueOf5 = Integer.valueOf(l43Var.realmGet$id());
            if (numValueOf5 != null) {
                j3 = j16;
                jNativeFindFirstInt3 = Table.nativeFindFirstInt(j15, j16, l43Var.realmGet$id());
            } else {
                j3 = j16;
                jNativeFindFirstInt3 = -1;
            }
            if (jNativeFindFirstInt3 != -1) {
                Table.D(numValueOf5);
                throw null;
            }
            long jCreateRowWithPrimaryKey4 = OsObject.createRowWithPrimaryKey(tableI05, j3, Integer.valueOf(l43Var.realmGet$id()));
            ((HashMap) map).put(l43Var, Long.valueOf(jCreateRowWithPrimaryKey4));
            Table.nativeSetLong(j15, aVar4.d, jCreateRowWithPrimaryKey4, l43Var.realmGet$searchId(), false);
            String strRealmGet$searchType = l43Var.realmGet$searchType();
            if (strRealmGet$searchType != null) {
                Table.nativeSetString(j15, aVar4.e, jCreateRowWithPrimaryKey4, strRealmGet$searchType, false);
            }
            String strRealmGet$searchValue = l43Var.realmGet$searchValue();
            if (strRealmGet$searchValue != null) {
                Table.nativeSetString(j15, aVar4.f, jCreateRowWithPrimaryKey4, strRealmGet$searchValue, false);
                return;
            }
            return;
        }
        if (!superclass.equals(up2.class)) {
            if (!superclass.equals(uu2.class)) {
                if (!superclass.equals(zn.class)) {
                    throw ur2.f(superclass);
                }
                c.g(lVar, (zn) gr2Var, map);
                return;
            }
            vu2 vu2Var = (uu2) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo6 = n.d;
            if (vu2Var instanceof nr2) {
                nr2 nr2Var6 = (nr2) vu2Var;
                if (nr2Var6.b().e != null && nr2Var6.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var6.b().c.a();
                    return;
                }
            }
            Table tableI06 = lVar.i0(uu2.class);
            long j17 = tableI06.a;
            n.a aVar5 = (n.a) lVar.j.b(uu2.class);
            long j18 = aVar5.c;
            Integer numValueOf6 = Integer.valueOf(vu2Var.realmGet$id());
            if (numValueOf6 != null) {
                j = j18;
                jNativeFindFirstInt = Table.nativeFindFirstInt(j17, j18, vu2Var.realmGet$id());
            } else {
                j = j18;
                jNativeFindFirstInt = -1;
            }
            if (jNativeFindFirstInt != -1) {
                Table.D(numValueOf6);
                throw null;
            }
            long jCreateRowWithPrimaryKey5 = OsObject.createRowWithPrimaryKey(tableI06, j, Integer.valueOf(vu2Var.realmGet$id()));
            ((HashMap) map).put(vu2Var, Long.valueOf(jCreateRowWithPrimaryKey5));
            String strRealmGet$title2 = vu2Var.realmGet$title();
            if (strRealmGet$title2 != null) {
                Table.nativeSetString(j17, aVar5.d, jCreateRowWithPrimaryKey5, strRealmGet$title2, false);
            }
            Table.nativeSetLong(j17, aVar5.e, jCreateRowWithPrimaryKey5, vu2Var.realmGet$hour(), false);
            Table.nativeSetLong(j17, aVar5.f, jCreateRowWithPrimaryKey5, vu2Var.realmGet$minute(), false);
            fr2<Integer> fr2VarRealmGet$repeatingDays = vu2Var.realmGet$repeatingDays();
            if (fr2VarRealmGet$repeatingDays != null) {
                OsList osList = new OsList(tableI06.o(jCreateRowWithPrimaryKey5), aVar5.g);
                for (Integer num : fr2VarRealmGet$repeatingDays) {
                    if (num == null) {
                        osList.g();
                    } else {
                        osList.f(num.longValue());
                    }
                }
            }
            Table.nativeSetBoolean(j17, aVar5.h, jCreateRowWithPrimaryKey5, vu2Var.realmGet$hasRepeating(), false);
            return;
        }
        vp2 vp2Var = (up2) gr2Var;
        OsObjectSchemaInfo osObjectSchemaInfo7 = j.c;
        if (vp2Var instanceof nr2) {
            nr2 nr2Var7 = (nr2) vp2Var;
            if (nr2Var7.b().e != null && nr2Var7.b().e.b.c.equals(lVar.b.c)) {
                nr2Var7.b().c.a();
                return;
            }
        }
        Table tableI07 = lVar.i0(up2.class);
        long j19 = tableI07.a;
        j.a aVar6 = (j.a) lVar.j.b(up2.class);
        long j20 = aVar6.c;
        Integer numValueOf7 = Integer.valueOf(vp2Var.realmGet$id());
        if (numValueOf7 != null) {
            j2 = j20;
            jNativeFindFirstInt2 = Table.nativeFindFirstInt(j19, j20, vp2Var.realmGet$id());
        } else {
            j2 = j20;
            jNativeFindFirstInt2 = -1;
        }
        if (jNativeFindFirstInt2 != -1) {
            Table.D(numValueOf7);
            throw null;
        }
        long jCreateRowWithPrimaryKey6 = OsObject.createRowWithPrimaryKey(tableI07, j2, Integer.valueOf(vp2Var.realmGet$id()));
        ((HashMap) map).put(vp2Var, Long.valueOf(jCreateRowWithPrimaryKey6));
        String strRealmGet$localId2 = vp2Var.realmGet$localId();
        if (strRealmGet$localId2 != null) {
            Table.nativeSetString(j19, aVar6.d, jCreateRowWithPrimaryKey6, strRealmGet$localId2, false);
        }
        Table.nativeSetLong(j19, aVar6.e, jCreateRowWithPrimaryKey6, vp2Var.realmGet$accountId(), false);
        Table.nativeSetLong(j19, aVar6.f, jCreateRowWithPrimaryKey6, vp2Var.realmGet$bookId(), false);
        Date dateRealmGet$openedTime = vp2Var.realmGet$openedTime();
        if (dateRealmGet$openedTime != null) {
            Table.nativeSetTimestamp(j19, aVar6.g, jCreateRowWithPrimaryKey6, dateRealmGet$openedTime.getTime(), false);
        }
        Date dateRealmGet$closedTime = vp2Var.realmGet$closedTime();
        if (dateRealmGet$closedTime != null) {
            Table.nativeSetTimestamp(j19, aVar6.h, jCreateRowWithPrimaryKey6, dateRealmGet$closedTime.getTime(), false);
        }
        String strRealmGet$openedPosition = vp2Var.realmGet$openedPosition();
        if (strRealmGet$openedPosition != null) {
            Table.nativeSetString(j19, aVar6.i, jCreateRowWithPrimaryKey6, strRealmGet$openedPosition, false);
        }
        String strRealmGet$closedPosition = vp2Var.realmGet$closedPosition();
        if (strRealmGet$closedPosition != null) {
            Table.nativeSetString(j19, aVar6.j, jCreateRowWithPrimaryKey6, strRealmGet$closedPosition, false);
        }
        String strRealmGet$readTimeSec = vp2Var.realmGet$readTimeSec();
        if (strRealmGet$readTimeSec != null) {
            Table.nativeSetString(j19, aVar6.k, jCreateRowWithPrimaryKey6, strRealmGet$readTimeSec, false);
        }
        Table.nativeSetLong(j19, aVar6.l, jCreateRowWithPrimaryKey6, vp2Var.realmGet$fileType(), false);
        String strRealmGet$sign = vp2Var.realmGet$sign();
        if (strRealmGet$sign != null) {
            Table.nativeSetString(j19, aVar6.m, jCreateRowWithPrimaryKey6, strRealmGet$sign, false);
        }
    }

    @Override // defpackage.ur2
    public final void k(l lVar, gr2 gr2Var, Map<gr2, Long> map) {
        long j;
        long jNativeFindFirstInt;
        long j2;
        long jNativeFindFirstInt2;
        long j3;
        long jNativeFindFirstInt3;
        long j4;
        long jNativeFindFirstInt4;
        long j5;
        long jNativeFindFirstInt5;
        long j6;
        long jNativeFindFirstInt6;
        Class<?> superclass = gr2Var instanceof nr2 ? gr2Var.getClass().getSuperclass() : gr2Var.getClass();
        if (superclass.equals(d92.class)) {
            e92 e92Var = (d92) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo = i.c;
            if (e92Var instanceof nr2) {
                nr2 nr2Var = (nr2) e92Var;
                if (nr2Var.b().e != null && nr2Var.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var.b().c.a();
                    return;
                }
            }
            Table tableI0 = lVar.i0(d92.class);
            long j7 = tableI0.a;
            i.a aVar = (i.a) lVar.j.b(d92.class);
            long j8 = aVar.c;
            if (Integer.valueOf(e92Var.realmGet$id()) != null) {
                j6 = j8;
                jNativeFindFirstInt6 = Table.nativeFindFirstInt(j7, j8, e92Var.realmGet$id());
            } else {
                j6 = j8;
                jNativeFindFirstInt6 = -1;
            }
            long jCreateRowWithPrimaryKey = jNativeFindFirstInt6 == -1 ? OsObject.createRowWithPrimaryKey(tableI0, j6, Integer.valueOf(e92Var.realmGet$id())) : jNativeFindFirstInt6;
            ((HashMap) map).put(e92Var, Long.valueOf(jCreateRowWithPrimaryKey));
            String strRealmGet$creationDate = e92Var.realmGet$creationDate();
            if (strRealmGet$creationDate != null) {
                Table.nativeSetString(j7, aVar.d, jCreateRowWithPrimaryKey, strRealmGet$creationDate, false);
            } else {
                Table.nativeSetNull(j7, aVar.d, jCreateRowWithPrimaryKey, false);
            }
            Table.nativeSetBoolean(j7, aVar.e, jCreateRowWithPrimaryKey, e92Var.realmGet$seen(), false);
            String strRealmGet$title = e92Var.realmGet$title();
            if (strRealmGet$title != null) {
                Table.nativeSetString(j7, aVar.f, jCreateRowWithPrimaryKey, strRealmGet$title, false);
            } else {
                Table.nativeSetNull(j7, aVar.f, jCreateRowWithPrimaryKey, false);
            }
            String strRealmGet$description = e92Var.realmGet$description();
            if (strRealmGet$description != null) {
                Table.nativeSetString(j7, aVar.g, jCreateRowWithPrimaryKey, strRealmGet$description, false);
            } else {
                Table.nativeSetNull(j7, aVar.g, jCreateRowWithPrimaryKey, false);
            }
            Table.nativeSetLong(j7, aVar.h, jCreateRowWithPrimaryKey, e92Var.realmGet$imageType(), false);
            String strRealmGet$image = e92Var.realmGet$image();
            if (strRealmGet$image != null) {
                Table.nativeSetString(j7, aVar.i, jCreateRowWithPrimaryKey, strRealmGet$image, false);
            } else {
                Table.nativeSetNull(j7, aVar.i, jCreateRowWithPrimaryKey, false);
            }
            String strRealmGet$msg = e92Var.realmGet$msg();
            if (strRealmGet$msg != null) {
                Table.nativeSetString(j7, aVar.j, jCreateRowWithPrimaryKey, strRealmGet$msg, false);
            } else {
                Table.nativeSetNull(j7, aVar.j, jCreateRowWithPrimaryKey, false);
            }
            String strRealmGet$url = e92Var.realmGet$url();
            if (strRealmGet$url != null) {
                Table.nativeSetString(j7, aVar.k, jCreateRowWithPrimaryKey, strRealmGet$url, false);
            } else {
                Table.nativeSetNull(j7, aVar.k, jCreateRowWithPrimaryKey, false);
            }
            Table.nativeSetLong(j7, aVar.l, jCreateRowWithPrimaryKey, e92Var.realmGet$userId(), false);
            return;
        }
        if (superclass.equals(u23.class)) {
            w23 w23Var = (u23) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo2 = o.c;
            if (w23Var instanceof nr2) {
                nr2 nr2Var2 = (nr2) w23Var;
                if (nr2Var2.b().e != null && nr2Var2.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var2.b().c.a();
                    return;
                }
            }
            Table tableI02 = lVar.i0(u23.class);
            long j9 = tableI02.a;
            o.a aVar2 = (o.a) lVar.j.b(u23.class);
            long j10 = aVar2.c;
            if (Integer.valueOf(w23Var.realmGet$id()) != null) {
                j5 = j10;
                jNativeFindFirstInt5 = Table.nativeFindFirstInt(j9, j10, w23Var.realmGet$id());
            } else {
                j5 = j10;
                jNativeFindFirstInt5 = -1;
            }
            long jCreateRowWithPrimaryKey2 = jNativeFindFirstInt5 == -1 ? OsObject.createRowWithPrimaryKey(tableI02, j5, Integer.valueOf(w23Var.realmGet$id())) : jNativeFindFirstInt5;
            HashMap map2 = (HashMap) map;
            map2.put(w23Var, Long.valueOf(jCreateRowWithPrimaryKey2));
            Table.nativeSetLong(j9, aVar2.d, jCreateRowWithPrimaryKey2, w23Var.realmGet$bookId(), false);
            jp jpVarRealmGet$book = w23Var.realmGet$book();
            if (jpVarRealmGet$book == null) {
                Table.nativeNullifyLink(j9, aVar2.e, jCreateRowWithPrimaryKey2);
                return;
            }
            Long lValueOf = (Long) map2.get(jpVarRealmGet$book);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(e.h(lVar, jpVarRealmGet$book, map));
            }
            Table.nativeSetLink(j9, aVar2.e, jCreateRowWithPrimaryKey2, lValueOf.longValue(), false);
            return;
        }
        if (superclass.equals(np.class)) {
            f.h(lVar, (np) gr2Var, map);
            return;
        }
        if (superclass.equals(w61.class)) {
            g.h(lVar, (w61) gr2Var, map);
            return;
        }
        if (superclass.equals(jp.class)) {
            e.h(lVar, (jp) gr2Var, map);
            return;
        }
        if (superclass.equals(qs1.class)) {
            h.h(lVar, (qs1) gr2Var, map);
            return;
        }
        if (superclass.equals(bx3.class)) {
            dx3 dx3Var = (bx3) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo3 = q.c;
            if (dx3Var instanceof nr2) {
                nr2 nr2Var3 = (nr2) dx3Var;
                if (nr2Var3.b().e != null && nr2Var3.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var3.b().c.a();
                    return;
                }
            }
            Table tableI03 = lVar.i0(bx3.class);
            long j11 = tableI03.a;
            long j12 = ((q.a) lVar.j.b(bx3.class)).c;
            long jNativeFindFirstInt7 = Integer.valueOf(dx3Var.realmGet$bookId()) != null ? Table.nativeFindFirstInt(j11, j12, dx3Var.realmGet$bookId()) : -1L;
            if (jNativeFindFirstInt7 == -1) {
                jNativeFindFirstInt7 = OsObject.createRowWithPrimaryKey(tableI03, j12, Integer.valueOf(dx3Var.realmGet$bookId()));
            }
            ((HashMap) map).put(dx3Var, Long.valueOf(jNativeFindFirstInt7));
            return;
        }
        if (superclass.equals(Cdo.class)) {
            eo eoVar = (Cdo) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo4 = d.c;
            if (eoVar instanceof nr2) {
                nr2 nr2Var4 = (nr2) eoVar;
                if (nr2Var4.b().e != null && nr2Var4.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var4.b().c.a();
                    return;
                }
            }
            Table tableI04 = lVar.i0(Cdo.class);
            long j13 = tableI04.a;
            d.a aVar3 = (d.a) lVar.j.b(Cdo.class);
            long j14 = aVar3.c;
            if (Integer.valueOf(eoVar.realmGet$id()) != null) {
                j4 = j14;
                jNativeFindFirstInt4 = Table.nativeFindFirstInt(j13, j14, eoVar.realmGet$id());
            } else {
                j4 = j14;
                jNativeFindFirstInt4 = -1;
            }
            long jCreateRowWithPrimaryKey3 = jNativeFindFirstInt4 == -1 ? OsObject.createRowWithPrimaryKey(tableI04, j4, Integer.valueOf(eoVar.realmGet$id())) : jNativeFindFirstInt4;
            ((HashMap) map).put(eoVar, Long.valueOf(jCreateRowWithPrimaryKey3));
            long j15 = jCreateRowWithPrimaryKey3;
            Table.nativeSetLong(j13, aVar3.d, j15, eoVar.realmGet$accountId(), false);
            Table.nativeSetLong(j13, aVar3.e, j15, eoVar.realmGet$bookId(), false);
            String strRealmGet$serverId = eoVar.realmGet$serverId();
            if (strRealmGet$serverId != null) {
                Table.nativeSetString(j13, aVar3.f, jCreateRowWithPrimaryKey3, strRealmGet$serverId, false);
            } else {
                Table.nativeSetNull(j13, aVar3.f, jCreateRowWithPrimaryKey3, false);
            }
            String strRealmGet$localId = eoVar.realmGet$localId();
            if (strRealmGet$localId != null) {
                Table.nativeSetString(j13, aVar3.g, jCreateRowWithPrimaryKey3, strRealmGet$localId, false);
            } else {
                Table.nativeSetNull(j13, aVar3.g, jCreateRowWithPrimaryKey3, false);
            }
            String strRealmGet$note = eoVar.realmGet$note();
            if (strRealmGet$note != null) {
                Table.nativeSetString(j13, aVar3.h, jCreateRowWithPrimaryKey3, strRealmGet$note, false);
            } else {
                Table.nativeSetNull(j13, aVar3.h, jCreateRowWithPrimaryKey3, false);
            }
            long j16 = jCreateRowWithPrimaryKey3;
            Table.nativeSetLong(j13, aVar3.i, j16, eoVar.realmGet$chapterIndex(), false);
            Table.nativeSetLong(j13, aVar3.j, j16, eoVar.realmGet$startAtomId(), false);
            Table.nativeSetLong(j13, aVar3.k, j16, eoVar.realmGet$startOffset(), false);
            Table.nativeSetLong(j13, aVar3.l, j16, eoVar.realmGet$endAtomId(), false);
            Table.nativeSetLong(j13, aVar3.m, j16, eoVar.realmGet$endOffset(), false);
            Date dateRealmGet$creationDate = eoVar.realmGet$creationDate();
            if (dateRealmGet$creationDate != null) {
                Table.nativeSetTimestamp(j13, aVar3.n, jCreateRowWithPrimaryKey3, dateRealmGet$creationDate.getTime(), false);
            } else {
                Table.nativeSetNull(j13, aVar3.n, jCreateRowWithPrimaryKey3, false);
            }
            long j17 = jCreateRowWithPrimaryKey3;
            Table.nativeSetLong(j13, aVar3.o, j17, eoVar.realmGet$colorIndex(), false);
            Table.nativeSetBoolean(j13, aVar3.p, j17, eoVar.realmGet$isChangesCommitted(), false);
            Table.nativeSetLong(j13, aVar3.q, j17, eoVar.realmGet$state(), false);
            return;
        }
        if (superclass.equals(h43.class)) {
            l43 l43Var = (h43) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo5 = p.c;
            if (l43Var instanceof nr2) {
                nr2 nr2Var5 = (nr2) l43Var;
                if (nr2Var5.b().e != null && nr2Var5.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var5.b().c.a();
                    return;
                }
            }
            Table tableI05 = lVar.i0(h43.class);
            long j18 = tableI05.a;
            p.a aVar4 = (p.a) lVar.j.b(h43.class);
            long j19 = aVar4.c;
            if (Integer.valueOf(l43Var.realmGet$id()) != null) {
                j3 = j19;
                jNativeFindFirstInt3 = Table.nativeFindFirstInt(j18, j19, l43Var.realmGet$id());
            } else {
                j3 = j19;
                jNativeFindFirstInt3 = -1;
            }
            long jCreateRowWithPrimaryKey4 = jNativeFindFirstInt3 == -1 ? OsObject.createRowWithPrimaryKey(tableI05, j3, Integer.valueOf(l43Var.realmGet$id())) : jNativeFindFirstInt3;
            ((HashMap) map).put(l43Var, Long.valueOf(jCreateRowWithPrimaryKey4));
            Table.nativeSetLong(j18, aVar4.d, jCreateRowWithPrimaryKey4, l43Var.realmGet$searchId(), false);
            String strRealmGet$searchType = l43Var.realmGet$searchType();
            if (strRealmGet$searchType != null) {
                Table.nativeSetString(j18, aVar4.e, jCreateRowWithPrimaryKey4, strRealmGet$searchType, false);
            } else {
                Table.nativeSetNull(j18, aVar4.e, jCreateRowWithPrimaryKey4, false);
            }
            String strRealmGet$searchValue = l43Var.realmGet$searchValue();
            if (strRealmGet$searchValue != null) {
                Table.nativeSetString(j18, aVar4.f, jCreateRowWithPrimaryKey4, strRealmGet$searchValue, false);
                return;
            } else {
                Table.nativeSetNull(j18, aVar4.f, jCreateRowWithPrimaryKey4, false);
                return;
            }
        }
        if (!superclass.equals(up2.class)) {
            if (!superclass.equals(uu2.class)) {
                if (!superclass.equals(zn.class)) {
                    throw ur2.f(superclass);
                }
                c.h(lVar, (zn) gr2Var, map);
                return;
            }
            vu2 vu2Var = (uu2) gr2Var;
            OsObjectSchemaInfo osObjectSchemaInfo6 = n.d;
            if (vu2Var instanceof nr2) {
                nr2 nr2Var6 = (nr2) vu2Var;
                if (nr2Var6.b().e != null && nr2Var6.b().e.b.c.equals(lVar.b.c)) {
                    nr2Var6.b().c.a();
                    return;
                }
            }
            Table tableI06 = lVar.i0(uu2.class);
            long j20 = tableI06.a;
            n.a aVar5 = (n.a) lVar.j.b(uu2.class);
            long j21 = aVar5.c;
            if (Integer.valueOf(vu2Var.realmGet$id()) != null) {
                j = j21;
                jNativeFindFirstInt = Table.nativeFindFirstInt(j20, j21, vu2Var.realmGet$id());
            } else {
                j = j21;
                jNativeFindFirstInt = -1;
            }
            long jCreateRowWithPrimaryKey5 = jNativeFindFirstInt == -1 ? OsObject.createRowWithPrimaryKey(tableI06, j, Integer.valueOf(vu2Var.realmGet$id())) : jNativeFindFirstInt;
            ((HashMap) map).put(vu2Var, Long.valueOf(jCreateRowWithPrimaryKey5));
            String strRealmGet$title2 = vu2Var.realmGet$title();
            if (strRealmGet$title2 != null) {
                Table.nativeSetString(j20, aVar5.d, jCreateRowWithPrimaryKey5, strRealmGet$title2, false);
            } else {
                Table.nativeSetNull(j20, aVar5.d, jCreateRowWithPrimaryKey5, false);
            }
            Table.nativeSetLong(j20, aVar5.e, jCreateRowWithPrimaryKey5, vu2Var.realmGet$hour(), false);
            Table.nativeSetLong(j20, aVar5.f, jCreateRowWithPrimaryKey5, vu2Var.realmGet$minute(), false);
            OsList osList = new OsList(tableI06.o(jCreateRowWithPrimaryKey5), aVar5.g);
            osList.A();
            fr2<Integer> fr2VarRealmGet$repeatingDays = vu2Var.realmGet$repeatingDays();
            if (fr2VarRealmGet$repeatingDays != null) {
                for (Integer num : fr2VarRealmGet$repeatingDays) {
                    if (num == null) {
                        osList.g();
                    } else {
                        osList.f(num.longValue());
                    }
                }
            }
            Table.nativeSetBoolean(j20, aVar5.h, jCreateRowWithPrimaryKey5, vu2Var.realmGet$hasRepeating(), false);
            return;
        }
        vp2 vp2Var = (up2) gr2Var;
        OsObjectSchemaInfo osObjectSchemaInfo7 = j.c;
        if (vp2Var instanceof nr2) {
            nr2 nr2Var7 = (nr2) vp2Var;
            if (nr2Var7.b().e != null && nr2Var7.b().e.b.c.equals(lVar.b.c)) {
                nr2Var7.b().c.a();
                return;
            }
        }
        Table tableI07 = lVar.i0(up2.class);
        long j22 = tableI07.a;
        j.a aVar6 = (j.a) lVar.j.b(up2.class);
        long j23 = aVar6.c;
        if (Integer.valueOf(vp2Var.realmGet$id()) != null) {
            j2 = j23;
            jNativeFindFirstInt2 = Table.nativeFindFirstInt(j22, j23, vp2Var.realmGet$id());
        } else {
            j2 = j23;
            jNativeFindFirstInt2 = -1;
        }
        long jCreateRowWithPrimaryKey6 = jNativeFindFirstInt2 == -1 ? OsObject.createRowWithPrimaryKey(tableI07, j2, Integer.valueOf(vp2Var.realmGet$id())) : jNativeFindFirstInt2;
        ((HashMap) map).put(vp2Var, Long.valueOf(jCreateRowWithPrimaryKey6));
        String strRealmGet$localId2 = vp2Var.realmGet$localId();
        if (strRealmGet$localId2 != null) {
            Table.nativeSetString(j22, aVar6.d, jCreateRowWithPrimaryKey6, strRealmGet$localId2, false);
        } else {
            Table.nativeSetNull(j22, aVar6.d, jCreateRowWithPrimaryKey6, false);
        }
        long j24 = jCreateRowWithPrimaryKey6;
        Table.nativeSetLong(j22, aVar6.e, j24, vp2Var.realmGet$accountId(), false);
        Table.nativeSetLong(j22, aVar6.f, j24, vp2Var.realmGet$bookId(), false);
        Date dateRealmGet$openedTime = vp2Var.realmGet$openedTime();
        if (dateRealmGet$openedTime != null) {
            Table.nativeSetTimestamp(j22, aVar6.g, jCreateRowWithPrimaryKey6, dateRealmGet$openedTime.getTime(), false);
        } else {
            Table.nativeSetNull(j22, aVar6.g, jCreateRowWithPrimaryKey6, false);
        }
        Date dateRealmGet$closedTime = vp2Var.realmGet$closedTime();
        if (dateRealmGet$closedTime != null) {
            Table.nativeSetTimestamp(j22, aVar6.h, jCreateRowWithPrimaryKey6, dateRealmGet$closedTime.getTime(), false);
        } else {
            Table.nativeSetNull(j22, aVar6.h, jCreateRowWithPrimaryKey6, false);
        }
        String strRealmGet$openedPosition = vp2Var.realmGet$openedPosition();
        if (strRealmGet$openedPosition != null) {
            Table.nativeSetString(j22, aVar6.i, jCreateRowWithPrimaryKey6, strRealmGet$openedPosition, false);
        } else {
            Table.nativeSetNull(j22, aVar6.i, jCreateRowWithPrimaryKey6, false);
        }
        String strRealmGet$closedPosition = vp2Var.realmGet$closedPosition();
        if (strRealmGet$closedPosition != null) {
            Table.nativeSetString(j22, aVar6.j, jCreateRowWithPrimaryKey6, strRealmGet$closedPosition, false);
        } else {
            Table.nativeSetNull(j22, aVar6.j, jCreateRowWithPrimaryKey6, false);
        }
        String strRealmGet$readTimeSec = vp2Var.realmGet$readTimeSec();
        if (strRealmGet$readTimeSec != null) {
            Table.nativeSetString(j22, aVar6.k, jCreateRowWithPrimaryKey6, strRealmGet$readTimeSec, false);
        } else {
            Table.nativeSetNull(j22, aVar6.k, jCreateRowWithPrimaryKey6, false);
        }
        Table.nativeSetLong(j22, aVar6.l, jCreateRowWithPrimaryKey6, vp2Var.realmGet$fileType(), false);
        String strRealmGet$sign = vp2Var.realmGet$sign();
        if (strRealmGet$sign != null) {
            Table.nativeSetString(j22, aVar6.m, jCreateRowWithPrimaryKey6, strRealmGet$sign, false);
        } else {
            Table.nativeSetNull(j22, aVar6.m, jCreateRowWithPrimaryKey6, false);
        }
    }

    @Override // defpackage.ur2
    public final gr2 l(Class cls, Object obj, qz2 qz2Var, r50 r50Var, List list) {
        a.c cVar = a.i.get();
        try {
            cVar.b((a) obj, qz2Var, r50Var, list);
            ur2.a(cls);
            if (cls.equals(d92.class)) {
                return (gr2) cls.cast(new i());
            }
            if (cls.equals(u23.class)) {
                return (gr2) cls.cast(new o());
            }
            if (cls.equals(np.class)) {
                return (gr2) cls.cast(new f());
            }
            if (cls.equals(w61.class)) {
                return (gr2) cls.cast(new g());
            }
            if (cls.equals(jp.class)) {
                return (gr2) cls.cast(new e());
            }
            if (cls.equals(qs1.class)) {
                return (gr2) cls.cast(new h());
            }
            if (cls.equals(bx3.class)) {
                return (gr2) cls.cast(new q());
            }
            if (cls.equals(Cdo.class)) {
                return (gr2) cls.cast(new d());
            }
            if (cls.equals(h43.class)) {
                return (gr2) cls.cast(new p());
            }
            if (cls.equals(up2.class)) {
                return (gr2) cls.cast(new j());
            }
            if (cls.equals(uu2.class)) {
                return (gr2) cls.cast(new n());
            }
            if (cls.equals(zn.class)) {
                return (gr2) cls.cast(new c());
            }
            throw ur2.f(cls);
        } finally {
            cVar.a();
        }
    }

    @Override // defpackage.ur2
    public final boolean m() {
        return true;
    }
}

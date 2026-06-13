package defpackage;

import android.content.ContentResolver;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class l72 {
    public static final List<d> a;
    public static final List<d> b;
    public static final AtomicBoolean c;
    public static final List<Integer> d;

    public static class a extends d {
        @Override // l72.d
        public final String a() {
            return "com.facebook.arstudio.player";
        }
    }

    public static class b extends d {
        @Override // l72.d
        public final String a() {
            return "com.facebook.katana";
        }
    }

    public static class c extends d {
        @Override // l72.d
        public final String a() {
            return "com.facebook.orca";
        }
    }

    public static abstract class d {
        public abstract String a();
    }

    public static class e extends d {
        @Override // l72.d
        public final String a() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        List<d> listB = b();
        a = (ArrayList) listB;
        ArrayList arrayList = new ArrayList(b());
        arrayList.add(0, new a());
        b = arrayList;
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new c());
        map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", listB);
        map.put("com.facebook.platform.action.request.FEED_DIALOG", listB);
        map.put("com.facebook.platform.action.request.LIKE_DIALOG", listB);
        map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", listB);
        map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
        map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
        map.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
        map.put("com.facebook.platform.action.request.SHARE_STORY", listB);
        c = new AtomicBoolean(false);
        d = Arrays.asList(20170417, 20160327, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140204, 20131107, 20130618, 20130502, 20121101);
    }

    public static TreeSet a(d dVar) {
        ProviderInfo providerInfoResolveContentProvider;
        TreeSet treeSet = new TreeSet();
        HashSet<uv1> hashSet = com.facebook.c.a;
        at3.d();
        ContentResolver contentResolver = com.facebook.c.i.getContentResolver();
        String[] strArr = {"version"};
        StringBuilder sbA = p12.a("content://");
        sbA.append(dVar.a());
        sbA.append(".provider.PlatformProvider/versions");
        Uri uri = Uri.parse(sbA.toString());
        Cursor cursorQuery = null;
        try {
            at3.d();
            try {
                providerInfoResolveContentProvider = com.facebook.c.i.getPackageManager().resolveContentProvider(dVar.a() + ".provider.PlatformProvider", 0);
            } catch (RuntimeException unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                try {
                    cursorQuery = contentResolver.query(uri, strArr, null, null, null);
                } catch (IllegalArgumentException | NullPointerException | SecurityException unused2) {
                }
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                    }
                }
            }
            return treeSet;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public static List<d> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        arrayList.add(new e());
        return arrayList;
    }
}

package defpackage;

import android.content.Context;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a90 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];
    public static final di3 d = new di3("COMPLETING_ALREADY");
    public static final di3 e = new di3("COMPLETING_WAITING_CHILDREN");
    public static final di3 f = new di3("COMPLETING_RETRY");
    public static final di3 g = new di3("TOO_LATE_TO_CANCEL");
    public static final di3 h = new di3("SEALED");
    public static final vp0 i = new vp0(false);
    public static final vp0 j = new vp0(true);
    public static final int[] k = {R.attr.isb_clear_default_padding, R.attr.isb_indicator_color, R.attr.isb_indicator_content_layout, R.attr.isb_indicator_text_color, R.attr.isb_indicator_text_size, R.attr.isb_indicator_top_content_layout, R.attr.isb_max, R.attr.isb_min, R.attr.isb_only_thumb_draggable, R.attr.isb_progress, R.attr.isb_progress_value_float, R.attr.isb_r2l, R.attr.isb_seek_smoothly, R.attr.isb_show_indicator, R.attr.isb_show_thumb_text, R.attr.isb_show_tick_marks_type, R.attr.isb_show_tick_texts, R.attr.isb_thumb_adjust_auto, R.attr.isb_thumb_color, R.attr.isb_thumb_drawable, R.attr.isb_thumb_hide, R.attr.isb_thumb_size, R.attr.isb_thumb_text_color, R.attr.isb_tick_marks_color, R.attr.isb_tick_marks_drawable, R.attr.isb_tick_marks_ends_hide, R.attr.isb_tick_marks_size, R.attr.isb_tick_marks_swept_hide, R.attr.isb_tick_texts_array, R.attr.isb_tick_texts_color, R.attr.isb_tick_texts_size, R.attr.isb_tick_texts_typeface, R.attr.isb_ticks_count, R.attr.isb_track_background_color, R.attr.isb_track_background_size, R.attr.isb_track_progress_color, R.attr.isb_track_progress_size, R.attr.isb_track_rounded_corners, R.attr.isb_user_seekable};

    public static int a(int[] iArr, int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return i5 ^ (-1);
    }

    public static int b(long[] jArr, int i2, long j2) {
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    public static boolean c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int d(int i2) {
        int i3 = i2 * 4;
        int i4 = 4;
        while (true) {
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        return i3 / 4;
    }

    public static int e(int i2) {
        int i3 = i2 * 8;
        int i4 = 4;
        while (true) {
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        return i3 / 8;
    }

    public static final int[] f(Context context) {
        kb.f(context, "context");
        List listI = eg3.I(String.valueOf(context.getSharedPreferences(" ir.mservices.mybook.readingtime.persistence.ReadingDeskWorkerStorage", 0).getString("keyOfflineAddedBookIds", "")), new String[]{","});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!kb.a((String) obj, "")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g50.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return j50.E(arrayList2);
    }

    public static final Object g(Object obj) {
        rh1 rh1Var;
        sh1 sh1Var = obj instanceof sh1 ? (sh1) obj : null;
        return (sh1Var == null || (rh1Var = sh1Var.a) == null) ? obj : rh1Var;
    }
}

package carbon;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.ad0;
import defpackage.aw;
import defpackage.ax;
import defpackage.cw;
import defpackage.cx;
import defpackage.ew;
import defpackage.gw;
import defpackage.iw;
import defpackage.jv;
import defpackage.kw;
import defpackage.lv;
import defpackage.mw;
import defpackage.ow;
import defpackage.pv;
import defpackage.qw;
import defpackage.rv;
import defpackage.sw;
import defpackage.tv;
import defpackage.uw;
import defpackage.wv;
import defpackage.ww;
import defpackage.yv;
import defpackage.yw;
import defpackage.z6;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_CARBONBOTTOMSHEETCELL = 1;
    private static final int LAYOUT_CARBONBOTTOMSHEETROW = 2;
    private static final int LAYOUT_CARBONFLOATINGACTIONMENULEFT = 3;
    private static final int LAYOUT_CARBONFLOATINGACTIONMENURIGHT = 4;
    private static final int LAYOUT_CARBONNAVIGATIONROW = 5;
    private static final int LAYOUT_CARBONROWAVATARTEXT = 6;
    private static final int LAYOUT_CARBONROWAVATARTEXTRATINGSUBTEXTDATE = 7;
    private static final int LAYOUT_CARBONROWAVATARTEXTSUBTEXT2DATE = 8;
    private static final int LAYOUT_CARBONROWAVATARTEXTSUBTEXTDATE = 9;
    private static final int LAYOUT_CARBONROWDIALOGCHECKBOXTEXT = 10;
    private static final int LAYOUT_CARBONROWDIALOGRADIOTEXT = 11;
    private static final int LAYOUT_CARBONROWHEADER = 12;
    private static final int LAYOUT_CARBONROWICONCHECKBOX = 13;
    private static final int LAYOUT_CARBONROWICONDROPDOWN = 14;
    private static final int LAYOUT_CARBONROWICONEDITTEXT = 15;
    private static final int LAYOUT_CARBONROWICONPASSWORD = 16;
    private static final int LAYOUT_CARBONROWICONSEARCH = 17;
    private static final int LAYOUT_CARBONROWICONTEXT = 18;
    private static final int LAYOUT_CARBONROWIMAGETEXTSUBTEXT = 19;
    private static final int LAYOUT_CARBONROWIMAGETEXTSUBTEXTDATE = 20;
    private static final int LAYOUT_CARBONROWPADDEDHEADER = 21;
    private static final int LAYOUT_CARBONROWTEXT = 22;

    public static class a {
        public static final SparseArray<String> a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(3);
            a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "data");
        }
    }

    public static class b {
        public static final HashMap<String, Integer> a;

        static {
            HashMap<String, Integer> map = new HashMap<>(22);
            a = map;
            ad0.e(R.layout.carbon_bottomsheet_cell, map, "layout/carbon_bottomsheet_cell_0", R.layout.carbon_bottomsheet_row, "layout/carbon_bottomsheet_row_0", R.layout.carbon_floatingactionmenu_left, "layout/carbon_floatingactionmenu_left_0", R.layout.carbon_floatingactionmenu_right, "layout/carbon_floatingactionmenu_right_0");
            ad0.e(R.layout.carbon_navigation_row, map, "layout/carbon_navigation_row_0", R.layout.carbon_row_avatartext, "layout/carbon_row_avatartext_0", R.layout.carbon_row_avatartextratingsubtextdate, "layout/carbon_row_avatartextratingsubtextdate_0", R.layout.carbon_row_avatartextsubtext2date, "layout/carbon_row_avatartextsubtext2date_0");
            ad0.e(R.layout.carbon_row_avatartextsubtextdate, map, "layout/carbon_row_avatartextsubtextdate_0", R.layout.carbon_row_dialog_checkboxtext, "layout/carbon_row_dialog_checkboxtext_0", R.layout.carbon_row_dialog_radiotext, "layout/carbon_row_dialog_radiotext_0", R.layout.carbon_row_header, "layout/carbon_row_header_0");
            ad0.e(R.layout.carbon_row_iconcheckbox, map, "layout/carbon_row_iconcheckbox_0", R.layout.carbon_row_icondropdown, "layout/carbon_row_icondropdown_0", R.layout.carbon_row_iconedittext, "layout/carbon_row_iconedittext_0", R.layout.carbon_row_iconpassword, "layout/carbon_row_iconpassword_0");
            ad0.e(R.layout.carbon_row_iconsearch, map, "layout/carbon_row_iconsearch_0", R.layout.carbon_row_icontext, "layout/carbon_row_icontext_0", R.layout.carbon_row_imagetextsubtext, "layout/carbon_row_imagetextsubtext_0", R.layout.carbon_row_imagetextsubtextdate, "layout/carbon_row_imagetextsubtextdate_0");
            map.put("layout/carbon_row_paddedheader_0", Integer.valueOf(R.layout.carbon_row_paddedheader));
            map.put("layout/carbon_row_text_0", Integer.valueOf(R.layout.carbon_row_text));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(22);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.carbon_bottomsheet_cell, 1);
        sparseIntArray.put(R.layout.carbon_bottomsheet_row, 2);
        sparseIntArray.put(R.layout.carbon_floatingactionmenu_left, 3);
        sparseIntArray.put(R.layout.carbon_floatingactionmenu_right, 4);
        sparseIntArray.put(R.layout.carbon_navigation_row, 5);
        sparseIntArray.put(R.layout.carbon_row_avatartext, 6);
        sparseIntArray.put(R.layout.carbon_row_avatartextratingsubtextdate, 7);
        sparseIntArray.put(R.layout.carbon_row_avatartextsubtext2date, 8);
        sparseIntArray.put(R.layout.carbon_row_avatartextsubtextdate, 9);
        sparseIntArray.put(R.layout.carbon_row_dialog_checkboxtext, 10);
        sparseIntArray.put(R.layout.carbon_row_dialog_radiotext, 11);
        sparseIntArray.put(R.layout.carbon_row_header, 12);
        sparseIntArray.put(R.layout.carbon_row_iconcheckbox, 13);
        sparseIntArray.put(R.layout.carbon_row_icondropdown, 14);
        sparseIntArray.put(R.layout.carbon_row_iconedittext, 15);
        sparseIntArray.put(R.layout.carbon_row_iconpassword, 16);
        sparseIntArray.put(R.layout.carbon_row_iconsearch, 17);
        sparseIntArray.put(R.layout.carbon_row_icontext, 18);
        sparseIntArray.put(R.layout.carbon_row_imagetextsubtext, 19);
        sparseIntArray.put(R.layout.carbon_row_imagetextsubtextdate, 20);
        sparseIntArray.put(R.layout.carbon_row_paddedheader, 21);
        sparseIntArray.put(R.layout.carbon_row_text, 22);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        return a.a.get(i);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/carbon_bottomsheet_cell_0".equals(tag)) {
                    return new jv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_bottomsheet_cell is invalid. Received: ", tag));
            case 2:
                if ("layout/carbon_bottomsheet_row_0".equals(tag)) {
                    return new lv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_bottomsheet_row is invalid. Received: ", tag));
            case 3:
                if ("layout/carbon_floatingactionmenu_left_0".equals(tag)) {
                    return new pv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_floatingactionmenu_left is invalid. Received: ", tag));
            case 4:
                if ("layout/carbon_floatingactionmenu_right_0".equals(tag)) {
                    return new rv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_floatingactionmenu_right is invalid. Received: ", tag));
            case 5:
                if ("layout/carbon_navigation_row_0".equals(tag)) {
                    return new tv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_navigation_row is invalid. Received: ", tag));
            case 6:
                if ("layout/carbon_row_avatartext_0".equals(tag)) {
                    return new wv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_avatartext is invalid. Received: ", tag));
            case 7:
                if ("layout/carbon_row_avatartextratingsubtextdate_0".equals(tag)) {
                    return new yv(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_avatartextratingsubtextdate is invalid. Received: ", tag));
            case 8:
                if ("layout/carbon_row_avatartextsubtext2date_0".equals(tag)) {
                    return new aw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_avatartextsubtext2date is invalid. Received: ", tag));
            case 9:
                if ("layout/carbon_row_avatartextsubtextdate_0".equals(tag)) {
                    return new cw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_avatartextsubtextdate is invalid. Received: ", tag));
            case 10:
                if ("layout/carbon_row_dialog_checkboxtext_0".equals(tag)) {
                    return new ew(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_dialog_checkboxtext is invalid. Received: ", tag));
            case 11:
                if ("layout/carbon_row_dialog_radiotext_0".equals(tag)) {
                    return new gw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_dialog_radiotext is invalid. Received: ", tag));
            case 12:
                if ("layout/carbon_row_header_0".equals(tag)) {
                    return new iw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_header is invalid. Received: ", tag));
            case 13:
                if ("layout/carbon_row_iconcheckbox_0".equals(tag)) {
                    return new kw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_iconcheckbox is invalid. Received: ", tag));
            case 14:
                if ("layout/carbon_row_icondropdown_0".equals(tag)) {
                    return new mw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_icondropdown is invalid. Received: ", tag));
            case 15:
                if ("layout/carbon_row_iconedittext_0".equals(tag)) {
                    return new ow(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_iconedittext is invalid. Received: ", tag));
            case 16:
                if ("layout/carbon_row_iconpassword_0".equals(tag)) {
                    return new qw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_iconpassword is invalid. Received: ", tag));
            case 17:
                if ("layout/carbon_row_iconsearch_0".equals(tag)) {
                    return new sw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_iconsearch is invalid. Received: ", tag));
            case 18:
                if ("layout/carbon_row_icontext_0".equals(tag)) {
                    return new uw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_icontext is invalid. Received: ", tag));
            case 19:
                if ("layout/carbon_row_imagetextsubtext_0".equals(tag)) {
                    return new ww(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_imagetextsubtext is invalid. Received: ", tag));
            case 20:
                if ("layout/carbon_row_imagetextsubtextdate_0".equals(tag)) {
                    return new yw(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_imagetextsubtextdate is invalid. Received: ", tag));
            case 21:
                if ("layout/carbon_row_paddedheader_0".equals(tag)) {
                    return new ax(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_paddedheader is invalid. Received: ", tag));
            case 22:
                if ("layout/carbon_row_text_0".equals(tag)) {
                    return new cx(dataBindingComponent, view);
                }
                throw new IllegalArgumentException(z6.a("The tag for carbon_row_text is invalid. Received: ", tag));
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}

package carbon.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import defpackage.hv;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class DefaultIconColorPrimaryInverseStateList extends ColorStateList {
    public DefaultIconColorPrimaryInverseStateList(Context context) {
        super(new int[][]{new int[]{-16842910}, new int[]{R.attr.carbon_state_invalid}, new int[]{android.R.attr.state_checked}, new int[]{android.R.attr.state_activated}, new int[]{android.R.attr.state_selected}, new int[]{android.R.attr.state_focused}, new int[0]}, new int[]{hv.g(context, R.attr.carbon_colorDisabledInverse), hv.g(context, R.attr.carbon_colorError), hv.g(context, R.attr.colorPrimary), hv.g(context, R.attr.colorPrimary), hv.g(context, R.attr.colorPrimary), hv.g(context, R.attr.colorPrimary), hv.g(context, R.attr.carbon_iconColorInverse)});
    }
}

package carbon.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import defpackage.hv;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTextSecondaryColorInverseStateList extends ColorStateList {
    public DefaultTextSecondaryColorInverseStateList(Context context) {
        super(new int[][]{new int[]{-16842910}, new int[]{R.attr.carbon_state_invalid}, new int[0]}, new int[]{hv.g(context, android.R.attr.textColorTertiaryInverse), hv.g(context, R.attr.carbon_colorError), hv.g(context, android.R.attr.textColorSecondaryInverse)});
    }
}

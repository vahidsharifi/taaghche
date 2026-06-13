package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.renderscript.ScriptIntrinsicBLAS;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class p71 extends k92 {
    public int[] b = {Color.argb(255, 160, 121, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), Color.argb(255, ScriptIntrinsicBLAS.LEFT, 122, 160), Color.argb(255, 119, ScriptIntrinsicBLAS.LEFT, 160), Color.argb(255, TsExtractor.TS_STREAM_TYPE_AC3, 151, 90), Color.argb(255, 160, 150, 86)};

    @Override // defpackage.k92, defpackage.ij3
    public final int A(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int C() {
        return R.drawable.ic_epub_redo_gray;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable E(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.epub_shadow_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int F() {
        return Color.rgb(60, 110, 109);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable G(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_box_bg_gradient_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int H(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_border_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int I(Context context) {
        return ContextCompat.getColor(context, R.color.green);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable J(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_seekbar_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int K() {
        return R.drawable.ic_epub_undo_gray;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int L() {
        return R.drawable.desgin_epub_justify_background_gray;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable M(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_item_table_of_content_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int O() {
        return R.drawable.highlight_circles_grey;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int Q(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int R(Context context) {
        return ContextCompat.getColor(context, R.color.divider_in_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int b(Context context) {
        return Q(context);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int c(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_background_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final float d(Context context) {
        return context.getResources().getDimension(R.dimen.epub_shadow_width);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int f(Context context) {
        return ContextCompat.getColor(context, R.color.gray_light);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int g(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable i(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_expand_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int[] j() {
        return this.b;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int k(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int l() {
        return R.style.ToolTipLayoutGrayStyle;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int n() {
        return Color.rgb(204, 204, 206);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final String o() {
        return "Gray";
    }

    @Override // defpackage.k92, defpackage.ij3
    public final Drawable p(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_seekbar_thumb_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int r() {
        return Color.rgb(0, 0, 0);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int w(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_gray);
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int x() {
        return R.drawable.desgin_epub_font_spinner_gray;
    }

    @Override // defpackage.k92, defpackage.ij3
    public final int z() {
        return Color.rgb(41, 41, 41);
    }
}

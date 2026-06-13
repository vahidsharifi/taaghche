package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class k92 implements ij3 {
    public int[] a = {Color.argb(255, 89, 61, 71), Color.argb(255, 76, 62, 89), Color.argb(255, 60, 75, 89), Color.argb(255, 67, 83, 40), Color.argb(255, 89, 82, 37)};

    @Override // defpackage.ij3
    public int A(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_night);
    }

    @Override // defpackage.ij3
    public final int B(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_text_secondary_night);
    }

    @Override // defpackage.ij3
    public int C() {
        return R.drawable.ic_epub_redo_white;
    }

    @Override // defpackage.ij3
    public final int D() {
        return Color.argb(255, 17, 85, 69);
    }

    @Override // defpackage.ij3
    public Drawable E(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.epub_shadow_dark);
    }

    @Override // defpackage.ij3
    public int F() {
        return Color.rgb(18, 82, 81);
    }

    @Override // defpackage.ij3
    public Drawable G(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_box_bg_gradient_night);
    }

    @Override // defpackage.ij3
    public int H(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_border_night);
    }

    @Override // defpackage.ij3
    public int I(Context context) {
        return ContextCompat.getColor(context, R.color.epub_link_color_night);
    }

    @Override // defpackage.ij3
    public Drawable J(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_seekbar_night);
    }

    @Override // defpackage.ij3
    public int K() {
        return R.drawable.ic_epub_undo_white;
    }

    @Override // defpackage.ij3
    public int L() {
        return R.drawable.desgin_epub_justify_background_night;
    }

    @Override // defpackage.ij3
    public Drawable M(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_item_table_of_content_night);
    }

    @Override // defpackage.ij3
    public final int N(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_divider_night);
    }

    @Override // defpackage.ij3
    public int O() {
        return R.drawable.highlight_circles_dark;
    }

    @Override // defpackage.ij3
    public final int P(Context context) {
        return c(context);
    }

    @Override // defpackage.ij3
    public int Q(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_night);
    }

    @Override // defpackage.ij3
    public int R(Context context) {
        return ContextCompat.getColor(context, R.color.divider_in_black);
    }

    @Override // defpackage.ij3
    public final void a() {
    }

    @Override // defpackage.ij3
    public int b(Context context) {
        return Q(context);
    }

    @Override // defpackage.ij3
    public int c(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_background_night);
    }

    @Override // defpackage.ij3
    public float d(Context context) {
        return context.getResources().getDimension(R.dimen.epub_shadow_width);
    }

    @Override // defpackage.ij3
    public final Drawable e(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_brightness_seekbar_thumb_night);
    }

    @Override // defpackage.ij3
    public int f(Context context) {
        return ContextCompat.getColor(context, R.color.gray);
    }

    @Override // defpackage.ij3
    public int g(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_night);
    }

    @Override // defpackage.ij3
    public final int h(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_text_primary_night);
    }

    @Override // defpackage.ij3
    public Drawable i(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_expand_night);
    }

    @Override // defpackage.ij3
    public int[] j() {
        return this.a;
    }

    @Override // defpackage.ij3
    public int k(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_night);
    }

    @Override // defpackage.ij3
    public int l() {
        return R.style.ToolTipLayoutNightStyle;
    }

    @Override // defpackage.ij3
    public final Drawable m(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_brightness_night);
    }

    @Override // defpackage.ij3
    public int n() {
        return Color.rgb(110, 110, 110);
    }

    @Override // defpackage.ij3
    public String o() {
        return "Night";
    }

    @Override // defpackage.ij3
    public Drawable p(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_seekbar_thumb_night);
    }

    @Override // defpackage.ij3
    public final int q(Context context) {
        return ContextCompat.getColor(context, R.color.epub_last_page_text_color_night);
    }

    @Override // defpackage.ij3
    public int r() {
        return Color.rgb(0, 0, 0);
    }

    @Override // defpackage.ij3
    public final Drawable s(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_buy_night);
    }

    @Override // defpackage.ij3
    public final Drawable t(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_epub_selected_theme_green);
    }

    @Override // defpackage.ij3
    public final Drawable u(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_brightness_seekbar_night);
    }

    @Override // defpackage.ij3
    public final int v() {
        return Color.argb(255, 0, 17, PsExtractor.VIDEO_STREAM_MASK);
    }

    @Override // defpackage.ij3
    public int w(Context context) {
        return ContextCompat.getColor(context, R.color.background_color_night);
    }

    @Override // defpackage.ij3
    public int x() {
        return R.drawable.desgin_epub_font_spinner_night;
    }

    @Override // defpackage.ij3
    public final int y(Context context) {
        return ContextCompat.getColor(context, R.color.white);
    }

    @Override // defpackage.ij3
    public int z() {
        return Color.rgb(0, 0, 0);
    }
}

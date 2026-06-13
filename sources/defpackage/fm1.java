package defpackage;

import com.google.android.gms.internal.measurement.zzkc;
import com.google.android.gms.internal.places.zzw;
import com.google.android.gms.internal.stats.zze;
import ir.mservices.mybook.R;
import ir.taaghche.native_libs.IntVector;
import ir.taaghche.native_libs.StringVector;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class fm1 implements gh3, zzkc, pl0, zze {
    public static qs0 A;
    public static final int[] a = {R.attr.ci_animator, R.attr.ci_animator_reverse, R.attr.ci_drawable, R.attr.ci_drawable_unselected, R.attr.ci_gravity, R.attr.ci_height, R.attr.ci_margin, R.attr.ci_orientation, R.attr.ci_width};
    public static final int[] b = {R.attr.cover_transition_name};
    public static final int[] c = {R.attr.bl_disableColor, R.attr.bl_enable, R.attr.bl_endColor, R.attr.bl_height, R.attr.bl_isDark, R.attr.bl_progressBarColor, R.attr.bl_progressBarWidth, R.attr.bl_progressIndeterminate, R.attr.bl_radius, R.attr.bl_startColor, R.attr.bl_text, R.attr.bl_textColor, R.attr.bl_textSize};
    public static final int[] d = {R.attr.imageWidth, R.attr.textSize};
    public static final int[] e = {android.R.attr.orientation, android.R.attr.background, R.attr.centered, R.attr.fillColor, R.attr.pageColor, R.attr.radius, R.attr.snap, R.attr.strokeColor, R.attr.strokeWidth};
    public static final int[] f = {R.attr.cpb_background_progressbar_color, R.attr.cpb_background_progressbar_color_direction, R.attr.cpb_background_progressbar_color_end, R.attr.cpb_background_progressbar_color_start, R.attr.cpb_background_progressbar_width, R.attr.cpb_indeterminate_mode, R.attr.cpb_progress, R.attr.cpb_progress_direction, R.attr.cpb_progress_max, R.attr.cpb_progressbar_color, R.attr.cpb_progressbar_color_direction, R.attr.cpb_progressbar_color_end, R.attr.cpb_progressbar_color_start, R.attr.cpb_progressbar_width, R.attr.cpb_round_border, R.attr.cpb_start_angle};
    public static final int[] g = {R.attr.isConvertDaysToHours, R.attr.isHideTimeBackground, R.attr.isShowDay, R.attr.isShowHour, R.attr.isShowMillisecond, R.attr.isShowMinute, R.attr.isShowSecond, R.attr.isShowTimeBgBorder, R.attr.isShowTimeBgDivisionLine, R.attr.isSuffixTextBold, R.attr.isTimeTextBold, R.attr.suffix, R.attr.suffixDay, R.attr.suffixDayLeftMargin, R.attr.suffixDayRightMargin, R.attr.suffixGravity, R.attr.suffixHour, R.attr.suffixHourLeftMargin, R.attr.suffixHourRightMargin, R.attr.suffixLRMargin, R.attr.suffixMillisecond, R.attr.suffixMillisecondLeftMargin, R.attr.suffixMinute, R.attr.suffixMinuteLeftMargin, R.attr.suffixMinuteRightMargin, R.attr.suffixSecond, R.attr.suffixSecondLeftMargin, R.attr.suffixSecondRightMargin, R.attr.suffixTextColor, R.attr.suffixTextSize, R.attr.timeBgBorderColor, R.attr.timeBgBorderRadius, R.attr.timeBgBorderSize, R.attr.timeBgColor, R.attr.timeBgDivisionLineColor, R.attr.timeBgDivisionLineSize, R.attr.timeBgRadius, R.attr.timeBgSize, R.attr.timeTextColor, R.attr.timeTextSize};
    public static final int[] h = {R.attr.emailPhoneHintText, R.attr.emailPhoneTextColor, R.attr.emailPhoneTextGravity, R.attr.emailPhoneTextSize, R.attr.emailPhoneToggleType, R.attr.emailPhoneToggleVisibility};
    public static final int[] i = {android.R.attr.orientation, R.attr.el_duration, R.attr.el_expanded, R.attr.el_parallax};
    public static final int[] j = {R.attr.animationDuration, R.attr.autoHideHandle, R.attr.collapsedLines, R.attr.content, R.attr.handle};
    public static final int[] k = {R.attr.isBold};
    public static final int[] l = {android.R.attr.itemBackground, android.R.attr.cursorVisible, android.R.attr.textAllCaps, R.attr.OtpCursorColor, R.attr.OtpCursorWidth, R.attr.OtpHideLineWhenFilled, R.attr.OtpItemCount, R.attr.OtpItemHeight, R.attr.OtpItemRadius, R.attr.OtpItemSpacing, R.attr.OtpItemWidth, R.attr.OtpLineColor, R.attr.OtpLineWidth, R.attr.OtpMaskingChar, R.attr.OtpRtlTextDirection, R.attr.OtpState_filled, R.attr.OtpViewType};
    public static final int[] m = {R.attr.pstsBackgroundPrimaryColor, R.attr.pstsDividerColor, R.attr.pstsDividerPadding, R.attr.pstsIndicatorColor, R.attr.pstsIndicatorHeight, R.attr.pstsScrollOffset, R.attr.pstsShouldExpand, R.attr.pstsTabBackground, R.attr.pstsTabPaddingLeftRight, R.attr.pstsTextAllCaps, R.attr.pstsTextColorSelected, R.attr.pstsTriangleIndicator, R.attr.pstsUnderlineColor, R.attr.pstsUnderlineHeight};
    public static final int[] n = {R.attr.matProg_barColor, R.attr.matProg_barSpinCycleTime, R.attr.matProg_barWidth, R.attr.matProg_circleRadius, R.attr.matProg_fillRadius, R.attr.matProg_linearProgress, R.attr.matProg_progressIndeterminate, R.attr.matProg_rimColor, R.attr.matProg_rimWidth, R.attr.matProg_spinSpeed};
    public static final int[] o = {R.attr.shimmer_auto_start, R.attr.shimmer_base_alpha, R.attr.shimmer_base_color, R.attr.shimmer_clip_to_children, R.attr.shimmer_colored, R.attr.shimmer_direction, R.attr.shimmer_dropoff, R.attr.shimmer_duration, R.attr.shimmer_fixed_height, R.attr.shimmer_fixed_width, R.attr.shimmer_height_ratio, R.attr.shimmer_highlight_alpha, R.attr.shimmer_highlight_color, R.attr.shimmer_intensity, R.attr.shimmer_repeat_count, R.attr.shimmer_repeat_delay, R.attr.shimmer_repeat_mode, R.attr.shimmer_shape, R.attr.shimmer_start_delay, R.attr.shimmer_tilt, R.attr.shimmer_width_ratio};
    public static final int[] p = {R.attr.ascendingOrder, R.attr.fieldImageWidth, R.attr.fieldTextSize, R.attr.invertible, R.attr.showOrder, R.attr.sortFieldName, R.attr.textColor};
    public static final int[] q = {R.attr.SpinKit_Color, R.attr.SpinKit_Style};
    public static final int[] r = {android.R.attr.scrollbarStyle, android.R.attr.padding, android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom, android.R.attr.scrollbars, android.R.attr.fadingEdgeLength, android.R.attr.clipToPadding, android.R.attr.listSelector, android.R.attr.drawSelectorOnTop, android.R.attr.stackFromBottom, android.R.attr.scrollingCache, android.R.attr.transcriptMode, android.R.attr.cacheColorHint, android.R.attr.divider, android.R.attr.dividerHeight, android.R.attr.choiceMode, android.R.attr.fastScrollEnabled, android.R.attr.overScrollMode, android.R.attr.fastScrollAlwaysVisible, android.R.attr.requiresFadingEdge, R.attr.hasStickyHeaders, R.attr.isDrawingListUnderStickyHeader, R.attr.stickyListHeadersListViewStyle};
    public static final int[] s = {R.attr.stuckShadowDrawable, R.attr.stuckShadowHeight};
    public static final int[] y = {R.attr.border_width, R.attr.button_border_checked_color, R.attr.button_border_unchecked_color, R.attr.button_color, R.attr.checked, R.attr.checked_color, R.attr.checkedbutton_color, R.attr.checkline_color, R.attr.checkline_width, R.attr.effect_duration, R.attr.enable_effect, R.attr.shadow_color, R.attr.shadow_effect, R.attr.shadow_offset, R.attr.shadow_radius, R.attr.show_indicator, R.attr.switch_background, R.attr.uncheck_color, R.attr.uncheckbutton_color, R.attr.uncheckcircle_color, R.attr.uncheckcircle_radius, R.attr.uncheckcircle_width};
    public static final int[] z = {R.attr.bmHeight, R.attr.bmWidth};

    public /* synthetic */ fm1() {
    }

    public /* synthetic */ fm1(ug1 ug1Var) {
    }

    public static n60 d() {
        return new o60(null);
    }

    public static final ArrayList e(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new fd(objArr, true));
    }

    public static qs0 f(String str, qs0 qs0Var) {
        if (str.equals(qs0Var.b.split("#")[0])) {
            return qs0Var;
        }
        Iterator<qs0> it = qs0Var.f.iterator();
        while (it.hasNext()) {
            qs0 qs0VarF = f(str, it.next());
            if (qs0VarF != null) {
                return qs0VarF;
            }
        }
        return null;
    }

    public static qs0 g(yd2 yd2Var) {
        int i2 = yd2Var.g;
        qs0 qs0VarF = f(Epub.d.i(i2), A);
        while (qs0VarF == null && i2 > 0) {
            i2--;
            qs0VarF = f(Epub.d.i(i2), A);
        }
        return qs0VarF;
    }

    public static Object h(Iterable iterable, Object obj) {
        Iterator it = iterable.iterator();
        return it.hasNext() ? it.next() : obj;
    }

    public static Object i(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static final int j(List list) {
        kb.f(list, "<this>");
        return list.size() - 1;
    }

    public static int k(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static final List l(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kb.e(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static final List m(Object... objArr) {
        if (objArr.length <= 0) {
            return bq0.a;
        }
        List listAsList = Arrays.asList(objArr);
        kb.e(listAsList, "asList(this)");
        return listAsList;
    }

    public static qs0 n() {
        Epub epub = Epub.d;
        epub.getClass();
        IntVector intVector = new IntVector(native_libsJNI.F7a2b1cd331233b922346425ae9837722(epub.a, epub));
        Epub epub2 = Epub.d;
        epub2.getClass();
        IntVector intVector2 = new IntVector(native_libsJNI.F4c3c75dccaccdca11620e74e7baa4155(epub2.a, epub2));
        Epub epub3 = Epub.d;
        epub3.getClass();
        StringVector stringVector = new StringVector(native_libsJNI.F1bd9844a68c0878978e727cda55fc72e(epub3.a, epub3));
        Epub epub4 = Epub.d;
        epub4.getClass();
        StringVector stringVector2 = new StringVector(native_libsJNI.F64b1f7f1c4a9672179ab7b5a009e53b9(epub4.a, epub4));
        qs0 qs0Var = new qs0("ROOT", "ROOT", -1, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < native_libsJNI.F1815a4bd686be00aba05d3ad88a63f63(intVector.a, intVector); i2++) {
            int iFf2bda76a7e6a48b6555943fe21ff0b8c = native_libsJNI.Ff2bda76a7e6a48b6555943fe21ff0b8c(intVector2.a, intVector2, i2);
            qs0 qs0Var2 = iFf2bda76a7e6a48b6555943fe21ff0b8c == -1 ? qs0Var : (qs0) arrayList.get(iFf2bda76a7e6a48b6555943fe21ff0b8c);
            qs0 qs0Var3 = new qs0(stringVector.a(i2), stringVector2.a(i2), native_libsJNI.Ff2bda76a7e6a48b6555943fe21ff0b8c(intVector.a, intVector, i2), qs0Var2);
            if (iFf2bda76a7e6a48b6555943fe21ff0b8c == -1) {
                qs0Var.f.add(qs0Var3);
            } else {
                qs0Var2.f.add(qs0Var3);
            }
            arrayList.add(qs0Var3);
        }
        A = qs0Var;
        return qs0Var;
    }

    public static final List o(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : l(list.get(0)) : bq0.a;
    }

    public static void p(List list, kk2 kk2Var, int i2, int i3) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i3) {
                break;
            } else if (kk2Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i3--;
            if (i3 < i2) {
                return;
            } else {
                list.remove(i3);
            }
        }
    }

    public static final void q() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static String r(zzw zzwVar) {
        fx3 fx3Var = new fx3(zzwVar);
        StringBuilder sb = new StringBuilder(zzwVar.size());
        for (int i2 = 0; i2 < ((zzw) fx3Var.a).size(); i2++) {
            byte bZzi = ((zzw) fx3Var.a).zzi(i2);
            if (bZzi == 34) {
                sb.append("\\\"");
            } else if (bZzi == 39) {
                sb.append("\\'");
            } else if (bZzi != 92) {
                switch (bZzi) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZzi < 32 || bZzi > 126) {
                            sb.append('\\');
                            sb.append((char) (((bZzi >>> 6) & 3) + 48));
                            sb.append((char) (((bZzi >>> 3) & 7) + 48));
                            sb.append((char) ((bZzi & 7) + 48));
                        } else {
                            sb.append((char) bZzi);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    @Override // defpackage.gh3
    public void a(fh3 fh3Var) {
    }

    @Override // defpackage.dk2
    public void b(String str) {
        kb.f(str, "msg");
    }

    @Override // defpackage.dk2
    public void c(String str) {
        kb.f(str, "msg");
    }
}

package defpackage;

import android.R;
import android.os.Bundle;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b50 implements ta2, SuccessContinuation {
    public static boolean a = false;
    public static boolean b = false;
    public static final di3 c = new di3("CONDITION_FALSE");
    public static final int[] d = {R.attr.background, R.attr.touchscreenBlocksFocus, R.attr.keyboardNavigationCluster, ir.mservices.mybook.R.attr.carbon_cornerCut, ir.mservices.mybook.R.attr.carbon_cornerCutBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerCutBottomStart, ir.mservices.mybook.R.attr.carbon_cornerCutTopEnd, ir.mservices.mybook.R.attr.carbon_cornerCutTopStart, ir.mservices.mybook.R.attr.carbon_cornerRadius, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomStart, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopStart, ir.mservices.mybook.R.attr.carbon_elevation, ir.mservices.mybook.R.attr.carbon_elevationAmbientShadowColor, ir.mservices.mybook.R.attr.carbon_elevationShadowColor, ir.mservices.mybook.R.attr.carbon_elevationSpotShadowColor, ir.mservices.mybook.R.attr.carbon_inAnimation, ir.mservices.mybook.R.attr.carbon_inset, ir.mservices.mybook.R.attr.carbon_insetBottom, ir.mservices.mybook.R.attr.carbon_insetColor, ir.mservices.mybook.R.attr.carbon_insetLeft, ir.mservices.mybook.R.attr.carbon_insetRight, ir.mservices.mybook.R.attr.carbon_insetTop, ir.mservices.mybook.R.attr.carbon_maxHeight, ir.mservices.mybook.R.attr.carbon_maxWidth, ir.mservices.mybook.R.attr.carbon_outAnimation, ir.mservices.mybook.R.attr.carbon_rippleColor, ir.mservices.mybook.R.attr.carbon_rippleHotspot, ir.mservices.mybook.R.attr.carbon_rippleRadius, ir.mservices.mybook.R.attr.carbon_rippleStyle, ir.mservices.mybook.R.attr.carbon_stroke, ir.mservices.mybook.R.attr.carbon_strokeWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.carbon_touchMargin, ir.mservices.mybook.R.attr.carbon_touchMarginBottom, ir.mservices.mybook.R.attr.carbon_touchMarginLeft, ir.mservices.mybook.R.attr.carbon_touchMarginRight, ir.mservices.mybook.R.attr.carbon_touchMarginTop, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.expanded, ir.mservices.mybook.R.attr.liftOnScroll, ir.mservices.mybook.R.attr.liftOnScrollTargetViewId, ir.mservices.mybook.R.attr.statusBarForeground};
    public static final int[] e = {ir.mservices.mybook.R.attr.carbon_anchor, ir.mservices.mybook.R.attr.carbon_anchorGravity, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.layout_scrollEffect, ir.mservices.mybook.R.attr.layout_scrollFlags, ir.mservices.mybook.R.attr.layout_scrollInterpolator};
    public static final int[] f = {ir.mservices.mybook.R.attr.backgroundColor, ir.mservices.mybook.R.attr.badgeGravity, ir.mservices.mybook.R.attr.badgeRadius, ir.mservices.mybook.R.attr.badgeTextColor, ir.mservices.mybook.R.attr.badgeWidePadding, ir.mservices.mybook.R.attr.badgeWithTextRadius, ir.mservices.mybook.R.attr.horizontalOffset, ir.mservices.mybook.R.attr.horizontalOffsetWithText, ir.mservices.mybook.R.attr.maxCharacterCount, ir.mservices.mybook.R.attr.number, ir.mservices.mybook.R.attr.verticalOffset, ir.mservices.mybook.R.attr.verticalOffsetWithText};
    public static final int[] g = {R.attr.indeterminate, ir.mservices.mybook.R.attr.hideAnimationBehavior, ir.mservices.mybook.R.attr.indicatorColor, ir.mservices.mybook.R.attr.minHideDelay, ir.mservices.mybook.R.attr.showAnimationBehavior, ir.mservices.mybook.R.attr.showDelay, ir.mservices.mybook.R.attr.trackColor, ir.mservices.mybook.R.attr.trackCornerRadius, ir.mservices.mybook.R.attr.trackThickness};
    public static final int[] h = {ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.fabAlignmentMode, ir.mservices.mybook.R.attr.fabAnimationMode, ir.mservices.mybook.R.attr.fabCradleMargin, ir.mservices.mybook.R.attr.fabCradleRoundedCornerRadius, ir.mservices.mybook.R.attr.fabCradleVerticalOffset, ir.mservices.mybook.R.attr.hideOnScroll, ir.mservices.mybook.R.attr.navigationIconTint, ir.mservices.mybook.R.attr.paddingBottomSystemWindowInsets, ir.mservices.mybook.R.attr.paddingLeftSystemWindowInsets, ir.mservices.mybook.R.attr.paddingRightSystemWindowInsets};
    public static final int[] i = {R.attr.minHeight, ir.mservices.mybook.R.attr.itemHorizontalTranslationEnabled};
    public static final int[] j = {R.attr.maxWidth, R.attr.maxHeight, R.attr.elevation, ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.behavior_draggable, ir.mservices.mybook.R.attr.behavior_expandedOffset, ir.mservices.mybook.R.attr.behavior_fitToContents, ir.mservices.mybook.R.attr.behavior_halfExpandedRatio, ir.mservices.mybook.R.attr.behavior_hideable, ir.mservices.mybook.R.attr.behavior_peekHeight, ir.mservices.mybook.R.attr.behavior_saveFlags, ir.mservices.mybook.R.attr.behavior_skipCollapsed, ir.mservices.mybook.R.attr.gestureInsetBottomIgnored, ir.mservices.mybook.R.attr.paddingBottomSystemWindowInsets, ir.mservices.mybook.R.attr.paddingLeftSystemWindowInsets, ir.mservices.mybook.R.attr.paddingRightSystemWindowInsets, ir.mservices.mybook.R.attr.paddingTopSystemWindowInsets, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay};
    public static final int[] k = {R.attr.minWidth, R.attr.minHeight, ir.mservices.mybook.R.attr.cardBackgroundColor, ir.mservices.mybook.R.attr.cardCornerRadius, ir.mservices.mybook.R.attr.cardElevation, ir.mservices.mybook.R.attr.cardMaxElevation, ir.mservices.mybook.R.attr.cardPreventCornerOverlap, ir.mservices.mybook.R.attr.cardUseCompatPadding, ir.mservices.mybook.R.attr.contentPadding, ir.mservices.mybook.R.attr.contentPaddingBottom, ir.mservices.mybook.R.attr.contentPaddingLeft, ir.mservices.mybook.R.attr.contentPaddingRight, ir.mservices.mybook.R.attr.contentPaddingTop};
    public static final int[] l = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.background, R.attr.maxWidth, R.attr.text, R.attr.checkable, ir.mservices.mybook.R.attr.carbon_cornerCut, ir.mservices.mybook.R.attr.carbon_cornerCutBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerCutBottomStart, ir.mservices.mybook.R.attr.carbon_cornerCutTopEnd, ir.mservices.mybook.R.attr.carbon_cornerCutTopStart, ir.mservices.mybook.R.attr.carbon_cornerRadius, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomStart, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopStart, ir.mservices.mybook.R.attr.carbon_icon, ir.mservices.mybook.R.attr.carbon_stroke, ir.mservices.mybook.R.attr.carbon_strokeWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.checkedIcon, ir.mservices.mybook.R.attr.checkedIconEnabled, ir.mservices.mybook.R.attr.checkedIconTint, ir.mservices.mybook.R.attr.checkedIconVisible, ir.mservices.mybook.R.attr.chipBackgroundColor, ir.mservices.mybook.R.attr.chipCornerRadius, ir.mservices.mybook.R.attr.chipEndPadding, ir.mservices.mybook.R.attr.chipIcon, ir.mservices.mybook.R.attr.chipIconEnabled, ir.mservices.mybook.R.attr.chipIconSize, ir.mservices.mybook.R.attr.chipIconTint, ir.mservices.mybook.R.attr.chipIconVisible, ir.mservices.mybook.R.attr.chipMinHeight, ir.mservices.mybook.R.attr.chipMinTouchTargetSize, ir.mservices.mybook.R.attr.chipStartPadding, ir.mservices.mybook.R.attr.chipStrokeColor, ir.mservices.mybook.R.attr.chipStrokeWidth, ir.mservices.mybook.R.attr.chipSurfaceColor, ir.mservices.mybook.R.attr.closeIcon, ir.mservices.mybook.R.attr.closeIconEnabled, ir.mservices.mybook.R.attr.closeIconEndPadding, ir.mservices.mybook.R.attr.closeIconSize, ir.mservices.mybook.R.attr.closeIconStartPadding, ir.mservices.mybook.R.attr.closeIconTint, ir.mservices.mybook.R.attr.closeIconVisible, ir.mservices.mybook.R.attr.ensureMinTouchTargetSize, ir.mservices.mybook.R.attr.hideMotionSpec, ir.mservices.mybook.R.attr.iconEndPadding, ir.mservices.mybook.R.attr.iconStartPadding, ir.mservices.mybook.R.attr.rippleColor, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.showMotionSpec, ir.mservices.mybook.R.attr.textEndPadding, ir.mservices.mybook.R.attr.textStartPadding};
    public static final int[] m = {ir.mservices.mybook.R.attr.checkedChip, ir.mservices.mybook.R.attr.chipSpacing, ir.mservices.mybook.R.attr.chipSpacingHorizontal, ir.mservices.mybook.R.attr.chipSpacingVertical, ir.mservices.mybook.R.attr.selectionRequired, ir.mservices.mybook.R.attr.singleLine, ir.mservices.mybook.R.attr.singleSelection};
    public static final int[] n = {ir.mservices.mybook.R.attr.indicatorDirectionCircular, ir.mservices.mybook.R.attr.indicatorInset, ir.mservices.mybook.R.attr.indicatorSize};
    public static final int[] o = {ir.mservices.mybook.R.attr.clockFaceBackgroundColor, ir.mservices.mybook.R.attr.clockNumberTextColor};
    public static final int[] p = {ir.mservices.mybook.R.attr.clockHandColor, ir.mservices.mybook.R.attr.materialCircleRadius, ir.mservices.mybook.R.attr.selectorSize};
    public static final int[] q = {ir.mservices.mybook.R.attr.carbon_cornerCut, ir.mservices.mybook.R.attr.carbon_cornerCutBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerCutBottomStart, ir.mservices.mybook.R.attr.carbon_cornerCutTopEnd, ir.mservices.mybook.R.attr.carbon_cornerCutTopStart, ir.mservices.mybook.R.attr.carbon_cornerRadius, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomStart, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopStart, ir.mservices.mybook.R.attr.carbon_elevation, ir.mservices.mybook.R.attr.carbon_elevationAmbientShadowColor, ir.mservices.mybook.R.attr.carbon_elevationShadowColor, ir.mservices.mybook.R.attr.carbon_elevationSpotShadowColor, ir.mservices.mybook.R.attr.carbon_inAnimation, ir.mservices.mybook.R.attr.carbon_inset, ir.mservices.mybook.R.attr.carbon_insetBottom, ir.mservices.mybook.R.attr.carbon_insetColor, ir.mservices.mybook.R.attr.carbon_insetLeft, ir.mservices.mybook.R.attr.carbon_insetRight, ir.mservices.mybook.R.attr.carbon_insetTop, ir.mservices.mybook.R.attr.carbon_maxHeight, ir.mservices.mybook.R.attr.carbon_maxWidth, ir.mservices.mybook.R.attr.carbon_outAnimation, ir.mservices.mybook.R.attr.carbon_rippleColor, ir.mservices.mybook.R.attr.carbon_rippleHotspot, ir.mservices.mybook.R.attr.carbon_rippleRadius, ir.mservices.mybook.R.attr.carbon_rippleStyle, ir.mservices.mybook.R.attr.carbon_stroke, ir.mservices.mybook.R.attr.carbon_strokeWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.carbon_touchMargin, ir.mservices.mybook.R.attr.carbon_touchMarginBottom, ir.mservices.mybook.R.attr.carbon_touchMarginLeft, ir.mservices.mybook.R.attr.carbon_touchMarginRight, ir.mservices.mybook.R.attr.carbon_touchMarginTop, ir.mservices.mybook.R.attr.collapsedTitleGravity, ir.mservices.mybook.R.attr.collapsedTitleTextAppearance, ir.mservices.mybook.R.attr.collapsedTitleTextColor, ir.mservices.mybook.R.attr.contentScrim, ir.mservices.mybook.R.attr.expandedTitleGravity, ir.mservices.mybook.R.attr.expandedTitleMargin, ir.mservices.mybook.R.attr.expandedTitleMarginBottom, ir.mservices.mybook.R.attr.expandedTitleMarginEnd, ir.mservices.mybook.R.attr.expandedTitleMarginStart, ir.mservices.mybook.R.attr.expandedTitleMarginTop, ir.mservices.mybook.R.attr.expandedTitleTextAppearance, ir.mservices.mybook.R.attr.expandedTitleTextColor, ir.mservices.mybook.R.attr.extraMultilineHeightEnabled, ir.mservices.mybook.R.attr.forceApplySystemWindowInsetTop, ir.mservices.mybook.R.attr.maxLines, ir.mservices.mybook.R.attr.scrimAnimationDuration, ir.mservices.mybook.R.attr.scrimVisibleHeightTrigger, ir.mservices.mybook.R.attr.statusBarScrim, ir.mservices.mybook.R.attr.title, ir.mservices.mybook.R.attr.titleCollapseMode, ir.mservices.mybook.R.attr.titleEnabled, ir.mservices.mybook.R.attr.toolbarId};
    public static final int[] r = {ir.mservices.mybook.R.attr.layout_collapseMode, ir.mservices.mybook.R.attr.layout_collapseParallaxMultiplier};
    public static final int[] s = {ir.mservices.mybook.R.attr.collapsedSize, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.extendMotionSpec, ir.mservices.mybook.R.attr.hideMotionSpec, ir.mservices.mybook.R.attr.showMotionSpec, ir.mservices.mybook.R.attr.shrinkMotionSpec};
    public static final int[] y = {ir.mservices.mybook.R.attr.behavior_autoHide, ir.mservices.mybook.R.attr.behavior_autoShrink};
    public static final int[] z = {R.attr.enabled, R.attr.background, ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.backgroundTintMode, ir.mservices.mybook.R.attr.borderWidth, ir.mservices.mybook.R.attr.carbon_cornerCut, ir.mservices.mybook.R.attr.carbon_cornerCutBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerCutBottomStart, ir.mservices.mybook.R.attr.carbon_cornerCutTopEnd, ir.mservices.mybook.R.attr.carbon_cornerCutTopStart, ir.mservices.mybook.R.attr.carbon_cornerRadius, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomStart, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopStart, ir.mservices.mybook.R.attr.carbon_menu, ir.mservices.mybook.R.attr.carbon_stroke, ir.mservices.mybook.R.attr.carbon_strokeWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.ensureMinTouchTargetSize, ir.mservices.mybook.R.attr.fabCustomSize, ir.mservices.mybook.R.attr.fabSize, ir.mservices.mybook.R.attr.hideMotionSpec, ir.mservices.mybook.R.attr.hoveredFocusedTranslationZ, ir.mservices.mybook.R.attr.maxImageSize, ir.mservices.mybook.R.attr.pressedTranslationZ, ir.mservices.mybook.R.attr.rippleColor, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.showMotionSpec, ir.mservices.mybook.R.attr.useCompatPadding};
    public static final int[] A = {ir.mservices.mybook.R.attr.behavior_autoHide};
    public static final int[] B = {R.attr.gravity, ir.mservices.mybook.R.attr.carbon_cornerCut, ir.mservices.mybook.R.attr.carbon_cornerCutBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerCutBottomStart, ir.mservices.mybook.R.attr.carbon_cornerCutTopEnd, ir.mservices.mybook.R.attr.carbon_cornerCutTopStart, ir.mservices.mybook.R.attr.carbon_cornerRadius, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusBottomStart, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopEnd, ir.mservices.mybook.R.attr.carbon_cornerRadiusTopStart, ir.mservices.mybook.R.attr.carbon_elevation, ir.mservices.mybook.R.attr.carbon_elevationAmbientShadowColor, ir.mservices.mybook.R.attr.carbon_elevationShadowColor, ir.mservices.mybook.R.attr.carbon_elevationSpotShadowColor, ir.mservices.mybook.R.attr.carbon_inAnimation, ir.mservices.mybook.R.attr.carbon_inset, ir.mservices.mybook.R.attr.carbon_insetBottom, ir.mservices.mybook.R.attr.carbon_insetColor, ir.mservices.mybook.R.attr.carbon_insetLeft, ir.mservices.mybook.R.attr.carbon_insetRight, ir.mservices.mybook.R.attr.carbon_insetTop, ir.mservices.mybook.R.attr.carbon_maxHeight, ir.mservices.mybook.R.attr.carbon_maxWidth, ir.mservices.mybook.R.attr.carbon_outAnimation, ir.mservices.mybook.R.attr.carbon_rippleColor, ir.mservices.mybook.R.attr.carbon_rippleHotspot, ir.mservices.mybook.R.attr.carbon_rippleRadius, ir.mservices.mybook.R.attr.carbon_rippleStyle, ir.mservices.mybook.R.attr.carbon_stroke, ir.mservices.mybook.R.attr.carbon_strokeWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.carbon_touchMargin, ir.mservices.mybook.R.attr.carbon_touchMarginBottom, ir.mservices.mybook.R.attr.carbon_touchMarginLeft, ir.mservices.mybook.R.attr.carbon_touchMarginRight, ir.mservices.mybook.R.attr.carbon_touchMarginTop, ir.mservices.mybook.R.attr.itemSpacing, ir.mservices.mybook.R.attr.lineSpacing};
    public static final int[] C = {R.attr.foreground, R.attr.foregroundGravity, ir.mservices.mybook.R.attr.foregroundInsidePadding};
    public static final int[] D = {ir.mservices.mybook.R.attr.paddingBottomSystemWindowInsets, ir.mservices.mybook.R.attr.paddingLeftSystemWindowInsets, ir.mservices.mybook.R.attr.paddingRightSystemWindowInsets, ir.mservices.mybook.R.attr.paddingTopSystemWindowInsets};
    public static final int[] E = {ir.mservices.mybook.R.attr.indeterminateAnimationType, ir.mservices.mybook.R.attr.indicatorDirectionLinear};
    public static final int[] F = {R.attr.inputType};
    public static final int[] G = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.backgroundTintMode, ir.mservices.mybook.R.attr.cornerRadius, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.icon, ir.mservices.mybook.R.attr.iconGravity, ir.mservices.mybook.R.attr.iconPadding, ir.mservices.mybook.R.attr.iconSize, ir.mservices.mybook.R.attr.iconTint, ir.mservices.mybook.R.attr.iconTintMode, ir.mservices.mybook.R.attr.rippleColor, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.strokeColor, ir.mservices.mybook.R.attr.strokeWidth};
    public static final int[] H = {ir.mservices.mybook.R.attr.checkedButton, ir.mservices.mybook.R.attr.selectionRequired, ir.mservices.mybook.R.attr.singleSelection};
    public static final int[] I = {R.attr.windowFullscreen, ir.mservices.mybook.R.attr.dayInvalidStyle, ir.mservices.mybook.R.attr.daySelectedStyle, ir.mservices.mybook.R.attr.dayStyle, ir.mservices.mybook.R.attr.dayTodayStyle, ir.mservices.mybook.R.attr.nestedScrollable, ir.mservices.mybook.R.attr.rangeFillColor, ir.mservices.mybook.R.attr.yearSelectedStyle, ir.mservices.mybook.R.attr.yearStyle, ir.mservices.mybook.R.attr.yearTodayStyle};
    public static final int[] J = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, ir.mservices.mybook.R.attr.itemFillColor, ir.mservices.mybook.R.attr.itemShapeAppearance, ir.mservices.mybook.R.attr.itemShapeAppearanceOverlay, ir.mservices.mybook.R.attr.itemStrokeColor, ir.mservices.mybook.R.attr.itemStrokeWidth, ir.mservices.mybook.R.attr.itemTextColor};
    public static final int[] K = {R.attr.checkable, ir.mservices.mybook.R.attr.cardForegroundColor, ir.mservices.mybook.R.attr.checkedIcon, ir.mservices.mybook.R.attr.checkedIconMargin, ir.mservices.mybook.R.attr.checkedIconSize, ir.mservices.mybook.R.attr.checkedIconTint, ir.mservices.mybook.R.attr.rippleColor, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.state_dragged, ir.mservices.mybook.R.attr.strokeColor, ir.mservices.mybook.R.attr.strokeWidth};
    public static final int[] L = {ir.mservices.mybook.R.attr.buttonTint, ir.mservices.mybook.R.attr.useMaterialThemeColors};
    public static final int[] M = {ir.mservices.mybook.R.attr.dividerColor, ir.mservices.mybook.R.attr.dividerInsetEnd, ir.mservices.mybook.R.attr.dividerInsetStart, ir.mservices.mybook.R.attr.dividerThickness};
    public static final int[] N = {ir.mservices.mybook.R.attr.buttonTint, ir.mservices.mybook.R.attr.useMaterialThemeColors};
    public static final int[] O = {ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay};
    public static final int[] P = {R.attr.letterSpacing, R.attr.lineHeight, ir.mservices.mybook.R.attr.lineHeight};
    public static final int[] Q = {R.attr.textAppearance, R.attr.lineHeight, ir.mservices.mybook.R.attr.lineHeight};
    public static final int[] R = {ir.mservices.mybook.R.attr.navigationIconTint, ir.mservices.mybook.R.attr.subtitleCentered, ir.mservices.mybook.R.attr.titleCentered};
    public static final int[] S = {R.attr.height, R.attr.width, R.attr.color, ir.mservices.mybook.R.attr.marginHorizontal, ir.mservices.mybook.R.attr.shapeAppearance};
    public static final int[] T = {ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.itemActiveIndicatorStyle, ir.mservices.mybook.R.attr.itemBackground, ir.mservices.mybook.R.attr.itemIconSize, ir.mservices.mybook.R.attr.itemIconTint, ir.mservices.mybook.R.attr.itemPaddingBottom, ir.mservices.mybook.R.attr.itemPaddingTop, ir.mservices.mybook.R.attr.itemRippleColor, ir.mservices.mybook.R.attr.itemTextAppearanceActive, ir.mservices.mybook.R.attr.itemTextAppearanceInactive, ir.mservices.mybook.R.attr.itemTextColor, ir.mservices.mybook.R.attr.labelVisibilityMode, ir.mservices.mybook.R.attr.menu};
    public static final int[] U = {ir.mservices.mybook.R.attr.headerLayout, ir.mservices.mybook.R.attr.menuGravity};
    public static final int[] V = {R.attr.background, R.attr.fitsSystemWindows, R.attr.maxWidth, ir.mservices.mybook.R.attr.carbon_theme, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.headerLayout, ir.mservices.mybook.R.attr.itemBackground, ir.mservices.mybook.R.attr.itemHorizontalPadding, ir.mservices.mybook.R.attr.itemIconPadding, ir.mservices.mybook.R.attr.itemIconSize, ir.mservices.mybook.R.attr.itemIconTint, ir.mservices.mybook.R.attr.itemMaxLines, ir.mservices.mybook.R.attr.itemShapeAppearance, ir.mservices.mybook.R.attr.itemShapeAppearanceOverlay, ir.mservices.mybook.R.attr.itemShapeFillColor, ir.mservices.mybook.R.attr.itemShapeInsetBottom, ir.mservices.mybook.R.attr.itemShapeInsetEnd, ir.mservices.mybook.R.attr.itemShapeInsetStart, ir.mservices.mybook.R.attr.itemShapeInsetTop, ir.mservices.mybook.R.attr.itemTextAppearance, ir.mservices.mybook.R.attr.itemTextColor, ir.mservices.mybook.R.attr.menu, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.subheaderColor, ir.mservices.mybook.R.attr.subheaderTextAppearance};
    public static final int[] W = {ir.mservices.mybook.R.attr.materialCircleRadius};
    public static final int[] X = {ir.mservices.mybook.R.attr.minSeparation, ir.mservices.mybook.R.attr.values};
    public static final int[] Y = {ir.mservices.mybook.R.attr.insetForeground};
    public static final int[] Z = {ir.mservices.mybook.R.attr.behavior_overlapTop};
    public static final int[] a0 = {ir.mservices.mybook.R.attr.cornerFamily, ir.mservices.mybook.R.attr.cornerFamilyBottomLeft, ir.mservices.mybook.R.attr.cornerFamilyBottomRight, ir.mservices.mybook.R.attr.cornerFamilyTopLeft, ir.mservices.mybook.R.attr.cornerFamilyTopRight, ir.mservices.mybook.R.attr.cornerSize, ir.mservices.mybook.R.attr.cornerSizeBottomLeft, ir.mservices.mybook.R.attr.cornerSizeBottomRight, ir.mservices.mybook.R.attr.cornerSizeTopLeft, ir.mservices.mybook.R.attr.cornerSizeTopRight};
    public static final int[] b0 = {ir.mservices.mybook.R.attr.contentPadding, ir.mservices.mybook.R.attr.contentPaddingBottom, ir.mservices.mybook.R.attr.contentPaddingEnd, ir.mservices.mybook.R.attr.contentPaddingLeft, ir.mservices.mybook.R.attr.contentPaddingRight, ir.mservices.mybook.R.attr.contentPaddingStart, ir.mservices.mybook.R.attr.contentPaddingTop, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.strokeColor, ir.mservices.mybook.R.attr.strokeWidth};
    public static final int[] c0 = {R.attr.enabled, R.attr.value, R.attr.stepSize, R.attr.valueFrom, R.attr.valueTo, ir.mservices.mybook.R.attr.haloColor, ir.mservices.mybook.R.attr.haloRadius, ir.mservices.mybook.R.attr.labelBehavior, ir.mservices.mybook.R.attr.labelStyle, ir.mservices.mybook.R.attr.thumbColor, ir.mservices.mybook.R.attr.thumbElevation, ir.mservices.mybook.R.attr.thumbRadius, ir.mservices.mybook.R.attr.thumbStrokeColor, ir.mservices.mybook.R.attr.thumbStrokeWidth, ir.mservices.mybook.R.attr.tickColor, ir.mservices.mybook.R.attr.tickColorActive, ir.mservices.mybook.R.attr.tickColorInactive, ir.mservices.mybook.R.attr.tickVisible, ir.mservices.mybook.R.attr.trackColor, ir.mservices.mybook.R.attr.trackColorActive, ir.mservices.mybook.R.attr.trackColorInactive, ir.mservices.mybook.R.attr.trackHeight};
    public static final int[] d0 = {R.attr.maxWidth, ir.mservices.mybook.R.attr.actionTextColorAlpha, ir.mservices.mybook.R.attr.animationMode, ir.mservices.mybook.R.attr.backgroundOverlayColorAlpha, ir.mservices.mybook.R.attr.backgroundTint, ir.mservices.mybook.R.attr.backgroundTintMode, ir.mservices.mybook.R.attr.elevation, ir.mservices.mybook.R.attr.maxActionInlineWidth};
    public static final int[] e0 = {ir.mservices.mybook.R.attr.useMaterialThemeColors};
    public static final int[] f0 = {R.attr.icon, R.attr.layout, R.attr.text};
    public static final int[] g0 = {ir.mservices.mybook.R.attr.tabBackground, ir.mservices.mybook.R.attr.tabContentStart, ir.mservices.mybook.R.attr.tabGravity, ir.mservices.mybook.R.attr.tabIconTint, ir.mservices.mybook.R.attr.tabIconTintMode, ir.mservices.mybook.R.attr.tabIndicator, ir.mservices.mybook.R.attr.tabIndicatorAnimationDuration, ir.mservices.mybook.R.attr.tabIndicatorAnimationMode, ir.mservices.mybook.R.attr.tabIndicatorColor, ir.mservices.mybook.R.attr.tabIndicatorFullWidth, ir.mservices.mybook.R.attr.tabIndicatorGravity, ir.mservices.mybook.R.attr.tabIndicatorHeight, ir.mservices.mybook.R.attr.tabInlineLabel, ir.mservices.mybook.R.attr.tabMaxWidth, ir.mservices.mybook.R.attr.tabMinWidth, ir.mservices.mybook.R.attr.tabMode, ir.mservices.mybook.R.attr.tabPadding, ir.mservices.mybook.R.attr.tabPaddingBottom, ir.mservices.mybook.R.attr.tabPaddingEnd, ir.mservices.mybook.R.attr.tabPaddingStart, ir.mservices.mybook.R.attr.tabPaddingTop, ir.mservices.mybook.R.attr.tabRippleColor, ir.mservices.mybook.R.attr.tabSelectedTextColor, ir.mservices.mybook.R.attr.tabTextAppearance, ir.mservices.mybook.R.attr.tabTextColor, ir.mservices.mybook.R.attr.tabUnboundedRipple};
    public static final int[] h0 = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.textAllCaps, R.attr.fontFamily, R.attr.textFontWeight, ir.mservices.mybook.R.attr.carbon_font, ir.mservices.mybook.R.attr.carbon_fontFamily, ir.mservices.mybook.R.attr.carbon_fontPath, ir.mservices.mybook.R.attr.fontFamily, ir.mservices.mybook.R.attr.fontVariationSettings, ir.mservices.mybook.R.attr.textAllCaps, ir.mservices.mybook.R.attr.textLocale};
    public static final int[] i0 = {ir.mservices.mybook.R.attr.textInputLayoutFocusedRectEnabled};
    public static final int[] j0 = {R.attr.enabled, R.attr.textColorHint, R.attr.maxWidth, R.attr.minWidth, R.attr.hint, ir.mservices.mybook.R.attr.boxBackgroundColor, ir.mservices.mybook.R.attr.boxBackgroundMode, ir.mservices.mybook.R.attr.boxCollapsedPaddingTop, ir.mservices.mybook.R.attr.boxCornerRadiusBottomEnd, ir.mservices.mybook.R.attr.boxCornerRadiusBottomStart, ir.mservices.mybook.R.attr.boxCornerRadiusTopEnd, ir.mservices.mybook.R.attr.boxCornerRadiusTopStart, ir.mservices.mybook.R.attr.boxStrokeColor, ir.mservices.mybook.R.attr.boxStrokeErrorColor, ir.mservices.mybook.R.attr.boxStrokeWidth, ir.mservices.mybook.R.attr.boxStrokeWidthFocused, ir.mservices.mybook.R.attr.counterEnabled, ir.mservices.mybook.R.attr.counterMaxLength, ir.mservices.mybook.R.attr.counterOverflowTextAppearance, ir.mservices.mybook.R.attr.counterOverflowTextColor, ir.mservices.mybook.R.attr.counterTextAppearance, ir.mservices.mybook.R.attr.counterTextColor, ir.mservices.mybook.R.attr.endIconCheckable, ir.mservices.mybook.R.attr.endIconContentDescription, ir.mservices.mybook.R.attr.endIconDrawable, ir.mservices.mybook.R.attr.endIconMode, ir.mservices.mybook.R.attr.endIconTint, ir.mservices.mybook.R.attr.endIconTintMode, ir.mservices.mybook.R.attr.errorContentDescription, ir.mservices.mybook.R.attr.errorEnabled, ir.mservices.mybook.R.attr.errorIconDrawable, ir.mservices.mybook.R.attr.errorIconTint, ir.mservices.mybook.R.attr.errorIconTintMode, ir.mservices.mybook.R.attr.errorTextAppearance, ir.mservices.mybook.R.attr.errorTextColor, ir.mservices.mybook.R.attr.expandedHintEnabled, ir.mservices.mybook.R.attr.helperText, ir.mservices.mybook.R.attr.helperTextEnabled, ir.mservices.mybook.R.attr.helperTextTextAppearance, ir.mservices.mybook.R.attr.helperTextTextColor, ir.mservices.mybook.R.attr.hintAnimationEnabled, ir.mservices.mybook.R.attr.hintEnabled, ir.mservices.mybook.R.attr.hintTextAppearance, ir.mservices.mybook.R.attr.hintTextColor, ir.mservices.mybook.R.attr.passwordToggleContentDescription, ir.mservices.mybook.R.attr.passwordToggleDrawable, ir.mservices.mybook.R.attr.passwordToggleEnabled, ir.mservices.mybook.R.attr.passwordToggleTint, ir.mservices.mybook.R.attr.passwordToggleTintMode, ir.mservices.mybook.R.attr.placeholderText, ir.mservices.mybook.R.attr.placeholderTextAppearance, ir.mservices.mybook.R.attr.placeholderTextColor, ir.mservices.mybook.R.attr.prefixText, ir.mservices.mybook.R.attr.prefixTextAppearance, ir.mservices.mybook.R.attr.prefixTextColor, ir.mservices.mybook.R.attr.shapeAppearance, ir.mservices.mybook.R.attr.shapeAppearanceOverlay, ir.mservices.mybook.R.attr.startIconCheckable, ir.mservices.mybook.R.attr.startIconContentDescription, ir.mservices.mybook.R.attr.startIconDrawable, ir.mservices.mybook.R.attr.startIconTint, ir.mservices.mybook.R.attr.startIconTintMode, ir.mservices.mybook.R.attr.suffixText, ir.mservices.mybook.R.attr.suffixTextAppearance, ir.mservices.mybook.R.attr.suffixTextColor};
    public static final int[] k0 = {R.attr.textAppearance, ir.mservices.mybook.R.attr.enforceMaterialTheme, ir.mservices.mybook.R.attr.enforceTextAppearance};
    public static final int[] l0 = {R.attr.textAppearance, R.attr.textColor, R.attr.padding, R.attr.layout_margin, R.attr.minWidth, R.attr.minHeight, R.attr.text, ir.mservices.mybook.R.attr.backgroundTint};
    public static final b50 m0 = new b50();

    public static final UndeliveredElementException a(y31 y31Var, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            y31Var.invoke(obj);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(z6.a("Exception in undelivered element handler for ", obj), th);
            }
            nu.a(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }

    public static void b(Object obj, Object obj2) {
        if (obj == null) {
            String strValueOf = String.valueOf(obj2);
            throw new NullPointerException(l2.b(strValueOf.length() + 24, "null key in entry: null=", strValueOf));
        }
        if (obj2 != null) {
            return;
        }
        String strValueOf2 = String.valueOf(obj);
        throw new NullPointerException(wc0.d(strValueOf2.length() + 26, "null value in entry: ", strValueOf2, "=null"));
    }

    @CanIgnoreReturnValue
    public static int c(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(str.length() + 40);
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void d(boolean z2) {
        fp0.m(z2, "no calls to next() since the last call to remove()");
    }

    public static final ArrayList f(jp jpVar) {
        kb.f(jpVar, "<this>");
        ArrayList arrayList = new ArrayList();
        if (jpVar.hasAudioFileOnLocal()) {
            arrayList.addAll(jpVar.getAudioFilesOnLocal());
        } else {
            arrayList.addAll(jpVar.getSampleAudioFiles());
            arrayList.add(new zn(-123456, -123456, "", ""));
            for (zn znVar : jpVar.getAudioFileOnServer()) {
                znVar.setPlayable(false);
                arrayList.add(znVar);
            }
        }
        return arrayList;
    }

    public static final HashMap g(jp jpVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        HashMap map = new HashMap();
        for (bg bgVar : jpVar.getAuthorList()) {
            int i2 = bgVar.type;
            if (i2 == 1) {
                arrayList.add(bgVar.getFullName());
                map.put(Integer.valueOf(bgVar.type), arrayList);
            } else if (i2 == 2) {
                arrayList2.add(bgVar.getFullName());
                map.put(Integer.valueOf(bgVar.type), arrayList2);
            } else if (i2 == 3) {
                arrayList3.add(bgVar.getFullName());
                map.put(Integer.valueOf(bgVar.type), arrayList3);
            } else if (i2 == 4) {
                arrayList4.add(bgVar.getFullName());
                map.put(Integer.valueOf(bgVar.type), arrayList4);
            } else if (i2 == 5) {
                arrayList5.add(bgVar.getFullName());
                map.put(Integer.valueOf(bgVar.type), arrayList5);
            }
        }
        return map;
    }

    public static final boolean h(jp jpVar, boolean z2, boolean z3, boolean z4) {
        if (z2 || !jpVar.hasAudioFileOnLocal() || z4 || z3) {
            return !jpVar.hasAudioFileOnLocal() && jpVar.getSampleAudioFiles().size() > 0;
        }
        return true;
    }

    @Override // defpackage.ta2
    public Object e() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i2 = Rpc.h;
        return bundle != null && bundle.containsKey("google.messenger") ? Tasks.forResult(null) : Tasks.forResult(bundle);
    }
}

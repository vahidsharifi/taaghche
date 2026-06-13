package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.taaghche_epub.view.Circle;
import ir.taaghche.taaghche_epub.view.Triangle;

/* JADX INFO: loaded from: classes2.dex */
public class EpubHighlightMenuBindingImpl extends EpubHighlightMenuBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.epubHighlightMenuMainLayout, 1);
        sparseIntArray.put(R.id.epubHighlightMenuTranslate, 2);
        sparseIntArray.put(R.id.divider1, 3);
        sparseIntArray.put(R.id.epubHighlightMenuWiki, 4);
        sparseIntArray.put(R.id.divider2, 5);
        sparseIntArray.put(R.id.epubHighlightMenuStartShare, 6);
        sparseIntArray.put(R.id.divider3, 7);
        sparseIntArray.put(R.id.epubHighlightMenuAddNote, 8);
        sparseIntArray.put(R.id.divider4, 9);
        sparseIntArray.put(R.id.epubHighlightMenuStartHighlight, 10);
        sparseIntArray.put(R.id.epubHighlightMenuShareLayout, 11);
        sparseIntArray.put(R.id.epubHighlightMenuShareOthers, 12);
        sparseIntArray.put(R.id.divider5, 13);
        sparseIntArray.put(R.id.epubHighlightMenuShareTaaghche, 14);
        sparseIntArray.put(R.id.txtHighlightMenuLeftOuterContainer, 15);
        sparseIntArray.put(R.id.txtHighlightMenuLeftOuter, 16);
        sparseIntArray.put(R.id.txtHighlightMenuRightOuterContainer, 17);
        sparseIntArray.put(R.id.txtHighlightMenuRightOuter, 18);
        sparseIntArray.put(R.id.epubHighlightMenuEditContentLayout, 19);
        sparseIntArray.put(R.id.txtHighlightMenuLeft, 20);
        sparseIntArray.put(R.id.highlightMenuLeftLine, 21);
        sparseIntArray.put(R.id.epubHighlightMenuDelete, 22);
        sparseIntArray.put(R.id.epubHighlightMenuShareHighlighted, 23);
        sparseIntArray.put(R.id.epubHighlightMenuEditNote, 24);
        sparseIntArray.put(R.id.epubHighlightMenuColor1, 25);
        sparseIntArray.put(R.id.epubHighlightMenuColor2, 26);
        sparseIntArray.put(R.id.epubHighlightMenuColor3, 27);
        sparseIntArray.put(R.id.epubHighlightMenuColor4, 28);
        sparseIntArray.put(R.id.epubHighlightMenuColor5, 29);
        sparseIntArray.put(R.id.highlightMenuRightLine, 30);
        sparseIntArray.put(R.id.txtHighlightMenuRight, 31);
        sparseIntArray.put(R.id.highlightMenuTriangle, 32);
        sparseIntArray.put(R.id.outerTriangle, 33);
        sparseIntArray.put(R.id.innerTriangle, 34);
    }

    public EpubHighlightMenuBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 35, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    private EpubHighlightMenuBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (View) objArr[5], (View) objArr[7], (View) objArr[9], (View) objArr[13], (TextView) objArr[8], (Circle) objArr[25], (Circle) objArr[26], (Circle) objArr[27], (Circle) objArr[28], (Circle) objArr[29], (ImageView) objArr[22], (LinearLayout) objArr[19], (ImageView) objArr[24], (LinearLayout) objArr[1], (ImageView) objArr[23], (LinearLayout) objArr[11], (TextView) objArr[12], (TextView) objArr[14], (ImageView) objArr[10], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[4], (View) objArr[21], (View) objArr[30], (FrameLayout) objArr[32], (Triangle) objArr[34], (Triangle) objArr[33], (ImageView) objArr[20], (ImageView) objArr[16], (FrameLayout) objArr[15], (ImageView) objArr[31], (ImageView) objArr[18], (FrameLayout) objArr[17]);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}

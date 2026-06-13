package carbon.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.RecyclerView;
import defpackage.d7;
import defpackage.dt3;
import defpackage.e7;
import defpackage.h61;
import defpackage.hv;
import defpackage.ko0;
import defpackage.lo0;
import defpackage.oo0;
import defpackage.qt1;
import defpackage.uz2;
import ir.mservices.mybook.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DropDown<Type extends Serializable> extends EditText {
    public static final /* synthetic */ int H0 = 0;
    public List<Type> A0;
    public oo0<Type> B0;
    public h<Type> C0;
    public i<Type> D0;
    public boolean E0;
    public GestureDetector F0;
    public RecyclerView.b<Type> G0;
    public dt3 y0;
    public f<Type> z0;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            DropDown dropDown = DropDown.this;
            oo0<Type> oo0Var = dropDown.B0;
            Type typeA = dropDown.z0.a(dropDown.getText().toString());
            if (oo0Var.c().e.get(0) == oo0Var.h) {
                oo0Var.c().e.remove(0);
                oo0Var.c().notifyItemRemoved(0);
            }
            if (!oo0Var.c().e.contains(typeA) && oo0Var.e == j.Editable) {
                oo0Var.h = typeA;
                if (typeA != null) {
                    oo0Var.c().e.add(0, oo0Var.h);
                    oo0Var.c().notifyItemInserted(0);
                }
            }
            oo0<Type> oo0Var2 = dropDown.B0;
            oo0Var2.b = dropDown;
            oo0Var2.showAtLocation(dropDown, 8388659, 0, 0);
            oo0Var2.update();
            ((FrameLayout) oo0Var2.getContentView().findViewById(R.id.carbon_popupContainer)).h(0);
            dropDown.E0 = true;
            return true;
        }
    }

    public class b implements RecyclerView.b<Type> {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
        @Override // carbon.widget.RecyclerView.b
        public final void a(Object obj, int i) {
            DropDown dropDown = DropDown.this;
            oo0<Type> oo0Var = dropDown.B0;
            j jVar = oo0Var.e;
            j jVar2 = j.MultiSelect;
            if (jVar == jVar2) {
                if (oo0Var.f.contains(Integer.valueOf(i))) {
                    ?? r5 = oo0Var.f;
                    r5.remove(r5.indexOf(Integer.valueOf(i)));
                } else {
                    oo0Var.f.add(Integer.valueOf(i));
                }
                Object objFindViewHolderForAdapterPosition = oo0Var.a.findViewHolderForAdapterPosition(i);
                if (objFindViewHolderForAdapterPosition instanceof Checkable) {
                    ((Checkable) objFindViewHolderForAdapterPosition).toggle();
                }
                h<Type> hVar = DropDown.this.C0;
                if (hVar != null) {
                    hVar.a();
                }
                i<Type> iVar = DropDown.this.D0;
                if (iVar != null) {
                    iVar.a();
                }
            } else {
                int selectedIndex = dropDown.getSelectedIndex();
                DropDown.this.setSelectedIndex(i);
                h<Type> hVar2 = DropDown.this.C0;
                if (hVar2 != null) {
                    hVar2.a();
                }
                i<Type> iVar2 = DropDown.this.D0;
                if (iVar2 != null && selectedIndex != i) {
                    iVar2.a();
                }
            }
            DropDown dropDown2 = DropDown.this;
            dropDown2.setText(dropDown2.B0.d());
            if (jVar != jVar2) {
                DropDown.this.B0.dismiss();
            }
        }
    }

    public static class c<Type> extends qt1<k, Type> {
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            k kVar = (k) viewHolder;
            kVar.a.setText(this.e.get(i).toString());
            kVar.itemView.setOnClickListener(new ko0(this, kVar, 0));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new k(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.carbon_popupmenu_item, viewGroup, false));
        }
    }

    public static class d<Type> extends qt1<e, Type> {
        public List<Integer> f;

        public d(List<Integer> list) {
            this.f = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            e eVar = (e) viewHolder;
            eVar.a.setText(this.e.get(i).toString());
            eVar.a.setChecked(this.f.contains(Integer.valueOf(i)));
            eVar.itemView.setOnClickListener(new lo0(this, eVar, 0));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.carbon_popupmenu_checkableitem, viewGroup, false));
        }
    }

    public static class e extends RecyclerView.ViewHolder implements Checkable {
        public CheckBox a;

        public e(View view) {
            super(view);
            this.a = (CheckBox) view.findViewById(R.id.carbon_itemCheckText);
        }

        @Override // android.widget.Checkable
        public final boolean isChecked() {
            return this.a.isChecked();
        }

        @Override // android.widget.Checkable
        public final void setChecked(boolean z) {
            this.a.setChecked(z);
        }

        @Override // android.widget.Checkable
        public final void toggle() {
            this.a.toggle();
        }
    }

    public interface f<Type> {
        Type a(String str);
    }

    public enum g {
        Over,
        Fit
    }

    public interface h<Type> {
        void a();
    }

    public interface i<Type> {
        void a();
    }

    public enum j {
        /* JADX INFO: Fake field, exist only in values array */
        SingleSelect,
        MultiSelect,
        Editable
    }

    public static class k extends RecyclerView.ViewHolder {
        public TextView a;

        public k(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.carbon_itemText);
        }
    }

    public DropDown(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.carbon_dropDownStyle);
        this.z0 = e7.c;
        this.A0 = new ArrayList();
        this.E0 = false;
        this.F0 = new GestureDetector(new a());
        this.G0 = new b();
        q(context, attributeSet, R.attr.carbon_dropDownStyle);
    }

    public qt1<?, Type> getAdapter() {
        return this.B0.c();
    }

    public g getMode() {
        return this.B0.c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public int getSelectedIndex() {
        oo0<Type> oo0Var = this.B0;
        if (oo0Var.f.isEmpty()) {
            return -1;
        }
        return ((Integer) oo0Var.f.get(0)).intValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public int[] getSelectedIndices() {
        oo0<Type> oo0Var = this.B0;
        int[] iArr = new int[oo0Var.f.size()];
        for (int i2 = 0; i2 < oo0Var.f.size(); i2++) {
            iArr[i2] = ((Integer) oo0Var.f.get(i2)).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public Type getSelectedItem() {
        oo0<Type> oo0Var = this.B0;
        return oo0Var.f.isEmpty() ? null : oo0Var.c().getItem(((Integer) oo0Var.f.get(0)).intValue());
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public List<Type> getSelectedItems() {
        oo0<Type> oo0Var = this.B0;
        oo0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = oo0Var.f.iterator();
        while (it.hasNext()) {
            arrayList.add(oo0Var.c().getItem(((Integer) it.next()).intValue()));
        }
        return arrayList;
    }

    public j getStyle() {
        return this.B0.e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.E0) {
            oo0<Type> oo0Var = this.B0;
            oo0Var.b = this;
            oo0Var.showAtLocation(this, 8388659, 0, 0);
            oo0Var.update();
            ((FrameLayout) oo0Var.getContentView().findViewById(R.id.carbon_popupContainer)).setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.E0) {
            this.B0.b();
        }
    }

    @Override // carbon.widget.EditText, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        oo0<Type> oo0Var;
        super.onLayout(z, i2, i3, i4, i5);
        if (z && (oo0Var = this.B0) != null && ((FrameLayout) oo0Var.getContentView().findViewById(R.id.carbon_popupContainer)).getAnimator() == null) {
            this.B0.update();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        this.E0 = savedState.a > 0;
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.E0 ? 1 : 0;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j jVar = this.B0.e;
        j jVar2 = j.Editable;
        if ((jVar != jVar2 || motionEvent.getX() < (getWidth() - getPaddingRight()) - this.y0.getBounds().width()) && this.B0.e == jVar2) {
            return super.onTouchEvent(motionEvent);
        }
        this.F0.onTouchEvent(motionEvent);
        return true;
    }

    public final void q(Context context, AttributeSet attributeSet, int i2) {
        if (!isInEditMode()) {
            this.y0 = new dt3(getResources(), R.raw.carbon_dropdown);
            int iC = (int) (hv.c(getContext()) * 24.0f);
            this.y0.setBounds(0, 0, iC, iC);
            setCompoundDrawables(null, null, this.y0, null);
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.p, i2, R.style.carbon_DropDown);
        oo0<Type> oo0Var = new oo0<>(new ContextThemeWrapper(context, typedArrayObtainStyledAttributes.getResourceId(1, -1)));
        this.B0 = oo0Var;
        oo0Var.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: jo0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.a.E0 = false;
            }
        });
        this.B0.c = g.values()[typedArrayObtainStyledAttributes.getInt(0, 0)];
        setStyle(j.values()[typedArrayObtainStyledAttributes.getInt(2, 0)]);
        oo0<Type> oo0Var2 = this.B0;
        RecyclerView.b<Type> bVar = this.G0;
        oo0Var2.g = bVar;
        oo0Var2.c().a = bVar;
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setAdapter(uz2<Type> uz2Var) {
        oo0<Type> oo0Var = this.B0;
        if (uz2Var == null) {
            oo0Var.a.setAdapter(oo0Var.d);
        } else {
            oo0Var.a.setAdapter(uz2Var);
        }
        setText(this.B0.d());
    }

    public void setCustomItemFactory(f<Type> fVar) {
        this.z0 = fVar;
    }

    public void setItems(Type[] typeArr) {
        this.A0.clear();
        this.A0.addAll(Arrays.asList(typeArr));
        oo0<Type> oo0Var = this.B0;
        oo0Var.d.c(this.A0);
        oo0Var.d.notifyDataSetChanged();
        setSelectedIndex(0);
    }

    public void setMode(g gVar) {
        this.B0.c = gVar;
    }

    public void setOnItemSelectedListener(h<Type> hVar) {
        this.C0 = hVar;
    }

    public void setOnSelectionChangedListener(i<Type> iVar) {
        this.D0 = iVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public void setSelectedIndex(int i2) {
        oo0<Type> oo0Var = this.B0;
        oo0Var.f.clear();
        oo0Var.f.add(Integer.valueOf(i2));
        setText(getAdapter().getItem(i2).toString());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public void setSelectedIndices(int[] iArr) {
        oo0<Type> oo0Var = this.B0;
        oo0Var.f.clear();
        for (int i2 : iArr) {
            oo0Var.f.add(Integer.valueOf(i2));
        }
    }

    public void setSelectedItem(Type type) {
        for (int i2 = 0; i2 < this.A0.size(); i2++) {
            if (this.A0.get(i2).equals(type)) {
                setSelectedIndex(i2);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<java.lang.Integer>] */
    public void setSelectedItems(List<Type> list) {
        oo0<Type> oo0Var = this.B0;
        List<Type> list2 = oo0Var.c().e;
        oo0Var.f.clear();
        for (Type type : list) {
            int i2 = 0;
            while (true) {
                if (i2 >= list2.size()) {
                    break;
                }
                if (list2.get(i2).equals(type)) {
                    oo0Var.f.add(Integer.valueOf(i2));
                    break;
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setStyle(@NonNull j jVar) {
        oo0<Type> oo0Var = this.B0;
        oo0Var.e = jVar;
        qt1 dVar = jVar == j.MultiSelect ? new d(oo0Var.f) : new c();
        if (oo0Var.a.getAdapter() == oo0Var.d) {
            oo0Var.a.setAdapter(dVar);
        }
        oo0Var.d = dVar;
        dVar.a = oo0Var.g;
        if (jVar == j.Editable) {
            setFocusableInTouchMode(true);
            setCursorVisible(true);
            setLongClickable(true);
        } else {
            setFocusableInTouchMode(false);
            setCursorVisible(false);
            setLongClickable(false);
        }
    }

    public static class SavedState implements Parcelable {
        public int a;
        public Parcelable b;
        public static final AnonymousClass1 c = new SavedState() { // from class: carbon.widget.DropDown.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
            this.b = null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeParcelable(this.b, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcelable parcelable) {
            this.b = parcelable == c ? null : parcelable;
        }

        public SavedState(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(EditText.class.getClassLoader());
            this.b = parcelable == null ? c : parcelable;
            this.a = parcel.readInt();
        }
    }

    public void setItems(List<Type> list) {
        this.A0 = list;
        oo0<Type> oo0Var = this.B0;
        oo0Var.d.c(list);
        oo0Var.d.notifyDataSetChanged();
        setSelectedIndex(0);
    }

    public DropDown(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.z0 = d7.d;
        this.A0 = new ArrayList();
        this.E0 = false;
        this.F0 = new GestureDetector(new a());
        this.G0 = new b();
        q(context, attributeSet, i2);
    }
}

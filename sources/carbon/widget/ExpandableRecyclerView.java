package carbon.widget;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.ExpandableRecyclerView;
import defpackage.dd;

/* JADX INFO: loaded from: classes.dex */
public class ExpandableRecyclerView extends RecyclerView {

    public static abstract class a<CVH extends RecyclerView.ViewHolder, GVH extends RecyclerView.ViewHolder, C, G> extends dd<RecyclerView.ViewHolder, Object> {
        public SparseBooleanArray b = new SparseBooleanArray();

        public abstract Object b();

        public abstract int c();

        public abstract int d();

        public abstract Object e();

        public abstract int f();

        public final boolean g(int i) {
            return this.b.get(i);
        }

        @Override // defpackage.dd, carbon.widget.AutoCompleteEditText.a
        public final Object getItem(int i) {
            int i2 = 0;
            while (i2 < f()) {
                if (i > 0 && !g(i2)) {
                    i--;
                } else if (i > 0 && g(i2)) {
                    int i3 = i - 1;
                    if (i3 < c()) {
                        return b();
                    }
                    i = i3 - c();
                } else if (i == 0) {
                    return e();
                }
                i2++;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int i = 0;
            for (int i2 = 0; i2 < f(); i2++) {
                int iC = 1;
                if (g(i2)) {
                    iC = 1 + c();
                }
                i += iC;
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            int i2 = 0;
            while (i2 < f()) {
                if (i > 0 && !g(i2)) {
                    i--;
                } else if (i > 0 && g(i2)) {
                    int i3 = i - 1;
                    if (i3 < c()) {
                        return d();
                    }
                    i = i3 - c();
                } else if (i == 0) {
                    return 0;
                }
                i2++;
            }
            throw new IndexOutOfBoundsException();
        }

        public abstract RecyclerView.ViewHolder h();

        public abstract RecyclerView.ViewHolder i();

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, int i) {
            final int i2 = 0;
            while (i2 < f()) {
                if (i > 0 && !g(i2)) {
                    i--;
                } else if (i > 0 && g(i2)) {
                    final int i3 = i - 1;
                    if (i3 < c()) {
                        viewHolder.itemView.setAlpha(1.0f);
                        viewHolder.itemView.setOnClickListener(new View.OnClickListener(i2, i3) { // from class: yv0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.a.getClass();
                            }
                        });
                        return;
                    }
                    i = i3 - c();
                } else if (i == 0) {
                    if (viewHolder instanceof b) {
                        ((b) viewHolder).c(g(i2));
                    }
                    viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: zv0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ExpandableRecyclerView.a aVar = this.a;
                            int i4 = i2;
                            RecyclerView.ViewHolder viewHolder2 = viewHolder;
                            if (!aVar.g(i4)) {
                                if (!aVar.g(i4)) {
                                    int iC = 0;
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        iC++;
                                        if (aVar.g(i5)) {
                                            iC = aVar.c() + iC;
                                        }
                                    }
                                    aVar.notifyItemRangeInserted(iC + 1, aVar.c());
                                    aVar.b.put(i4, true);
                                }
                                if (viewHolder2 instanceof ExpandableRecyclerView.b) {
                                    ((ExpandableRecyclerView.b) viewHolder2).b();
                                    return;
                                }
                                return;
                            }
                            if (aVar.g(i4)) {
                                int iC2 = 0;
                                for (int i6 = 0; i6 < i4; i6++) {
                                    iC2++;
                                    if (aVar.g(i6)) {
                                        iC2 = aVar.c() + iC2;
                                    }
                                }
                                aVar.notifyItemRangeRemoved(iC2 + 1, aVar.c());
                                aVar.b.put(i4, false);
                            }
                            if (viewHolder2 instanceof ExpandableRecyclerView.b) {
                                ((ExpandableRecyclerView.b) viewHolder2).a();
                            }
                        }
                    });
                    return;
                }
                i2++;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return i == 0 ? i() : h();
        }
    }

    public static abstract class b extends RecyclerView.ViewHolder {
        public abstract void a();

        public abstract void b();

        public abstract void c(boolean z);
    }

    public ExpandableRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        if (getAdapter() != null) {
            ((a) getAdapter()).b = savedState.a;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (getAdapter() != null) {
            savedState.a = ((a) getAdapter()).b;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (!(adapter instanceof a)) {
            throw new IllegalArgumentException("adapter has to be of type ExpandableRecyclerView.Adapter");
        }
        super.setAdapter(adapter);
    }

    public static class SavedState implements Parcelable {
        public SparseBooleanArray a;
        public Parcelable b;
        public static final AnonymousClass1 c = new SavedState() { // from class: carbon.widget.ExpandableRecyclerView.SavedState.1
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
            parcel.writeSparseBooleanArray(this.a);
        }

        public SavedState(Parcelable parcelable) {
            this.b = parcelable == c ? null : parcelable;
        }

        public SavedState(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(ExpandableRecyclerView.class.getClassLoader());
            this.b = parcelable == null ? c : parcelable;
            this.a = parcel.readSparseBooleanArray();
        }
    }

    public ExpandableRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

package com.amazon.rabbit.android.calendar.internal;

import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes28.dex */
public class ViewRecycler {
    private static final int VIEW_CACHE_SIZE = 60;
    private static final int VIEW_GROUP_CACHE_SIZE = 4;
    private SparseArray<ArrayList<View>> mViewSparseArray = new SparseArray<>();

    public interface RecyclableViewGroup {
        void recycle();
    }

    public View getView(int i2) {
        ArrayList<View> arrayList = this.mViewSparseArray.get(i2, new ArrayList<>());
        if (!arrayList.isEmpty()) {
            return arrayList.remove(0);
        }
        this.mViewSparseArray.put(i2, arrayList);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void releaseView(int i2, View view) {
        int i3;
        if (view != 0) {
            ArrayList<View> arrayList = this.mViewSparseArray.get(i2, new ArrayList<>());
            if (view instanceof RecyclableViewGroup) {
                ((RecyclableViewGroup) view).recycle();
                i3 = 4;
            } else {
                i3 = 60;
            }
            if (arrayList.size() < i3) {
                arrayList.add(view);
            }
        }
    }
}

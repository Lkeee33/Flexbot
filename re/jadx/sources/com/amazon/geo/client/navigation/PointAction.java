package com.amazon.geo.client.navigation;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PointAction {
    final ArrayList<Action> mActions;
    final int mPointIndex;

    public PointAction(ArrayList<Action> arrayList, int i2) {
        this.mActions = arrayList;
        this.mPointIndex = i2;
    }

    public ArrayList<Action> getActions() {
        return this.mActions;
    }

    public int getPointIndex() {
        return this.mPointIndex;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PointAction{mActions=");
        sb.append(this.mActions);
        sb.append(",mPointIndex=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.mPointIndex, sb);
    }
}

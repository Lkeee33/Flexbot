package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AddUtteranceEnhancement {
    final UtteranceClassification mClassification;
    final boolean mIsAlert;
    final long mPointIndex;
    final String mText;
    final ArrayList<UtteranceType> mUtteranceTypes;

    public AddUtteranceEnhancement(long j2, String str, UtteranceClassification utteranceClassification, ArrayList<UtteranceType> arrayList, boolean z2) {
        this.mPointIndex = j2;
        this.mText = str;
        this.mClassification = utteranceClassification;
        this.mUtteranceTypes = arrayList;
        this.mIsAlert = z2;
    }

    public UtteranceClassification getClassification() {
        return this.mClassification;
    }

    public boolean getIsAlert() {
        return this.mIsAlert;
    }

    public long getPointIndex() {
        return this.mPointIndex;
    }

    public String getText() {
        return this.mText;
    }

    public ArrayList<UtteranceType> getUtteranceTypes() {
        return this.mUtteranceTypes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AddUtteranceEnhancement{mPointIndex=");
        sb.append(this.mPointIndex);
        sb.append(",mText=");
        sb.append(this.mText);
        sb.append(",mClassification=");
        sb.append(this.mClassification);
        sb.append(",mUtteranceTypes=");
        sb.append(this.mUtteranceTypes);
        sb.append(",mIsAlert=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsAlert, VectorFormat.DEFAULT_SUFFIX);
    }
}

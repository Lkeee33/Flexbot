package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class EditUtteranceEnhancement {
    final UtteranceClassification mClassification;
    final boolean mIsAlert;
    final String mOldText;
    final long mPointIndex;
    final String mReplaceText;
    final ArrayList<UtteranceType> mUtteranceTypes;

    public EditUtteranceEnhancement(long j2, String str, String str2, UtteranceClassification utteranceClassification, ArrayList<UtteranceType> arrayList, boolean z2) {
        this.mPointIndex = j2;
        this.mOldText = str;
        this.mReplaceText = str2;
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

    public String getOldText() {
        return this.mOldText;
    }

    public long getPointIndex() {
        return this.mPointIndex;
    }

    public String getReplaceText() {
        return this.mReplaceText;
    }

    public ArrayList<UtteranceType> getUtteranceTypes() {
        return this.mUtteranceTypes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EditUtteranceEnhancement{mPointIndex=");
        sb.append(this.mPointIndex);
        sb.append(",mOldText=");
        sb.append(this.mOldText);
        sb.append(",mReplaceText=");
        sb.append(this.mReplaceText);
        sb.append(",mClassification=");
        sb.append(this.mClassification);
        sb.append(",mUtteranceTypes=");
        sb.append(this.mUtteranceTypes);
        sb.append(",mIsAlert=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsAlert, VectorFormat.DEFAULT_SUFFIX);
    }
}

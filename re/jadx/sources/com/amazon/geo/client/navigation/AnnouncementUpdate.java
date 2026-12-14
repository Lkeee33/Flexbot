package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class AnnouncementUpdate {
    final String mAnnouncementText;
    final UtteranceClassification mClassification;
    final boolean mIsAlert;
    final Maneuver mManeuver;
    final ECSafetyCue mSafetyCue;
    final String mUtteranceId;
    final ArrayList<UtteranceType> mUtteranceTypes;

    public AnnouncementUpdate(String str, String str2, UtteranceClassification utteranceClassification, Maneuver maneuver, ECSafetyCue eCSafetyCue, ArrayList<UtteranceType> arrayList, boolean z2) {
        this.mUtteranceId = str;
        this.mAnnouncementText = str2;
        this.mClassification = utteranceClassification;
        this.mManeuver = maneuver;
        this.mSafetyCue = eCSafetyCue;
        this.mUtteranceTypes = arrayList;
        this.mIsAlert = z2;
    }

    public String getAnnouncementText() {
        return this.mAnnouncementText;
    }

    public UtteranceClassification getClassification() {
        return this.mClassification;
    }

    public boolean getIsAlert() {
        return this.mIsAlert;
    }

    public Maneuver getManeuver() {
        return this.mManeuver;
    }

    public ECSafetyCue getSafetyCue() {
        return this.mSafetyCue;
    }

    public String getUtteranceId() {
        return this.mUtteranceId;
    }

    public ArrayList<UtteranceType> getUtteranceTypes() {
        return this.mUtteranceTypes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AnnouncementUpdate{mUtteranceId=");
        sb.append(this.mUtteranceId);
        sb.append(",mAnnouncementText=");
        sb.append(this.mAnnouncementText);
        sb.append(",mClassification=");
        sb.append(this.mClassification);
        sb.append(",mManeuver=");
        sb.append(this.mManeuver);
        sb.append(",mSafetyCue=");
        sb.append(this.mSafetyCue);
        sb.append(",mUtteranceTypes=");
        sb.append(this.mUtteranceTypes);
        sb.append(",mIsAlert=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsAlert, VectorFormat.DEFAULT_SUFFIX);
    }
}

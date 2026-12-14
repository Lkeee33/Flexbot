package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Action {
    final UtteranceClassification mClassification;
    final int mConfigIdx;
    final double mDistance;
    final String mDynamicSpeedLimits;
    final String mInstructionText;
    final boolean mIsAlert;
    final ArrayList<LaneInfo> mLanes;
    final int mManeuverIndex;
    final Long mMaxSpeedKph;
    final Long mMaxSpeedMph;
    final Long mMaxSpeedMps;
    final NavStreetNames mNames;
    final RouteActionRange mRange;
    final ArrayList<String> mRoadNames;
    final SafetyCueClassification mSafetyCueClassification;
    final SafetyCueSubType mSafetyCueSubType;
    final SafetyCueType mSafetyCueType;
    final long mSegmentId;
    final Long mSegmentTransitClass;
    final Double mThreshold;
    final double mTimeNoTraffic;
    final double mTimeTraffic;
    final RouteActionType mType;
    final String mUtteranceText;
    final ArrayList<UtteranceType> mUtteranceTypes;

    public Action(RouteActionType routeActionType, int i2, double d2, String str, ArrayList<LaneInfo> arrayList, int i3, NavStreetNames navStreetNames, ArrayList<String> arrayList2, SafetyCueClassification safetyCueClassification, SafetyCueType safetyCueType, SafetyCueSubType safetyCueSubType, long j2, Double d3, double d4, double d5, Long l2, Long l3, Long l4, Long l5, String str2, RouteActionRange routeActionRange, String str3, UtteranceClassification utteranceClassification, ArrayList<UtteranceType> arrayList3, boolean z2) {
        this.mType = routeActionType;
        this.mConfigIdx = i2;
        this.mDistance = d2;
        this.mInstructionText = str;
        this.mLanes = arrayList;
        this.mManeuverIndex = i3;
        this.mNames = navStreetNames;
        this.mRoadNames = arrayList2;
        this.mSafetyCueClassification = safetyCueClassification;
        this.mSafetyCueType = safetyCueType;
        this.mSafetyCueSubType = safetyCueSubType;
        this.mSegmentId = j2;
        this.mThreshold = d3;
        this.mTimeNoTraffic = d4;
        this.mTimeTraffic = d5;
        this.mMaxSpeedKph = l2;
        this.mMaxSpeedMph = l3;
        this.mMaxSpeedMps = l4;
        this.mSegmentTransitClass = l5;
        this.mDynamicSpeedLimits = str2;
        this.mRange = routeActionRange;
        this.mUtteranceText = str3;
        this.mClassification = utteranceClassification;
        this.mUtteranceTypes = arrayList3;
        this.mIsAlert = z2;
    }

    public UtteranceClassification getClassification() {
        return this.mClassification;
    }

    public int getConfigIdx() {
        return this.mConfigIdx;
    }

    public double getDistance() {
        return this.mDistance;
    }

    public String getDynamicSpeedLimits() {
        return this.mDynamicSpeedLimits;
    }

    public String getInstructionText() {
        return this.mInstructionText;
    }

    public boolean getIsAlert() {
        return this.mIsAlert;
    }

    public ArrayList<LaneInfo> getLanes() {
        return this.mLanes;
    }

    public int getManeuverIndex() {
        return this.mManeuverIndex;
    }

    public Long getMaxSpeedKph() {
        return this.mMaxSpeedKph;
    }

    public Long getMaxSpeedMph() {
        return this.mMaxSpeedMph;
    }

    public Long getMaxSpeedMps() {
        return this.mMaxSpeedMps;
    }

    public NavStreetNames getNames() {
        return this.mNames;
    }

    public RouteActionRange getRange() {
        return this.mRange;
    }

    public ArrayList<String> getRoadNames() {
        return this.mRoadNames;
    }

    public SafetyCueClassification getSafetyCueClassification() {
        return this.mSafetyCueClassification;
    }

    public SafetyCueSubType getSafetyCueSubType() {
        return this.mSafetyCueSubType;
    }

    public SafetyCueType getSafetyCueType() {
        return this.mSafetyCueType;
    }

    public long getSegmentId() {
        return this.mSegmentId;
    }

    public Long getSegmentTransitClass() {
        return this.mSegmentTransitClass;
    }

    public Double getThreshold() {
        return this.mThreshold;
    }

    public double getTimeNoTraffic() {
        return this.mTimeNoTraffic;
    }

    public double getTimeTraffic() {
        return this.mTimeTraffic;
    }

    public RouteActionType getType() {
        return this.mType;
    }

    public String getUtteranceText() {
        return this.mUtteranceText;
    }

    public ArrayList<UtteranceType> getUtteranceTypes() {
        return this.mUtteranceTypes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Action{mType=");
        sb.append(this.mType);
        sb.append(",mConfigIdx=");
        sb.append(this.mConfigIdx);
        sb.append(",mDistance=");
        sb.append(this.mDistance);
        sb.append(",mInstructionText=");
        sb.append(this.mInstructionText);
        sb.append(",mLanes=");
        sb.append(this.mLanes);
        sb.append(",mManeuverIndex=");
        sb.append(this.mManeuverIndex);
        sb.append(",mNames=");
        sb.append(this.mNames);
        sb.append(",mRoadNames=");
        sb.append(this.mRoadNames);
        sb.append(",mSafetyCueClassification=");
        sb.append(this.mSafetyCueClassification);
        sb.append(",mSafetyCueType=");
        sb.append(this.mSafetyCueType);
        sb.append(",mSafetyCueSubType=");
        sb.append(this.mSafetyCueSubType);
        sb.append(",mSegmentId=");
        sb.append(this.mSegmentId);
        sb.append(",mThreshold=");
        sb.append(this.mThreshold);
        sb.append(",mTimeNoTraffic=");
        sb.append(this.mTimeNoTraffic);
        sb.append(",mTimeTraffic=");
        sb.append(this.mTimeTraffic);
        sb.append(",mMaxSpeedKph=");
        sb.append(this.mMaxSpeedKph);
        sb.append(",mMaxSpeedMph=");
        sb.append(this.mMaxSpeedMph);
        sb.append(",mMaxSpeedMps=");
        sb.append(this.mMaxSpeedMps);
        sb.append(",mSegmentTransitClass=");
        sb.append(this.mSegmentTransitClass);
        sb.append(",mDynamicSpeedLimits=");
        sb.append(this.mDynamicSpeedLimits);
        sb.append(",mRange=");
        sb.append(this.mRange);
        sb.append(",mUtteranceText=");
        sb.append(this.mUtteranceText);
        sb.append(",mClassification=");
        sb.append(this.mClassification);
        sb.append(",mUtteranceTypes=");
        sb.append(this.mUtteranceTypes);
        sb.append(",mIsAlert=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsAlert, VectorFormat.DEFAULT_SUFFIX);
    }
}

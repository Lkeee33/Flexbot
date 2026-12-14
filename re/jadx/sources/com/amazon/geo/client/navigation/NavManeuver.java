package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavManeuver {
    final ArrayList<Integer> mAlternates;
    final ArrayList<String> mDestinations;
    final ManeuverDir mDirection;
    final double mDistanceFromLastMan;
    final String mExitName;
    final String mExitNameText;
    final ArrayList<String> mFromNames;
    final ArrayList<String> mFromRoutes;
    final long mFromSegmentId;
    final ManeuverGrade mGrade;
    final String mInstructionText;
    final ArrayList<LaneInfo> mLanes;
    final ManeuverLead mLead;
    final ManeuverType mManeuver;
    final ManeuverClass mManeuverType;
    final StreetNameChange mNameChange;
    final ArrayList<Double> mPoint;
    final NavManeuverPriority mPriority;
    final int mRoadClassFrom;
    final int mRoadClassTo;
    final String mRoadTowardsDestinationText;
    final ArrayList<String> mRoadsTowardsDestination;
    final int mRoundaboutExitNumber;
    final double mSafeHeadsUpDistance;
    final int mShapeEndIdx;
    final int mShapeStartIdx;
    final boolean mStackAdvise;
    final int mSubsequentStackedManCount;
    final double mTimeSinceLastMan;
    final double mTimeSinceLastManNoTraffic;
    final ArrayList<String> mToNames;
    final ArrayList<String> mToRoutes;
    final long mToSegmentId;
    final ArrayList<String> mToShortNames;
    final double mTurnAngle;

    public NavManeuver(ArrayList<Integer> arrayList, ArrayList<String> arrayList2, ManeuverDir maneuverDir, double d2, String str, ArrayList<String> arrayList3, ArrayList<String> arrayList4, long j2, int i2, ManeuverGrade maneuverGrade, String str2, ManeuverLead maneuverLead, ManeuverType maneuverType, ManeuverClass maneuverClass, StreetNameChange streetNameChange, ArrayList<Double> arrayList5, NavManeuverPriority navManeuverPriority, int i3, int i4, int i5, double d3, boolean z2, int i6, double d4, double d5, ArrayList<String> arrayList6, ArrayList<String> arrayList7, ArrayList<String> arrayList8, long j3, int i7, double d6, ArrayList<String> arrayList9, String str3, String str4, ArrayList<LaneInfo> arrayList10) {
        this.mAlternates = arrayList;
        this.mDestinations = arrayList2;
        this.mDirection = maneuverDir;
        this.mDistanceFromLastMan = d2;
        this.mExitName = str;
        this.mFromNames = arrayList3;
        this.mFromRoutes = arrayList4;
        this.mFromSegmentId = j2;
        this.mShapeStartIdx = i2;
        this.mGrade = maneuverGrade;
        this.mInstructionText = str2;
        this.mLead = maneuverLead;
        this.mManeuver = maneuverType;
        this.mManeuverType = maneuverClass;
        this.mNameChange = streetNameChange;
        this.mPoint = arrayList5;
        this.mPriority = navManeuverPriority;
        this.mRoadClassFrom = i3;
        this.mRoadClassTo = i4;
        this.mRoundaboutExitNumber = i5;
        this.mSafeHeadsUpDistance = d3;
        this.mStackAdvise = z2;
        this.mSubsequentStackedManCount = i6;
        this.mTimeSinceLastMan = d4;
        this.mTimeSinceLastManNoTraffic = d5;
        this.mToNames = arrayList6;
        this.mToShortNames = arrayList7;
        this.mToRoutes = arrayList8;
        this.mToSegmentId = j3;
        this.mShapeEndIdx = i7;
        this.mTurnAngle = d6;
        this.mRoadsTowardsDestination = arrayList9;
        this.mRoadTowardsDestinationText = str3;
        this.mExitNameText = str4;
        this.mLanes = arrayList10;
    }

    public ArrayList<Integer> getAlternates() {
        return this.mAlternates;
    }

    public ArrayList<String> getDestinations() {
        return this.mDestinations;
    }

    public ManeuverDir getDirection() {
        return this.mDirection;
    }

    public double getDistanceFromLastMan() {
        return this.mDistanceFromLastMan;
    }

    public String getExitName() {
        return this.mExitName;
    }

    public String getExitNameText() {
        return this.mExitNameText;
    }

    public ArrayList<String> getFromNames() {
        return this.mFromNames;
    }

    public ArrayList<String> getFromRoutes() {
        return this.mFromRoutes;
    }

    public long getFromSegmentId() {
        return this.mFromSegmentId;
    }

    public ManeuverGrade getGrade() {
        return this.mGrade;
    }

    public String getInstructionText() {
        return this.mInstructionText;
    }

    public ArrayList<LaneInfo> getLanes() {
        return this.mLanes;
    }

    public ManeuverLead getLead() {
        return this.mLead;
    }

    public ManeuverType getManeuver() {
        return this.mManeuver;
    }

    public ManeuverClass getManeuverType() {
        return this.mManeuverType;
    }

    public StreetNameChange getNameChange() {
        return this.mNameChange;
    }

    public ArrayList<Double> getPoint() {
        return this.mPoint;
    }

    public NavManeuverPriority getPriority() {
        return this.mPriority;
    }

    public int getRoadClassFrom() {
        return this.mRoadClassFrom;
    }

    public int getRoadClassTo() {
        return this.mRoadClassTo;
    }

    public String getRoadTowardsDestinationText() {
        return this.mRoadTowardsDestinationText;
    }

    public ArrayList<String> getRoadsTowardsDestination() {
        return this.mRoadsTowardsDestination;
    }

    public int getRoundaboutExitNumber() {
        return this.mRoundaboutExitNumber;
    }

    public double getSafeHeadsUpDistance() {
        return this.mSafeHeadsUpDistance;
    }

    public int getShapeEndIdx() {
        return this.mShapeEndIdx;
    }

    public int getShapeStartIdx() {
        return this.mShapeStartIdx;
    }

    public boolean getStackAdvise() {
        return this.mStackAdvise;
    }

    public int getSubsequentStackedManCount() {
        return this.mSubsequentStackedManCount;
    }

    public double getTimeSinceLastMan() {
        return this.mTimeSinceLastMan;
    }

    public double getTimeSinceLastManNoTraffic() {
        return this.mTimeSinceLastManNoTraffic;
    }

    public ArrayList<String> getToNames() {
        return this.mToNames;
    }

    public ArrayList<String> getToRoutes() {
        return this.mToRoutes;
    }

    public long getToSegmentId() {
        return this.mToSegmentId;
    }

    public ArrayList<String> getToShortNames() {
        return this.mToShortNames;
    }

    public double getTurnAngle() {
        return this.mTurnAngle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavManeuver{mAlternates=");
        sb.append(this.mAlternates);
        sb.append(",mDestinations=");
        sb.append(this.mDestinations);
        sb.append(",mDirection=");
        sb.append(this.mDirection);
        sb.append(",mDistanceFromLastMan=");
        sb.append(this.mDistanceFromLastMan);
        sb.append(",mExitName=");
        sb.append(this.mExitName);
        sb.append(",mFromNames=");
        sb.append(this.mFromNames);
        sb.append(",mFromRoutes=");
        sb.append(this.mFromRoutes);
        sb.append(",mFromSegmentId=");
        sb.append(this.mFromSegmentId);
        sb.append(",mShapeStartIdx=");
        sb.append(this.mShapeStartIdx);
        sb.append(",mGrade=");
        sb.append(this.mGrade);
        sb.append(",mInstructionText=");
        sb.append(this.mInstructionText);
        sb.append(",mLead=");
        sb.append(this.mLead);
        sb.append(",mManeuver=");
        sb.append(this.mManeuver);
        sb.append(",mManeuverType=");
        sb.append(this.mManeuverType);
        sb.append(",mNameChange=");
        sb.append(this.mNameChange);
        sb.append(",mPoint=");
        sb.append(this.mPoint);
        sb.append(",mPriority=");
        sb.append(this.mPriority);
        sb.append(",mRoadClassFrom=");
        sb.append(this.mRoadClassFrom);
        sb.append(",mRoadClassTo=");
        sb.append(this.mRoadClassTo);
        sb.append(",mRoundaboutExitNumber=");
        sb.append(this.mRoundaboutExitNumber);
        sb.append(",mSafeHeadsUpDistance=");
        sb.append(this.mSafeHeadsUpDistance);
        sb.append(",mStackAdvise=");
        sb.append(this.mStackAdvise);
        sb.append(",mSubsequentStackedManCount=");
        sb.append(this.mSubsequentStackedManCount);
        sb.append(",mTimeSinceLastMan=");
        sb.append(this.mTimeSinceLastMan);
        sb.append(",mTimeSinceLastManNoTraffic=");
        sb.append(this.mTimeSinceLastManNoTraffic);
        sb.append(",mToNames=");
        sb.append(this.mToNames);
        sb.append(",mToShortNames=");
        sb.append(this.mToShortNames);
        sb.append(",mToRoutes=");
        sb.append(this.mToRoutes);
        sb.append(",mToSegmentId=");
        sb.append(this.mToSegmentId);
        sb.append(",mShapeEndIdx=");
        sb.append(this.mShapeEndIdx);
        sb.append(",mTurnAngle=");
        sb.append(this.mTurnAngle);
        sb.append(",mRoadsTowardsDestination=");
        sb.append(this.mRoadsTowardsDestination);
        sb.append(",mRoadTowardsDestinationText=");
        sb.append(this.mRoadTowardsDestinationText);
        sb.append(",mExitNameText=");
        sb.append(this.mExitNameText);
        sb.append(",mLanes=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mLanes, VectorFormat.DEFAULT_SUFFIX);
    }
}

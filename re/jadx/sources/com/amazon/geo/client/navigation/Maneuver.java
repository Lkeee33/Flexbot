package com.amazon.geo.client.navigation;

import a.c$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Maneuver {
    final Road mCurrentRoad;
    final ArrayList<String> mDestinations;
    final ECManeuverDir mDirection;
    final double mDistance;
    final String mExitName;
    final String mExitNameText;
    final ArrayList<String> mFromNames;
    final ArrayList<String> mFromRoutes;
    final long mFromSegmentIdx;
    final String mInstruction;
    final ArrayList<LaneDetails> mLanes;
    final ECManeuverLead mLead;
    final ManeuverType mManeuver;
    final Road mNextRoad;
    final Coordinate mPoint;
    final String mRoadTowardsDestinationText;
    final ArrayList<String> mRoadsTowardsDestination;
    final long mRoundaboutExitNumber;
    final ArrayList<Segment> mSegments;
    final boolean mStackAdvise;
    final ArrayList<String> mToNames;
    final ArrayList<String> mToRoutes;
    final long mToSegmentIdx;
    final ArrayList<String> mToShortNames;
    final double mTurnAngle;

    public Maneuver(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, ArrayList<String> arrayList5, ArrayList<String> arrayList6, boolean z2, String str, long j2, long j3, long j4, ManeuverType maneuverType, Coordinate coordinate, double d2, Road road, Road road2, String str2, ArrayList<Segment> arrayList7, ECManeuverLead eCManeuverLead, ECManeuverDir eCManeuverDir, double d3, ArrayList<String> arrayList8, String str3, String str4, ArrayList<LaneDetails> arrayList9) {
        this.mFromNames = arrayList;
        this.mFromRoutes = arrayList2;
        this.mToNames = arrayList3;
        this.mToShortNames = arrayList4;
        this.mToRoutes = arrayList5;
        this.mDestinations = arrayList6;
        this.mStackAdvise = z2;
        this.mExitName = str;
        this.mRoundaboutExitNumber = j2;
        this.mFromSegmentIdx = j3;
        this.mToSegmentIdx = j4;
        this.mManeuver = maneuverType;
        this.mPoint = coordinate;
        this.mDistance = d2;
        this.mCurrentRoad = road;
        this.mNextRoad = road2;
        this.mInstruction = str2;
        this.mSegments = arrayList7;
        this.mLead = eCManeuverLead;
        this.mDirection = eCManeuverDir;
        this.mTurnAngle = d3;
        this.mRoadsTowardsDestination = arrayList8;
        this.mRoadTowardsDestinationText = str3;
        this.mExitNameText = str4;
        this.mLanes = arrayList9;
    }

    public boolean equals(Object obj) {
        String str;
        ArrayList<String> arrayList;
        String str2;
        String str3;
        if (!(obj instanceof Maneuver)) {
            return false;
        }
        Maneuver maneuver = (Maneuver) obj;
        if (this.mFromNames.equals(maneuver.mFromNames) && this.mFromRoutes.equals(maneuver.mFromRoutes) && this.mToNames.equals(maneuver.mToNames) && this.mToShortNames.equals(maneuver.mToShortNames) && this.mToRoutes.equals(maneuver.mToRoutes) && this.mDestinations.equals(maneuver.mDestinations) && this.mStackAdvise == maneuver.mStackAdvise && this.mExitName.equals(maneuver.mExitName) && this.mRoundaboutExitNumber == maneuver.mRoundaboutExitNumber && this.mFromSegmentIdx == maneuver.mFromSegmentIdx && this.mToSegmentIdx == maneuver.mToSegmentIdx && this.mManeuver == maneuver.mManeuver && this.mPoint.equals(maneuver.mPoint) && this.mDistance == maneuver.mDistance && this.mCurrentRoad.equals(maneuver.mCurrentRoad) && this.mNextRoad.equals(maneuver.mNextRoad) && ((((str = this.mInstruction) == null && maneuver.mInstruction == null) || (str != null && str.equals(maneuver.mInstruction))) && this.mSegments.equals(maneuver.mSegments) && this.mLead == maneuver.mLead && this.mDirection == maneuver.mDirection && this.mTurnAngle == maneuver.mTurnAngle && ((((arrayList = this.mRoadsTowardsDestination) == null && maneuver.mRoadsTowardsDestination == null) || (arrayList != null && arrayList.equals(maneuver.mRoadsTowardsDestination))) && ((((str2 = this.mRoadTowardsDestinationText) == null && maneuver.mRoadTowardsDestinationText == null) || (str2 != null && str2.equals(maneuver.mRoadTowardsDestinationText))) && (((str3 = this.mExitNameText) == null && maneuver.mExitNameText == null) || (str3 != null && str3.equals(maneuver.mExitNameText))))))) {
            ArrayList<LaneDetails> arrayList2 = this.mLanes;
            if (arrayList2 == null && maneuver.mLanes == null) {
                return true;
            }
            if (arrayList2 != null && arrayList2.equals(maneuver.mLanes)) {
                return true;
            }
        }
        return false;
    }

    public Road getCurrentRoad() {
        return this.mCurrentRoad;
    }

    public ArrayList<String> getDestinations() {
        return this.mDestinations;
    }

    public ECManeuverDir getDirection() {
        return this.mDirection;
    }

    public double getDistance() {
        return this.mDistance;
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

    public long getFromSegmentIdx() {
        return this.mFromSegmentIdx;
    }

    public String getInstruction() {
        return this.mInstruction;
    }

    public ArrayList<LaneDetails> getLanes() {
        return this.mLanes;
    }

    public ECManeuverLead getLead() {
        return this.mLead;
    }

    public ManeuverType getManeuver() {
        return this.mManeuver;
    }

    public Road getNextRoad() {
        return this.mNextRoad;
    }

    public Coordinate getPoint() {
        return this.mPoint;
    }

    public String getRoadTowardsDestinationText() {
        return this.mRoadTowardsDestinationText;
    }

    public ArrayList<String> getRoadsTowardsDestination() {
        return this.mRoadsTowardsDestination;
    }

    public long getRoundaboutExitNumber() {
        return this.mRoundaboutExitNumber;
    }

    public ArrayList<Segment> getSegments() {
        return this.mSegments;
    }

    public boolean getStackAdvise() {
        return this.mStackAdvise;
    }

    public ArrayList<String> getToNames() {
        return this.mToNames;
    }

    public ArrayList<String> getToRoutes() {
        return this.mToRoutes;
    }

    public long getToSegmentIdx() {
        return this.mToSegmentIdx;
    }

    public ArrayList<String> getToShortNames() {
        return this.mToShortNames;
    }

    public double getTurnAngle() {
        return this.mTurnAngle;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((DescriptorProtos$$ExternalSyntheticOutline0.m(this.mDestinations, DescriptorProtos$$ExternalSyntheticOutline0.m(this.mToRoutes, DescriptorProtos$$ExternalSyntheticOutline0.m(this.mToShortNames, DescriptorProtos$$ExternalSyntheticOutline0.m(this.mToNames, DescriptorProtos$$ExternalSyntheticOutline0.m(this.mFromRoutes, DescriptorProtos$$ExternalSyntheticOutline0.m(this.mFromNames, ErrorCode.SYNC_EES, 31), 31), 31), 31), 31), 31) + (this.mStackAdvise ? 1 : 0)) * 31, 31, this.mExitName);
        long j2 = this.mRoundaboutExitNumber;
        int i2 = (iM + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.mFromSegmentIdx;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.mToSegmentIdx;
        int iHashCode = (this.mNextRoad.hashCode() + ((this.mCurrentRoad.hashCode() + ((((this.mPoint.hashCode() + ((this.mManeuver.hashCode() + ((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31)) * 31)) * 31) + ((int) (Double.doubleToLongBits(this.mDistance) ^ (Double.doubleToLongBits(this.mDistance) >>> 32)))) * 31)) * 31)) * 31;
        String str = this.mInstruction;
        int iHashCode2 = (((this.mDirection.hashCode() + ((this.mLead.hashCode() + DescriptorProtos$$ExternalSyntheticOutline0.m(this.mSegments, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31)) * 31) + ((int) (Double.doubleToLongBits(this.mTurnAngle) ^ (Double.doubleToLongBits(this.mTurnAngle) >>> 32)))) * 31;
        ArrayList<String> arrayList = this.mRoadsTowardsDestination;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.mRoadTowardsDestinationText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mExitNameText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<LaneDetails> arrayList2 = this.mLanes;
        return iHashCode5 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Maneuver{mFromNames=");
        sb.append(this.mFromNames);
        sb.append(",mFromRoutes=");
        sb.append(this.mFromRoutes);
        sb.append(",mToNames=");
        sb.append(this.mToNames);
        sb.append(",mToShortNames=");
        sb.append(this.mToShortNames);
        sb.append(",mToRoutes=");
        sb.append(this.mToRoutes);
        sb.append(",mDestinations=");
        sb.append(this.mDestinations);
        sb.append(",mStackAdvise=");
        sb.append(this.mStackAdvise);
        sb.append(",mExitName=");
        sb.append(this.mExitName);
        sb.append(",mRoundaboutExitNumber=");
        sb.append(this.mRoundaboutExitNumber);
        sb.append(",mFromSegmentIdx=");
        sb.append(this.mFromSegmentIdx);
        sb.append(",mToSegmentIdx=");
        sb.append(this.mToSegmentIdx);
        sb.append(",mManeuver=");
        sb.append(this.mManeuver);
        sb.append(",mPoint=");
        sb.append(this.mPoint);
        sb.append(",mDistance=");
        sb.append(this.mDistance);
        sb.append(",mCurrentRoad=");
        sb.append(this.mCurrentRoad);
        sb.append(",mNextRoad=");
        sb.append(this.mNextRoad);
        sb.append(",mInstruction=");
        sb.append(this.mInstruction);
        sb.append(",mSegments=");
        sb.append(this.mSegments);
        sb.append(",mLead=");
        sb.append(this.mLead);
        sb.append(",mDirection=");
        sb.append(this.mDirection);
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

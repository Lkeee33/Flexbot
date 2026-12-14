package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class UtteranceLifecycleMetric {
    final String mAnnouncementLevel;
    final Coordinate mCueLatLng;
    final Coordinate mDispatchLatLng;
    final long mDispatchTimestampMs;
    final double mDistanceToCueInMeters;
    final Integer mErrorCode;
    final Coordinate mExpectedLatLng;
    final Boolean mIsAppBackground;
    final boolean mIsStackedUtterance;
    final boolean mIsUtteranceDelayed;
    final String mLocale;
    final String mManeuverType;
    final Long mPlaybackEndTimestampMs;
    final Long mPlaybackStartTimestampMs;
    final Long mPreviousUtteranceEndTimestampMs;
    final Long mRoadClass;
    final RoutingState mRoutingState;
    final String mSafetyCueType;
    final ArrayList<String> mStackedCueTypes;
    final String mTtsEngine;
    final String mUtteranceClassification;
    final String mUtteranceId;
    final String mUtteranceStatus;
    final String mUtteranceText;

    public UtteranceLifecycleMetric(String str, String str2, String str3, String str4, Integer num, long j2, Long l2, Long l3, Long l4, Coordinate coordinate, Coordinate coordinate2, boolean z2, String str5, double d2, Coordinate coordinate3, String str6, boolean z3, ArrayList<String> arrayList, String str7, Boolean bool, Long l5, String str8, String str9, RoutingState routingState) {
        this.mUtteranceId = str;
        this.mUtteranceText = str2;
        this.mUtteranceClassification = str3;
        this.mUtteranceStatus = str4;
        this.mErrorCode = num;
        this.mDispatchTimestampMs = j2;
        this.mPlaybackStartTimestampMs = l2;
        this.mPlaybackEndTimestampMs = l3;
        this.mPreviousUtteranceEndTimestampMs = l4;
        this.mDispatchLatLng = coordinate;
        this.mExpectedLatLng = coordinate2;
        this.mIsUtteranceDelayed = z2;
        this.mManeuverType = str5;
        this.mDistanceToCueInMeters = d2;
        this.mCueLatLng = coordinate3;
        this.mSafetyCueType = str6;
        this.mIsStackedUtterance = z3;
        this.mStackedCueTypes = arrayList;
        this.mAnnouncementLevel = str7;
        this.mIsAppBackground = bool;
        this.mRoadClass = l5;
        this.mLocale = str8;
        this.mTtsEngine = str9;
        this.mRoutingState = routingState;
    }

    public String getAnnouncementLevel() {
        return this.mAnnouncementLevel;
    }

    public Coordinate getCueLatLng() {
        return this.mCueLatLng;
    }

    public Coordinate getDispatchLatLng() {
        return this.mDispatchLatLng;
    }

    public long getDispatchTimestampMs() {
        return this.mDispatchTimestampMs;
    }

    public double getDistanceToCueInMeters() {
        return this.mDistanceToCueInMeters;
    }

    public Integer getErrorCode() {
        return this.mErrorCode;
    }

    public Coordinate getExpectedLatLng() {
        return this.mExpectedLatLng;
    }

    public Boolean getIsAppBackground() {
        return this.mIsAppBackground;
    }

    public boolean getIsStackedUtterance() {
        return this.mIsStackedUtterance;
    }

    public boolean getIsUtteranceDelayed() {
        return this.mIsUtteranceDelayed;
    }

    public String getLocale() {
        return this.mLocale;
    }

    public String getManeuverType() {
        return this.mManeuverType;
    }

    public Long getPlaybackEndTimestampMs() {
        return this.mPlaybackEndTimestampMs;
    }

    public Long getPlaybackStartTimestampMs() {
        return this.mPlaybackStartTimestampMs;
    }

    public Long getPreviousUtteranceEndTimestampMs() {
        return this.mPreviousUtteranceEndTimestampMs;
    }

    public Long getRoadClass() {
        return this.mRoadClass;
    }

    public RoutingState getRoutingState() {
        return this.mRoutingState;
    }

    public String getSafetyCueType() {
        return this.mSafetyCueType;
    }

    public ArrayList<String> getStackedCueTypes() {
        return this.mStackedCueTypes;
    }

    public String getTtsEngine() {
        return this.mTtsEngine;
    }

    public String getUtteranceClassification() {
        return this.mUtteranceClassification;
    }

    public String getUtteranceId() {
        return this.mUtteranceId;
    }

    public String getUtteranceStatus() {
        return this.mUtteranceStatus;
    }

    public String getUtteranceText() {
        return this.mUtteranceText;
    }

    public String toString() {
        return "UtteranceLifecycleMetric{mUtteranceId=" + this.mUtteranceId + ",mUtteranceText=" + this.mUtteranceText + ",mUtteranceClassification=" + this.mUtteranceClassification + ",mUtteranceStatus=" + this.mUtteranceStatus + ",mErrorCode=" + this.mErrorCode + ",mDispatchTimestampMs=" + this.mDispatchTimestampMs + ",mPlaybackStartTimestampMs=" + this.mPlaybackStartTimestampMs + ",mPlaybackEndTimestampMs=" + this.mPlaybackEndTimestampMs + ",mPreviousUtteranceEndTimestampMs=" + this.mPreviousUtteranceEndTimestampMs + ",mDispatchLatLng=" + this.mDispatchLatLng + ",mExpectedLatLng=" + this.mExpectedLatLng + ",mIsUtteranceDelayed=" + this.mIsUtteranceDelayed + ",mManeuverType=" + this.mManeuverType + ",mDistanceToCueInMeters=" + this.mDistanceToCueInMeters + ",mCueLatLng=" + this.mCueLatLng + ",mSafetyCueType=" + this.mSafetyCueType + ",mIsStackedUtterance=" + this.mIsStackedUtterance + ",mStackedCueTypes=" + this.mStackedCueTypes + ",mAnnouncementLevel=" + this.mAnnouncementLevel + ",mIsAppBackground=" + this.mIsAppBackground + ",mRoadClass=" + this.mRoadClass + ",mLocale=" + this.mLocale + ",mTtsEngine=" + this.mTtsEngine + ",mRoutingState=" + this.mRoutingState + VectorFormat.DEFAULT_SUFFIX;
    }
}

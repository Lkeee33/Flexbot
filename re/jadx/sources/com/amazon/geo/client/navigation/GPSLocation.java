package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GPSLocation {
    final float mAltitude;
    final Float mCourse;
    final Float mCourseAccuracy;
    final float mHorizontalAccuracy;
    final Boolean mIsMocked;
    final double mLatitude;
    final double mLongitude;
    final String mProvider;
    final Float mSpeed;
    final Float mSpeedAccuracy;
    final Date mTimestamp;
    final float mVerticalAccuracy;

    public GPSLocation(double d2, double d3, float f2, Date date, float f3, float f4, Float f5, Float f6, Float f7, Float f8, Boolean bool, String str) {
        this.mLongitude = d2;
        this.mLatitude = d3;
        this.mAltitude = f2;
        this.mTimestamp = date;
        this.mHorizontalAccuracy = f3;
        this.mVerticalAccuracy = f4;
        this.mSpeed = f5;
        this.mSpeedAccuracy = f6;
        this.mCourse = f7;
        this.mCourseAccuracy = f8;
        this.mIsMocked = bool;
        this.mProvider = str;
    }

    public boolean equals(Object obj) {
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Boolean bool;
        if (!(obj instanceof GPSLocation)) {
            return false;
        }
        GPSLocation gPSLocation = (GPSLocation) obj;
        if (this.mLongitude == gPSLocation.mLongitude && this.mLatitude == gPSLocation.mLatitude && this.mAltitude == gPSLocation.mAltitude && this.mTimestamp.equals(gPSLocation.mTimestamp) && this.mHorizontalAccuracy == gPSLocation.mHorizontalAccuracy && this.mVerticalAccuracy == gPSLocation.mVerticalAccuracy && ((((f2 = this.mSpeed) == null && gPSLocation.mSpeed == null) || (f2 != null && f2.equals(gPSLocation.mSpeed))) && ((((f3 = this.mSpeedAccuracy) == null && gPSLocation.mSpeedAccuracy == null) || (f3 != null && f3.equals(gPSLocation.mSpeedAccuracy))) && ((((f4 = this.mCourse) == null && gPSLocation.mCourse == null) || (f4 != null && f4.equals(gPSLocation.mCourse))) && ((((f5 = this.mCourseAccuracy) == null && gPSLocation.mCourseAccuracy == null) || (f5 != null && f5.equals(gPSLocation.mCourseAccuracy))) && (((bool = this.mIsMocked) == null && gPSLocation.mIsMocked == null) || (bool != null && bool.equals(gPSLocation.mIsMocked)))))))) {
            String str = this.mProvider;
            if (str == null && gPSLocation.mProvider == null) {
                return true;
            }
            if (str != null && str.equals(gPSLocation.mProvider)) {
                return true;
            }
        }
        return false;
    }

    public float getAltitude() {
        return this.mAltitude;
    }

    public Float getCourse() {
        return this.mCourse;
    }

    public Float getCourseAccuracy() {
        return this.mCourseAccuracy;
    }

    public float getHorizontalAccuracy() {
        return this.mHorizontalAccuracy;
    }

    public Boolean getIsMocked() {
        return this.mIsMocked;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public String getProvider() {
        return this.mProvider;
    }

    public Float getSpeed() {
        return this.mSpeed;
    }

    public Float getSpeedAccuracy() {
        return this.mSpeedAccuracy;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public float getVerticalAccuracy() {
        return this.mVerticalAccuracy;
    }

    public int hashCode() {
        int iM = Format$$ExternalSyntheticOutline0.m(this.mVerticalAccuracy, Format$$ExternalSyntheticOutline0.m(this.mHorizontalAccuracy, (this.mTimestamp.hashCode() + Format$$ExternalSyntheticOutline0.m(this.mAltitude, (((ErrorCode.SYNC_EES + ((int) (Double.doubleToLongBits(this.mLongitude) ^ (Double.doubleToLongBits(this.mLongitude) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mLatitude) ^ (Double.doubleToLongBits(this.mLatitude) >>> 32)))) * 31, 31)) * 31, 31), 31);
        Float f2 = this.mSpeed;
        int iHashCode = (iM + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.mSpeedAccuracy;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.mCourse;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.mCourseAccuracy;
        int iHashCode4 = (iHashCode3 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Boolean bool = this.mIsMocked;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.mProvider;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GPSLocation{mLongitude=");
        sb.append(this.mLongitude);
        sb.append(",mLatitude=");
        sb.append(this.mLatitude);
        sb.append(",mAltitude=");
        sb.append(this.mAltitude);
        sb.append(",mTimestamp=");
        sb.append(this.mTimestamp);
        sb.append(",mHorizontalAccuracy=");
        sb.append(this.mHorizontalAccuracy);
        sb.append(",mVerticalAccuracy=");
        sb.append(this.mVerticalAccuracy);
        sb.append(",mSpeed=");
        sb.append(this.mSpeed);
        sb.append(",mSpeedAccuracy=");
        sb.append(this.mSpeedAccuracy);
        sb.append(",mCourse=");
        sb.append(this.mCourse);
        sb.append(",mCourseAccuracy=");
        sb.append(this.mCourseAccuracy);
        sb.append(",mIsMocked=");
        sb.append(this.mIsMocked);
        sb.append(",mProvider=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mProvider, VectorFormat.DEFAULT_SUFFIX);
    }
}

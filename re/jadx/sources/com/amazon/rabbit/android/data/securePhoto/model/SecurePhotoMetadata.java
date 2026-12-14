package com.amazon.rabbit.android.data.securePhoto.model;

import android.text.TextUtils;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class SecurePhotoMetadata {
    public final double accuracy;
    public final String addressId;
    public final String ageVerificationType;
    public final double altitude;
    public final double confidenceScore;
    public final String contentType;
    public final String countryCode;
    public final String dateOfBirth;
    public final String driverFeedback;
    public final String employeeId;
    public final String idNumber;
    public final String idType;
    public final String imageType;
    public final long inferenceTime;
    public final boolean instacheckEnabled;
    public final boolean isRoarImage;
    public final double latitude;
    public final String locationProvider;
    public final long locationTime;
    public final double longitude;
    public final String modelDecision;
    public final String modelVersion;
    public final String placeId;
    public final String programSubType;
    public final String programType;
    public final String reasonCode;
    public final String recipientName;
    public final double retakePhotoCount;
    public final double threshold;
    public final long timestamp;
    public final List<String> trIdsListAsString;
    public final Collection<String> trackingIds;

    public SecurePhotoMetadata(Collection<String> collection, String str, String str2, String str3, long j2, double d2, double d3, String str4, String str5, String str6, String str7, String str8, double d4, String str9, double d5, long j3, List<String> list, String str10, String str11, String str12, String str13) {
        this(collection, str, str2, str3, j2, d2, d3, str4, str5, str6, str7, str8, d4, str9, d5, j3, list, str10, str11, str12, str13, false, 0.0d, 0L, 0.0d, null, 0.0d, null, null);
    }

    public SecurePhotoMetadata(Collection<String> collection, String str, String str2, String str3, long j2, double d2, double d3, String str4, String str5, String str6, String str7, String str8, double d4, String str9, double d5, long j3, List<String> list, String str10, String str11, String str12, String str13, boolean z2, double d6, long j4, double d7, String str14, double d8, String str15) {
        this(collection, str, str2, str3, j2, d2, d3, str4, str5, str6, str7, str8, d4, str9, d5, j3, list, str10, str11, str12, str13, z2, d6, j4, d7, str14, d8, str15, null, null, null, false);
    }

    public SecurePhotoMetadata(Collection<String> collection, String str, String str2, String str3, long j2, double d2, double d3, String str4, String str5, String str6, String str7, String str8, double d4, String str9, double d5, long j3, List<String> list, String str10, String str11, String str12, String str13, boolean z2, double d6, long j4, double d7, String str14, double d8, String str15, String str16) {
        this(collection, str, str2, str3, j2, d2, d3, str4, str5, str6, str7, str8, d4, str9, d5, j3, list, str10, str11, str12, str13, z2, d6, j4, d7, str14, d8, str15, str16, null, null, false);
    }

    public SecurePhotoMetadata(Collection<String> collection, String str, String str2, String str3, long j2, double d2, double d3, String str4, String str5, String str6, String str7, String str8, double d4, String str9, double d5, long j3, List<String> list, String str10, String str11, String str12, String str13, boolean z2, double d6, long j4, double d7, String str14, double d8, String str15, String str16, String str17, String str18, boolean z3) {
        Preconditions.checkNotNull(collection);
        this.trackingIds = collection;
        Preconditions.checkArgument(!TextUtils.isEmpty(str), "contentType must be provided");
        this.contentType = str;
        Preconditions.checkArgument(!TextUtils.isEmpty(str2), "employeeId must be provided");
        this.employeeId = str2;
        Preconditions.checkArgument(!TextUtils.isEmpty(str3), "imageType must be provided");
        this.imageType = str3;
        Preconditions.checkNotNull(Long.valueOf(j2));
        this.timestamp = j2;
        Preconditions.checkNotNull(Double.valueOf(d2));
        this.latitude = d2;
        Preconditions.checkNotNull(Double.valueOf(d3));
        this.longitude = d3;
        this.dateOfBirth = str4 == null ? "" : str4;
        this.recipientName = str5 == null ? "" : str5;
        this.idNumber = str6 == null ? "" : str6;
        this.idType = str7 == null ? "" : str7;
        this.ageVerificationType = str8 == null ? "" : str8;
        Preconditions.checkNotNull(Double.valueOf(d4));
        this.altitude = d4;
        Preconditions.checkNotNull(str9);
        this.locationProvider = str9;
        Preconditions.checkNotNull(Double.valueOf(d5));
        this.accuracy = d5;
        Preconditions.checkNotNull(Long.valueOf(j3));
        this.locationTime = j3;
        Preconditions.checkNotNull(list);
        this.trIdsListAsString = list;
        this.reasonCode = str10 == null ? "" : str10;
        this.programType = str11 == null ? "" : str11;
        this.addressId = str12 == null ? "" : str12;
        this.placeId = str13 == null ? "" : str13;
        this.countryCode = str17 == null ? "" : str17;
        this.programSubType = str18 == null ? "" : str18;
        this.isRoarImage = z3;
        this.instacheckEnabled = z2;
        this.confidenceScore = d6;
        this.inferenceTime = j4;
        this.threshold = d7;
        this.modelDecision = str14 == null ? "" : str14;
        this.retakePhotoCount = d8;
        this.modelVersion = str15 == null ? "" : str15;
        this.driverFeedback = str16 != null ? str16 : "";
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SecurePhotoMetadata{trackingIds=");
        sb.append(this.trackingIds);
        sb.append(", contentType='");
        sb.append(this.contentType);
        sb.append("', employeeId='");
        sb.append(this.employeeId);
        sb.append("', imageType='");
        sb.append(this.imageType);
        sb.append("', timestamp=");
        sb.append(this.timestamp);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", dateOfBirth='");
        sb.append(this.dateOfBirth);
        sb.append("', recipientName='");
        sb.append(this.recipientName);
        sb.append("', idNumber='");
        sb.append(this.idNumber);
        sb.append("', idType='");
        sb.append(this.idType);
        sb.append("', ageVerificationType='");
        sb.append(this.ageVerificationType);
        sb.append("', altitude=");
        sb.append(this.altitude);
        sb.append(", locationProvider='");
        sb.append(this.locationProvider);
        sb.append("', accuracy=");
        sb.append(this.accuracy);
        sb.append(", locationTime=");
        sb.append(this.locationTime);
        sb.append(", trIdsListAsString=");
        sb.append(this.trIdsListAsString);
        sb.append(", reasonCode=");
        sb.append(this.reasonCode);
        sb.append(", programType=");
        sb.append(this.programType);
        sb.append(", addressId=");
        sb.append(this.addressId);
        sb.append(", placeId=");
        sb.append(this.placeId);
        sb.append(", instacheckEnabled=");
        sb.append(this.instacheckEnabled);
        sb.append(", confidenceScore=");
        sb.append(this.confidenceScore);
        sb.append(", inferenceTime=");
        sb.append(this.inferenceTime);
        sb.append(", threshold=");
        sb.append(this.threshold);
        sb.append(", modelDecision=");
        sb.append(this.modelDecision);
        sb.append(", retakePhotoCount=");
        sb.append(this.retakePhotoCount);
        sb.append(", modelVersion=");
        sb.append(this.modelVersion);
        sb.append(", driverFeedback=");
        sb.append(this.driverFeedback);
        sb.append(", countryCode=");
        sb.append(this.countryCode);
        sb.append(", programSubType=");
        sb.append(this.programSubType);
        sb.append(", isRoarImage=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.isRoarImage);
    }
}

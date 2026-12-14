package com.amazon.rabbit.android.data.feedback.model;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHourMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JX\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010$\u001a\u00020\nHÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadata;", "", "businessHoursCorrections", "", "Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadataItem;", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "", Extras.INSTANT_OFFER_START_TIME, "endTime", RabbitGeoStudioLaunchContext.PARAM_USER_TYPE, "", "source", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessHoursCorrections", "()Ljava/util/List;", "getDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartTime", "getEndTime", "getUserType", "()Ljava/lang/String;", "getSource", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/data/feedback/model/BusinessHourMetadata;", "equals", "", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHourMetadata {
    public static final int $stable = 8;

    @SerializedName("businessHoursCorrections")
    private final List<BusinessHourMetadataItem> businessHoursCorrections;

    @SerializedName(FeedbackDaoConstants.COL_OPERATING_HOURS_DAY)
    private final Integer day;

    @SerializedName("endTime")
    private final Integer endTime;

    @SerializedName("source")
    private final String source;

    @SerializedName(Extras.INSTANT_OFFER_START_TIME)
    private final Integer startTime;

    @SerializedName(RabbitGeoStudioLaunchContext.PARAM_USER_TYPE)
    private final String userType;

    public BusinessHourMetadata(List<BusinessHourMetadataItem> businessHoursCorrections, Integer num, Integer num2, Integer num3, String str, String source) {
        Intrinsics.checkNotNullParameter(businessHoursCorrections, "businessHoursCorrections");
        Intrinsics.checkNotNullParameter(source, "source");
        this.businessHoursCorrections = businessHoursCorrections;
        this.day = num;
        this.startTime = num2;
        this.endTime = num3;
        this.userType = str;
        this.source = source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BusinessHourMetadata copy$default(BusinessHourMetadata businessHourMetadata, List list, Integer num, Integer num2, Integer num3, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = businessHourMetadata.businessHoursCorrections;
        }
        if ((i2 & 2) != 0) {
            num = businessHourMetadata.day;
        }
        if ((i2 & 4) != 0) {
            num2 = businessHourMetadata.startTime;
        }
        if ((i2 & 8) != 0) {
            num3 = businessHourMetadata.endTime;
        }
        if ((i2 & 16) != 0) {
            str = businessHourMetadata.userType;
        }
        if ((i2 & 32) != 0) {
            str2 = businessHourMetadata.source;
        }
        String str3 = str;
        String str4 = str2;
        return businessHourMetadata.copy(list, num, num2, num3, str3, str4);
    }

    public final List<BusinessHourMetadataItem> component1() {
        return this.businessHoursCorrections;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final BusinessHourMetadata copy(List<BusinessHourMetadataItem> businessHoursCorrections, Integer day, Integer startTime, Integer endTime, String userType, String source) {
        Intrinsics.checkNotNullParameter(businessHoursCorrections, "businessHoursCorrections");
        Intrinsics.checkNotNullParameter(source, "source");
        return new BusinessHourMetadata(businessHoursCorrections, day, startTime, endTime, userType, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHourMetadata)) {
            return false;
        }
        BusinessHourMetadata businessHourMetadata = (BusinessHourMetadata) other;
        return Intrinsics.areEqual(this.businessHoursCorrections, businessHourMetadata.businessHoursCorrections) && Intrinsics.areEqual(this.day, businessHourMetadata.day) && Intrinsics.areEqual(this.startTime, businessHourMetadata.startTime) && Intrinsics.areEqual(this.endTime, businessHourMetadata.endTime) && Intrinsics.areEqual(this.userType, businessHourMetadata.userType) && Intrinsics.areEqual(this.source, businessHourMetadata.source);
    }

    public final List<BusinessHourMetadataItem> getBusinessHoursCorrections() {
        return this.businessHoursCorrections;
    }

    public final Integer getDay() {
        return this.day;
    }

    public final Integer getEndTime() {
        return this.endTime;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getStartTime() {
        return this.startTime;
    }

    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        int iHashCode = this.businessHoursCorrections.hashCode() * 31;
        Integer num = this.day;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.startTime;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.endTime;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.userType;
        return this.source.hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        List<BusinessHourMetadataItem> list = this.businessHoursCorrections;
        Integer num = this.day;
        Integer num2 = this.startTime;
        Integer num3 = this.endTime;
        String str = this.userType;
        String str2 = this.source;
        StringBuilder sb = new StringBuilder("BusinessHourMetadata(businessHoursCorrections=");
        sb.append(list);
        sb.append(", day=");
        sb.append(num);
        sb.append(", startTime=");
        Util$$ExternalSyntheticOutline0.m(sb, num2, ", endTime=", num3, ", userType=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", source=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

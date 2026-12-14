package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.EnrollmentState;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObjectAttributes.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0014\u00108\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010:\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0014\u0010!\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b'\u0010&R\u0011\u0010(\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0011\u0010)\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b)\u0010&R\u0011\u0010*\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0011\u0010+\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b+\u0010&¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "", "id", "", "durationInSeconds", "", "name", "overview", "enrollment", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "isOrderEnforced", "", "learningObjectInstanceId", "locale", "fluidicPlayerURL", "bannerUrl", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDurationInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "getOverview", "getEnrollment", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLearningObjectInstanceId", "getLocale", "getFluidicPlayerURL", "getBannerUrl", "enrollmentState", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "getEnrollmentState", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "isAssigned", "()Z", "isCompleted", "isInProgress", "isAlreadyStarted", "isPendingApproval", "isNotEnrolled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "equals", "other", "hashCode", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningObjectAttributes {
    private final String bannerUrl;
    private final Integer durationInSeconds;
    private final Enrollment enrollment;
    private final String fluidicPlayerURL;
    private final String id;
    private final Boolean isOrderEnforced;
    private final String learningObjectInstanceId;
    private final String locale;
    private final String name;
    private final String overview;

    public LearningObjectAttributes(String id, Integer num, String str, String str2, Enrollment enrollment, Boolean bool, String learningObjectInstanceId, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(learningObjectInstanceId, "learningObjectInstanceId");
        this.id = id;
        this.durationInSeconds = num;
        this.name = str;
        this.overview = str2;
        this.enrollment = enrollment;
        this.isOrderEnforced = bool;
        this.learningObjectInstanceId = learningObjectInstanceId;
        this.locale = str3;
        this.fluidicPlayerURL = str4;
        this.bannerUrl = str5;
    }

    public static /* synthetic */ LearningObjectAttributes copy$default(LearningObjectAttributes learningObjectAttributes, String str, Integer num, String str2, String str3, Enrollment enrollment, Boolean bool, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningObjectAttributes.id;
        }
        if ((i2 & 2) != 0) {
            num = learningObjectAttributes.durationInSeconds;
        }
        if ((i2 & 4) != 0) {
            str2 = learningObjectAttributes.name;
        }
        if ((i2 & 8) != 0) {
            str3 = learningObjectAttributes.overview;
        }
        if ((i2 & 16) != 0) {
            enrollment = learningObjectAttributes.enrollment;
        }
        if ((i2 & 32) != 0) {
            bool = learningObjectAttributes.isOrderEnforced;
        }
        if ((i2 & 64) != 0) {
            str4 = learningObjectAttributes.learningObjectInstanceId;
        }
        if ((i2 & 128) != 0) {
            str5 = learningObjectAttributes.locale;
        }
        if ((i2 & 256) != 0) {
            str6 = learningObjectAttributes.fluidicPlayerURL;
        }
        if ((i2 & 512) != 0) {
            str7 = learningObjectAttributes.bannerUrl;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        Enrollment enrollment2 = enrollment;
        Boolean bool2 = bool;
        return learningObjectAttributes.copy(str, num, str2, str3, enrollment2, bool2, str10, str11, str8, str9);
    }

    private final EnrollmentState getEnrollmentState() {
        EnrollmentState state;
        Enrollment enrollment = this.enrollment;
        return (enrollment == null || (state = enrollment.getState()) == null) ? EnrollmentState.ENROLLED : state;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDurationInSeconds() {
        return this.durationInSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOverview() {
        return this.overview;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Enrollment getEnrollment() {
        return this.enrollment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsOrderEnforced() {
        return this.isOrderEnforced;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLearningObjectInstanceId() {
        return this.learningObjectInstanceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFluidicPlayerURL() {
        return this.fluidicPlayerURL;
    }

    public final LearningObjectAttributes copy(String id, Integer durationInSeconds, String name, String overview, Enrollment enrollment, Boolean isOrderEnforced, String learningObjectInstanceId, String locale, String fluidicPlayerURL, String bannerUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(learningObjectInstanceId, "learningObjectInstanceId");
        return new LearningObjectAttributes(id, durationInSeconds, name, overview, enrollment, isOrderEnforced, learningObjectInstanceId, locale, fluidicPlayerURL, bannerUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningObjectAttributes)) {
            return false;
        }
        LearningObjectAttributes learningObjectAttributes = (LearningObjectAttributes) other;
        return Intrinsics.areEqual(this.id, learningObjectAttributes.id) && Intrinsics.areEqual(this.durationInSeconds, learningObjectAttributes.durationInSeconds) && Intrinsics.areEqual(this.name, learningObjectAttributes.name) && Intrinsics.areEqual(this.overview, learningObjectAttributes.overview) && Intrinsics.areEqual(this.enrollment, learningObjectAttributes.enrollment) && Intrinsics.areEqual(this.isOrderEnforced, learningObjectAttributes.isOrderEnforced) && Intrinsics.areEqual(this.learningObjectInstanceId, learningObjectAttributes.learningObjectInstanceId) && Intrinsics.areEqual(this.locale, learningObjectAttributes.locale) && Intrinsics.areEqual(this.fluidicPlayerURL, learningObjectAttributes.fluidicPlayerURL) && Intrinsics.areEqual(this.bannerUrl, learningObjectAttributes.bannerUrl);
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final Integer getDurationInSeconds() {
        return this.durationInSeconds;
    }

    public final Enrollment getEnrollment() {
        return this.enrollment;
    }

    public final String getFluidicPlayerURL() {
        return this.fluidicPlayerURL;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLearningObjectInstanceId() {
        return this.learningObjectInstanceId;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOverview() {
        return this.overview;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Integer num = this.durationInSeconds;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.overview;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Enrollment enrollment = this.enrollment;
        int iHashCode5 = (iHashCode4 + (enrollment == null ? 0 : enrollment.hashCode())) * 31;
        Boolean bool = this.isOrderEnforced;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.learningObjectInstanceId);
        String str3 = this.locale;
        int iHashCode6 = (iM + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fluidicPlayerURL;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bannerUrl;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isAlreadyStarted() {
        return getEnrollmentState().isAlreadyStarted();
    }

    public final boolean isAssigned() {
        Enrollment enrollment = this.enrollment;
        if (enrollment != null) {
            return enrollment.isAssigned();
        }
        return false;
    }

    public final boolean isCompleted() {
        return getEnrollmentState().isCompleted();
    }

    public final boolean isInProgress() {
        return getEnrollmentState().isInProgress();
    }

    public final boolean isNotEnrolled() {
        return this.enrollment == null;
    }

    public final Boolean isOrderEnforced() {
        return this.isOrderEnforced;
    }

    public final boolean isPendingApproval() {
        return getEnrollmentState().isPendingApproval();
    }

    public String toString() {
        String str = this.id;
        Integer num = this.durationInSeconds;
        String str2 = this.name;
        String str3 = this.overview;
        Enrollment enrollment = this.enrollment;
        Boolean bool = this.isOrderEnforced;
        String str4 = this.learningObjectInstanceId;
        String str5 = this.locale;
        String str6 = this.fluidicPlayerURL;
        String str7 = this.bannerUrl;
        StringBuilder sb = new StringBuilder("LearningObjectAttributes(id=");
        sb.append(str);
        sb.append(", durationInSeconds=");
        sb.append(num);
        sb.append(", name=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", overview=", str3, ", enrollment=");
        sb.append(enrollment);
        sb.append(", isOrderEnforced=");
        sb.append(bool);
        sb.append(", learningObjectInstanceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", locale=", str5, ", fluidicPlayerURL=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str6, ", bannerUrl=", str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

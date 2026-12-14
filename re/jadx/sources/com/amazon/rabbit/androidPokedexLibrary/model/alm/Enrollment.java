package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.EnrollmentSource;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.EnrollmentState;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Enrollment.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JH\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "", "id", "", "completionDeadline", "enrollmentSource", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentSource;", "progressPercent", "", "state", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentSource;Ljava/lang/Integer;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;)V", "getId", "()Ljava/lang/String;", "getCompletionDeadline", "getEnrollmentSource", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentSource;", "getProgressPercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getState", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "isAssigned", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentSource;Ljava/lang/Integer;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;)Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "equals", "other", "hashCode", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Enrollment {
    private final String completionDeadline;
    private final EnrollmentSource enrollmentSource;
    private final String id;
    private final Integer progressPercent;
    private final EnrollmentState state;

    public Enrollment(String id, String str, EnrollmentSource enrollmentSource, Integer num, EnrollmentState enrollmentState) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.completionDeadline = str;
        this.enrollmentSource = enrollmentSource;
        this.progressPercent = num;
        this.state = enrollmentState;
    }

    public static /* synthetic */ Enrollment copy$default(Enrollment enrollment, String str, String str2, EnrollmentSource enrollmentSource, Integer num, EnrollmentState enrollmentState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = enrollment.id;
        }
        if ((i2 & 2) != 0) {
            str2 = enrollment.completionDeadline;
        }
        if ((i2 & 4) != 0) {
            enrollmentSource = enrollment.enrollmentSource;
        }
        if ((i2 & 8) != 0) {
            num = enrollment.progressPercent;
        }
        if ((i2 & 16) != 0) {
            enrollmentState = enrollment.state;
        }
        EnrollmentState enrollmentState2 = enrollmentState;
        EnrollmentSource enrollmentSource2 = enrollmentSource;
        return enrollment.copy(str, str2, enrollmentSource2, num, enrollmentState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompletionDeadline() {
        return this.completionDeadline;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EnrollmentSource getEnrollmentSource() {
        return this.enrollmentSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getProgressPercent() {
        return this.progressPercent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final EnrollmentState getState() {
        return this.state;
    }

    public final Enrollment copy(String id, String completionDeadline, EnrollmentSource enrollmentSource, Integer progressPercent, EnrollmentState state) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Enrollment(id, completionDeadline, enrollmentSource, progressPercent, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Enrollment)) {
            return false;
        }
        Enrollment enrollment = (Enrollment) other;
        return Intrinsics.areEqual(this.id, enrollment.id) && Intrinsics.areEqual(this.completionDeadline, enrollment.completionDeadline) && this.enrollmentSource == enrollment.enrollmentSource && Intrinsics.areEqual(this.progressPercent, enrollment.progressPercent) && this.state == enrollment.state;
    }

    public final String getCompletionDeadline() {
        return this.completionDeadline;
    }

    public final EnrollmentSource getEnrollmentSource() {
        return this.enrollmentSource;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getProgressPercent() {
        return this.progressPercent;
    }

    public final EnrollmentState getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.completionDeadline;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnrollmentSource enrollmentSource = this.enrollmentSource;
        int iHashCode3 = (iHashCode2 + (enrollmentSource == null ? 0 : enrollmentSource.hashCode())) * 31;
        Integer num = this.progressPercent;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        EnrollmentState enrollmentState = this.state;
        return iHashCode4 + (enrollmentState != null ? enrollmentState.hashCode() : 0);
    }

    public final boolean isAssigned() {
        return CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new EnrollmentSource[]{EnrollmentSource.ADMIN_ENROLL, EnrollmentSource.AUTO_ENROLL, EnrollmentSource.MGR_ENROLL}), this.enrollmentSource);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.completionDeadline;
        EnrollmentSource enrollmentSource = this.enrollmentSource;
        Integer num = this.progressPercent;
        EnrollmentState enrollmentState = this.state;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Enrollment(id=", str, ", completionDeadline=", str2, ", enrollmentSource=");
        sbM.append(enrollmentSource);
        sbM.append(", progressPercent=");
        sbM.append(num);
        sbM.append(", state=");
        sbM.append(enrollmentState);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

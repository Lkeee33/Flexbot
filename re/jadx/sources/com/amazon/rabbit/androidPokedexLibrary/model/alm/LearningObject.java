package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.EnrollmentState;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.LearningObjectType;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObject.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObject;", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectCommon;", "id", "", "learningObjectType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "name", "imageUrl", "enrollment", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;)V", "getId", "()Ljava/lang/String;", "getLearningObjectType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "getName", "getImageUrl", "getEnrollment", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "isAssigned", "", "()Z", "isValid", "enrollmentState", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "getEnrollmentState", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "isInProgress", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningObject implements LearningObjectCommon {
    private final Enrollment enrollment;
    private final String id;
    private final String imageUrl;
    private final LearningObjectType learningObjectType;
    private final String name;

    public LearningObject(String id, LearningObjectType learningObjectType, String str, String str2, Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.learningObjectType = learningObjectType;
        this.name = str;
        this.imageUrl = str2;
        this.enrollment = enrollment;
    }

    public static /* synthetic */ LearningObject copy$default(LearningObject learningObject, String str, LearningObjectType learningObjectType, String str2, String str3, Enrollment enrollment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningObject.id;
        }
        if ((i2 & 2) != 0) {
            learningObjectType = learningObject.learningObjectType;
        }
        if ((i2 & 4) != 0) {
            str2 = learningObject.name;
        }
        if ((i2 & 8) != 0) {
            str3 = learningObject.imageUrl;
        }
        if ((i2 & 16) != 0) {
            enrollment = learningObject.enrollment;
        }
        Enrollment enrollment2 = enrollment;
        String str4 = str2;
        return learningObject.copy(str, learningObjectType, str4, str3, enrollment2);
    }

    private final EnrollmentState getEnrollmentState() {
        EnrollmentState state;
        Enrollment enrollment = getEnrollment();
        return (enrollment == null || (state = enrollment.getState()) == null) ? EnrollmentState.ENROLLED : state;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LearningObjectType getLearningObjectType() {
        return this.learningObjectType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Enrollment getEnrollment() {
        return this.enrollment;
    }

    public final LearningObject copy(String id, LearningObjectType learningObjectType, String name, String imageUrl, Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new LearningObject(id, learningObjectType, name, imageUrl, enrollment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningObject)) {
            return false;
        }
        LearningObject learningObject = (LearningObject) other;
        return Intrinsics.areEqual(this.id, learningObject.id) && this.learningObjectType == learningObject.learningObjectType && Intrinsics.areEqual(this.name, learningObject.name) && Intrinsics.areEqual(this.imageUrl, learningObject.imageUrl) && Intrinsics.areEqual(this.enrollment, learningObject.enrollment);
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public Enrollment getEnrollment() {
        return this.enrollment;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public LearningObjectType getLearningObjectType() {
        return this.learningObjectType;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        LearningObjectType learningObjectType = this.learningObjectType;
        int iHashCode2 = (iHashCode + (learningObjectType == null ? 0 : learningObjectType.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Enrollment enrollment = this.enrollment;
        return iHashCode4 + (enrollment != null ? enrollment.hashCode() : 0);
    }

    public final boolean isAssigned() {
        Enrollment enrollment = getEnrollment();
        if (enrollment != null) {
            return enrollment.isAssigned();
        }
        return false;
    }

    public final boolean isInProgress() {
        return getEnrollmentState() == EnrollmentState.STARTED;
    }

    public final boolean isValid() {
        if (getLearningObjectType() == null) {
            return false;
        }
        Enrollment enrollment = getEnrollment();
        return ((enrollment != null ? enrollment.getEnrollmentSource() : null) == null || getEnrollment().getState() == null) ? false : true;
    }

    public String toString() {
        String str = this.id;
        LearningObjectType learningObjectType = this.learningObjectType;
        String str2 = this.name;
        String str3 = this.imageUrl;
        Enrollment enrollment = this.enrollment;
        StringBuilder sb = new StringBuilder("LearningObject(id=");
        sb.append(str);
        sb.append(", learningObjectType=");
        sb.append(learningObjectType);
        sb.append(", name=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", imageUrl=", str3, ", enrollment=");
        sb.append(enrollment);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

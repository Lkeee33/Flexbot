package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.LearningObjectType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObjectDetail.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001b\u001a\u00020\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010,\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00100\u001a\u00020\u001dHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u0016\u0010$\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u00061"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectDetail;", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectCommon;", "learningObjectType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "learningProgram", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningProgram;", "course", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Course;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningProgram;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Course;)V", "getLearningObjectType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "getLearningProgram", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningProgram;", "getCourse", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Course;", "progressPercent", "", "getProgressPercent", "()I", "isPartialCompletion", "", "()Z", "learningObjectAttributes", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "getLearningObjectAttributes", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "hasValidDuration", "id", "", "getId", "()Ljava/lang/String;", "name", "getName", "imageUrl", "getImageUrl", "enrollment", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "getEnrollment", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningObjectDetail implements LearningObjectCommon {
    private final Course course;
    private final LearningObjectType learningObjectType;
    private final LearningProgram learningProgram;

    public LearningObjectDetail(LearningObjectType learningObjectType, LearningProgram learningProgram, Course course) {
        Intrinsics.checkNotNullParameter(learningObjectType, "learningObjectType");
        this.learningObjectType = learningObjectType;
        this.learningProgram = learningProgram;
        this.course = course;
    }

    public static /* synthetic */ LearningObjectDetail copy$default(LearningObjectDetail learningObjectDetail, LearningObjectType learningObjectType, LearningProgram learningProgram, Course course, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            learningObjectType = learningObjectDetail.learningObjectType;
        }
        if ((i2 & 2) != 0) {
            learningProgram = learningObjectDetail.learningProgram;
        }
        if ((i2 & 4) != 0) {
            course = learningObjectDetail.course;
        }
        return learningObjectDetail.copy(learningObjectType, learningProgram, course);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearningObjectType getLearningObjectType() {
        return this.learningObjectType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LearningProgram getLearningProgram() {
        return this.learningProgram;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Course getCourse() {
        return this.course;
    }

    public final LearningObjectDetail copy(LearningObjectType learningObjectType, LearningProgram learningProgram, Course course) {
        Intrinsics.checkNotNullParameter(learningObjectType, "learningObjectType");
        return new LearningObjectDetail(learningObjectType, learningProgram, course);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningObjectDetail)) {
            return false;
        }
        LearningObjectDetail learningObjectDetail = (LearningObjectDetail) other;
        return this.learningObjectType == learningObjectDetail.learningObjectType && Intrinsics.areEqual(this.learningProgram, learningObjectDetail.learningProgram) && Intrinsics.areEqual(this.course, learningObjectDetail.course);
    }

    public final Course getCourse() {
        return this.course;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public Enrollment getEnrollment() {
        LearningObjectAttributes learningObjectAttributes = getLearningObjectAttributes();
        if (learningObjectAttributes != null) {
            return learningObjectAttributes.getEnrollment();
        }
        return null;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getId() {
        LearningObjectAttributes learningObjectAttributes = getLearningObjectAttributes();
        if (learningObjectAttributes != null) {
            return learningObjectAttributes.getId();
        }
        return null;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getImageUrl() {
        LearningObjectAttributes learningObjectAttributes = getLearningObjectAttributes();
        if (learningObjectAttributes != null) {
            return learningObjectAttributes.getBannerUrl();
        }
        return null;
    }

    public final LearningObjectAttributes getLearningObjectAttributes() {
        LearningObjectAttributes learningProgramAttributes;
        LearningProgram learningProgram = this.learningProgram;
        if (learningProgram != null && (learningProgramAttributes = learningProgram.getLearningProgramAttributes()) != null) {
            return learningProgramAttributes;
        }
        Course course = this.course;
        if (course != null) {
            return course.getCourseAttributes();
        }
        return null;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public LearningObjectType getLearningObjectType() {
        return this.learningObjectType;
    }

    public final LearningProgram getLearningProgram() {
        return this.learningProgram;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectCommon
    public String getName() {
        LearningObjectAttributes learningObjectAttributes = getLearningObjectAttributes();
        if (learningObjectAttributes != null) {
            return learningObjectAttributes.getName();
        }
        return null;
    }

    public final int getProgressPercent() {
        LearningProgram learningProgram = this.learningProgram;
        if (learningProgram != null) {
            return learningProgram.getProgressPercent();
        }
        Course course = this.course;
        if (course != null) {
            return course.getProgressPercent();
        }
        return 0;
    }

    public final boolean hasValidDuration() {
        LearningProgram learningProgram = this.learningProgram;
        if (learningProgram != null) {
            return learningProgram.hasValidDuration();
        }
        Course course = this.course;
        if (course != null) {
            return course.hasValidDuration();
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.learningObjectType.hashCode() * 31;
        LearningProgram learningProgram = this.learningProgram;
        int iHashCode2 = (iHashCode + (learningProgram == null ? 0 : learningProgram.hashCode())) * 31;
        Course course = this.course;
        return iHashCode2 + (course != null ? course.hashCode() : 0);
    }

    public final boolean isPartialCompletion() {
        LearningObjectAttributes learningObjectAttributes = getLearningObjectAttributes();
        return (learningObjectAttributes == null || !learningObjectAttributes.isCompleted() || getProgressPercent() == 100) ? false : true;
    }

    public String toString() {
        return "LearningObjectDetail(learningObjectType=" + this.learningObjectType + ", learningProgram=" + this.learningProgram + ", course=" + this.course + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

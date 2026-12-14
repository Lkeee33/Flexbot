package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningProgram.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningProgram;", "", "learningProgramAttributes", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "courses", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Course;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;Ljava/util/List;)V", "getLearningProgramAttributes", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "getCourses", "()Ljava/util/List;", "progressPercent", "", "getProgressPercent", "()I", "totalSeconds", "getTotalSeconds", "secondsLeft", "getSecondsLeft", "hasValidDuration", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningProgram {
    private final List<Course> courses;
    private final LearningObjectAttributes learningProgramAttributes;

    public LearningProgram(LearningObjectAttributes learningProgramAttributes, List<Course> courses) {
        Intrinsics.checkNotNullParameter(learningProgramAttributes, "learningProgramAttributes");
        Intrinsics.checkNotNullParameter(courses, "courses");
        this.learningProgramAttributes = learningProgramAttributes;
        this.courses = courses;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LearningProgram copy$default(LearningProgram learningProgram, LearningObjectAttributes learningObjectAttributes, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            learningObjectAttributes = learningProgram.learningProgramAttributes;
        }
        if ((i2 & 2) != 0) {
            list = learningProgram.courses;
        }
        return learningProgram.copy(learningObjectAttributes, list);
    }

    private final int getSecondsLeft() {
        Iterator<T> it = this.courses.iterator();
        int secondsLeft = 0;
        while (it.hasNext()) {
            secondsLeft += ((Course) it.next()).getSecondsLeft();
        }
        return secondsLeft;
    }

    private final int getTotalSeconds() {
        Iterator<T> it = this.courses.iterator();
        int totalSeconds = 0;
        while (it.hasNext()) {
            totalSeconds += ((Course) it.next()).getTotalSeconds();
        }
        return totalSeconds;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearningObjectAttributes getLearningProgramAttributes() {
        return this.learningProgramAttributes;
    }

    public final List<Course> component2() {
        return this.courses;
    }

    public final LearningProgram copy(LearningObjectAttributes learningProgramAttributes, List<Course> courses) {
        Intrinsics.checkNotNullParameter(learningProgramAttributes, "learningProgramAttributes");
        Intrinsics.checkNotNullParameter(courses, "courses");
        return new LearningProgram(learningProgramAttributes, courses);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningProgram)) {
            return false;
        }
        LearningProgram learningProgram = (LearningProgram) other;
        return Intrinsics.areEqual(this.learningProgramAttributes, learningProgram.learningProgramAttributes) && Intrinsics.areEqual(this.courses, learningProgram.courses);
    }

    public final List<Course> getCourses() {
        return this.courses;
    }

    public final LearningObjectAttributes getLearningProgramAttributes() {
        return this.learningProgramAttributes;
    }

    public final int getProgressPercent() {
        Integer progressPercent;
        Enrollment enrollment = this.learningProgramAttributes.getEnrollment();
        return (enrollment == null || (progressPercent = enrollment.getProgressPercent()) == null) ? (getSecondsLeft() * 100) / getTotalSeconds() : progressPercent.intValue();
    }

    public final boolean hasValidDuration() {
        List<Course> list = this.courses;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Course) it.next()).hasValidDuration()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.courses.hashCode() + (this.learningProgramAttributes.hashCode() * 31);
    }

    public String toString() {
        return "LearningProgram(learningProgramAttributes=" + this.learningProgramAttributes + ", courses=" + this.courses + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

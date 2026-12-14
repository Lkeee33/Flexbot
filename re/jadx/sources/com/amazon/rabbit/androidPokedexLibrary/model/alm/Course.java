package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Course.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Course;", "", "courseAttributes", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "modules", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningModule;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;Ljava/util/List;)V", "getCourseAttributes", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectAttributes;", "getModules", "()Ljava/util/List;", "progressPercent", "", "getProgressPercent", "()I", "totalSeconds", "getTotalSeconds", "secondsLeft", "getSecondsLeft", "hasValidDuration", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Course {
    private final LearningObjectAttributes courseAttributes;
    private final List<LearningModule> modules;

    public Course(LearningObjectAttributes courseAttributes, List<LearningModule> modules) {
        Intrinsics.checkNotNullParameter(courseAttributes, "courseAttributes");
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.courseAttributes = courseAttributes;
        this.modules = modules;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Course copy$default(Course course, LearningObjectAttributes learningObjectAttributes, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            learningObjectAttributes = course.courseAttributes;
        }
        if ((i2 & 2) != 0) {
            list = course.modules;
        }
        return course.copy(learningObjectAttributes, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearningObjectAttributes getCourseAttributes() {
        return this.courseAttributes;
    }

    public final List<LearningModule> component2() {
        return this.modules;
    }

    public final Course copy(LearningObjectAttributes courseAttributes, List<LearningModule> modules) {
        Intrinsics.checkNotNullParameter(courseAttributes, "courseAttributes");
        Intrinsics.checkNotNullParameter(modules, "modules");
        return new Course(courseAttributes, modules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Course)) {
            return false;
        }
        Course course = (Course) other;
        return Intrinsics.areEqual(this.courseAttributes, course.courseAttributes) && Intrinsics.areEqual(this.modules, course.modules);
    }

    public final LearningObjectAttributes getCourseAttributes() {
        return this.courseAttributes;
    }

    public final List<LearningModule> getModules() {
        return this.modules;
    }

    public final int getProgressPercent() {
        Integer progressPercent;
        Enrollment enrollment = this.courseAttributes.getEnrollment();
        if (enrollment == null || (progressPercent = enrollment.getProgressPercent()) == null) {
            return 0;
        }
        return progressPercent.intValue();
    }

    public final int getSecondsLeft() {
        Iterator<T> it = this.modules.iterator();
        int secondsLeft = 0;
        while (it.hasNext()) {
            secondsLeft += ((LearningModule) it.next()).getSecondsLeft();
        }
        return secondsLeft;
    }

    public final int getTotalSeconds() {
        Iterator<T> it = this.modules.iterator();
        int totalSeconds = 0;
        while (it.hasNext()) {
            totalSeconds += ((LearningModule) it.next()).getTotalSeconds();
        }
        return totalSeconds;
    }

    public final boolean hasValidDuration() {
        List<LearningModule> list = this.modules;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((LearningModule) it.next()).hasValidDuration()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.modules.hashCode() + (this.courseAttributes.hashCode() * 31);
    }

    public String toString() {
        return "Course(courseAttributes=" + this.courseAttributes + ", modules=" + this.modules + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

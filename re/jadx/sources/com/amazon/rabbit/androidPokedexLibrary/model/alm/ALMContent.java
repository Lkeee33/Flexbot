package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ALMContent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ALMContent;", "", "selfEnrolledLearnings", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObject;", "completedLearnings", "assignedLearnings", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSelfEnrolledLearnings", "()Ljava/util/List;", "getCompletedLearnings", "getAssignedLearnings", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ALMContent {
    private final List<LearningObject> assignedLearnings;
    private final List<LearningObject> completedLearnings;
    private final List<LearningObject> selfEnrolledLearnings;

    public ALMContent(List<LearningObject> list, List<LearningObject> list2, List<LearningObject> list3) {
        this.selfEnrolledLearnings = list;
        this.completedLearnings = list2;
        this.assignedLearnings = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ALMContent copy$default(ALMContent aLMContent, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = aLMContent.selfEnrolledLearnings;
        }
        if ((i2 & 2) != 0) {
            list2 = aLMContent.completedLearnings;
        }
        if ((i2 & 4) != 0) {
            list3 = aLMContent.assignedLearnings;
        }
        return aLMContent.copy(list, list2, list3);
    }

    public final List<LearningObject> component1() {
        return this.selfEnrolledLearnings;
    }

    public final List<LearningObject> component2() {
        return this.completedLearnings;
    }

    public final List<LearningObject> component3() {
        return this.assignedLearnings;
    }

    public final ALMContent copy(List<LearningObject> selfEnrolledLearnings, List<LearningObject> completedLearnings, List<LearningObject> assignedLearnings) {
        return new ALMContent(selfEnrolledLearnings, completedLearnings, assignedLearnings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ALMContent)) {
            return false;
        }
        ALMContent aLMContent = (ALMContent) other;
        return Intrinsics.areEqual(this.selfEnrolledLearnings, aLMContent.selfEnrolledLearnings) && Intrinsics.areEqual(this.completedLearnings, aLMContent.completedLearnings) && Intrinsics.areEqual(this.assignedLearnings, aLMContent.assignedLearnings);
    }

    public final List<LearningObject> getAssignedLearnings() {
        return this.assignedLearnings;
    }

    public final List<LearningObject> getCompletedLearnings() {
        return this.completedLearnings;
    }

    public final List<LearningObject> getSelfEnrolledLearnings() {
        return this.selfEnrolledLearnings;
    }

    public int hashCode() {
        List<LearningObject> list = this.selfEnrolledLearnings;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<LearningObject> list2 = this.completedLearnings;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LearningObject> list3 = this.assignedLearnings;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        List<LearningObject> list = this.selfEnrolledLearnings;
        List<LearningObject> list2 = this.completedLearnings;
        return D$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("ALMContent(selfEnrolledLearnings=", ", completedLearnings=", ", assignedLearnings=", list, list2), this.assignedLearnings, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

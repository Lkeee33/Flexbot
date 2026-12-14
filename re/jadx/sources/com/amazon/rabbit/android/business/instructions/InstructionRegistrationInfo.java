package com.amazon.rabbit.android.business.instructions;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionHandlerProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0001HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionRegistrationInfo;", "", "instructionType", "", "handlerType", "handlerInstance", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getInstructionType", "()Ljava/lang/String;", "getHandlerType", "()Ljava/lang/Object;", "getHandlerInstance", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstructionRegistrationInfo {
    public static final int $stable = 8;
    private final Object handlerInstance;
    private final Object handlerType;
    private final String instructionType;

    public InstructionRegistrationInfo(String instructionType, Object handlerType, Object handlerInstance) {
        Intrinsics.checkNotNullParameter(instructionType, "instructionType");
        Intrinsics.checkNotNullParameter(handlerType, "handlerType");
        Intrinsics.checkNotNullParameter(handlerInstance, "handlerInstance");
        this.instructionType = instructionType;
        this.handlerType = handlerType;
        this.handlerInstance = handlerInstance;
    }

    public static /* synthetic */ InstructionRegistrationInfo copy$default(InstructionRegistrationInfo instructionRegistrationInfo, String str, Object obj, Object obj2, int i2, Object obj3) {
        if ((i2 & 1) != 0) {
            str = instructionRegistrationInfo.instructionType;
        }
        if ((i2 & 2) != 0) {
            obj = instructionRegistrationInfo.handlerType;
        }
        if ((i2 & 4) != 0) {
            obj2 = instructionRegistrationInfo.handlerInstance;
        }
        return instructionRegistrationInfo.copy(str, obj, obj2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstructionType() {
        return this.instructionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getHandlerType() {
        return this.handlerType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getHandlerInstance() {
        return this.handlerInstance;
    }

    public final InstructionRegistrationInfo copy(String instructionType, Object handlerType, Object handlerInstance) {
        Intrinsics.checkNotNullParameter(instructionType, "instructionType");
        Intrinsics.checkNotNullParameter(handlerType, "handlerType");
        Intrinsics.checkNotNullParameter(handlerInstance, "handlerInstance");
        return new InstructionRegistrationInfo(instructionType, handlerType, handlerInstance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstructionRegistrationInfo)) {
            return false;
        }
        InstructionRegistrationInfo instructionRegistrationInfo = (InstructionRegistrationInfo) other;
        return Intrinsics.areEqual(this.instructionType, instructionRegistrationInfo.instructionType) && Intrinsics.areEqual(this.handlerType, instructionRegistrationInfo.handlerType) && Intrinsics.areEqual(this.handlerInstance, instructionRegistrationInfo.handlerInstance);
    }

    public final Object getHandlerInstance() {
        return this.handlerInstance;
    }

    public final Object getHandlerType() {
        return this.handlerType;
    }

    public final String getInstructionType() {
        return this.instructionType;
    }

    public int hashCode() {
        return this.handlerInstance.hashCode() + ((this.handlerType.hashCode() + (this.instructionType.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.instructionType;
        Object obj = this.handlerType;
        Object obj2 = this.handlerInstance;
        StringBuilder sb = new StringBuilder("InstructionRegistrationInfo(instructionType=");
        sb.append(str);
        sb.append(", handlerType=");
        sb.append(obj);
        sb.append(", handlerInstance=");
        return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, obj2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.ironhide.presentation.unpair;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IronhideDriverUnpairContract.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairContract;", "", "title", "", "primaryButtonText", "unpairInstructionTitle", "unpairInstruction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonText", "getUnpairInstructionTitle", "getUnpairInstruction", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IronhideDriverUnpairContract {
    private final String primaryButtonText;
    private final String title;
    private final String unpairInstruction;
    private final String unpairInstructionTitle;

    public IronhideDriverUnpairContract(String title, String primaryButtonText, String unpairInstructionTitle, String unpairInstruction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(unpairInstructionTitle, "unpairInstructionTitle");
        Intrinsics.checkNotNullParameter(unpairInstruction, "unpairInstruction");
        this.title = title;
        this.primaryButtonText = primaryButtonText;
        this.unpairInstructionTitle = unpairInstructionTitle;
        this.unpairInstruction = unpairInstruction;
    }

    public static /* synthetic */ IronhideDriverUnpairContract copy$default(IronhideDriverUnpairContract ironhideDriverUnpairContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ironhideDriverUnpairContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = ironhideDriverUnpairContract.primaryButtonText;
        }
        if ((i2 & 4) != 0) {
            str3 = ironhideDriverUnpairContract.unpairInstructionTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = ironhideDriverUnpairContract.unpairInstruction;
        }
        return ironhideDriverUnpairContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnpairInstructionTitle() {
        return this.unpairInstructionTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnpairInstruction() {
        return this.unpairInstruction;
    }

    public final IronhideDriverUnpairContract copy(String title, String primaryButtonText, String unpairInstructionTitle, String unpairInstruction) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(unpairInstructionTitle, "unpairInstructionTitle");
        Intrinsics.checkNotNullParameter(unpairInstruction, "unpairInstruction");
        return new IronhideDriverUnpairContract(title, primaryButtonText, unpairInstructionTitle, unpairInstruction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IronhideDriverUnpairContract)) {
            return false;
        }
        IronhideDriverUnpairContract ironhideDriverUnpairContract = (IronhideDriverUnpairContract) other;
        return Intrinsics.areEqual(this.title, ironhideDriverUnpairContract.title) && Intrinsics.areEqual(this.primaryButtonText, ironhideDriverUnpairContract.primaryButtonText) && Intrinsics.areEqual(this.unpairInstructionTitle, ironhideDriverUnpairContract.unpairInstructionTitle) && Intrinsics.areEqual(this.unpairInstruction, ironhideDriverUnpairContract.unpairInstruction);
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnpairInstruction() {
        return this.unpairInstruction;
    }

    public final String getUnpairInstructionTitle() {
        return this.unpairInstructionTitle;
    }

    public int hashCode() {
        return this.unpairInstruction.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.primaryButtonText), 31, this.unpairInstructionTitle);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.primaryButtonText;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("IronhideDriverUnpairContract(title=", str, ", primaryButtonText=", str2, ", unpairInstructionTitle="), this.unpairInstructionTitle, ", unpairInstruction=", this.unpairInstruction, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

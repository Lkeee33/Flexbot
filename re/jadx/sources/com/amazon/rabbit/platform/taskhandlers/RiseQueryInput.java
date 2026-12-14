package com.amazon.rabbit.platform.taskhandlers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RiseQueryTaskHandler.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJD\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/platform/taskhandlers/RiseQueryInput;", "", "documents", "", "Lcom/amazon/rabbit/platform/taskhandlers/RiseQueryDocument;", "missingDocumentsAllowed", "", "headless", "forceSync", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDocuments", "()Ljava/util/List;", "getMissingDocumentsAllowed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHeadless", "getForceSync", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/amazon/rabbit/platform/taskhandlers/RiseQueryInput;", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RiseQueryInput {
    public static final int $stable = 8;
    private final List<RiseQueryDocument> documents;
    private final Boolean forceSync;
    private final Boolean headless;
    private final Boolean missingDocumentsAllowed;

    public RiseQueryInput() {
        this(null, null, null, null, 15, null);
    }

    public RiseQueryInput(List<RiseQueryDocument> list, Boolean bool, Boolean bool2, Boolean bool3) {
        this.documents = list;
        this.missingDocumentsAllowed = bool;
        this.headless = bool2;
        this.forceSync = bool3;
    }

    public /* synthetic */ RiseQueryInput(List list, Boolean bool, Boolean bool2, Boolean bool3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? Boolean.FALSE : bool, (i2 & 4) != 0 ? Boolean.FALSE : bool2, (i2 & 8) != 0 ? Boolean.FALSE : bool3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiseQueryInput copy$default(RiseQueryInput riseQueryInput, List list, Boolean bool, Boolean bool2, Boolean bool3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = riseQueryInput.documents;
        }
        if ((i2 & 2) != 0) {
            bool = riseQueryInput.missingDocumentsAllowed;
        }
        if ((i2 & 4) != 0) {
            bool2 = riseQueryInput.headless;
        }
        if ((i2 & 8) != 0) {
            bool3 = riseQueryInput.forceSync;
        }
        return riseQueryInput.copy(list, bool, bool2, bool3);
    }

    public final List<RiseQueryDocument> component1() {
        return this.documents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getMissingDocumentsAllowed() {
        return this.missingDocumentsAllowed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHeadless() {
        return this.headless;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getForceSync() {
        return this.forceSync;
    }

    public final RiseQueryInput copy(List<RiseQueryDocument> documents, Boolean missingDocumentsAllowed, Boolean headless, Boolean forceSync) {
        return new RiseQueryInput(documents, missingDocumentsAllowed, headless, forceSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiseQueryInput)) {
            return false;
        }
        RiseQueryInput riseQueryInput = (RiseQueryInput) other;
        return Intrinsics.areEqual(this.documents, riseQueryInput.documents) && Intrinsics.areEqual(this.missingDocumentsAllowed, riseQueryInput.missingDocumentsAllowed) && Intrinsics.areEqual(this.headless, riseQueryInput.headless) && Intrinsics.areEqual(this.forceSync, riseQueryInput.forceSync);
    }

    public final List<RiseQueryDocument> getDocuments() {
        return this.documents;
    }

    public final Boolean getForceSync() {
        return this.forceSync;
    }

    public final Boolean getHeadless() {
        return this.headless;
    }

    public final Boolean getMissingDocumentsAllowed() {
        return this.missingDocumentsAllowed;
    }

    public int hashCode() {
        List<RiseQueryDocument> list = this.documents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.missingDocumentsAllowed;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.headless;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.forceSync;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "RiseQueryInput(documents=" + this.documents + ", missingDocumentsAllowed=" + this.missingDocumentsAllowed + ", headless=" + this.headless + ", forceSync=" + this.forceSync + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

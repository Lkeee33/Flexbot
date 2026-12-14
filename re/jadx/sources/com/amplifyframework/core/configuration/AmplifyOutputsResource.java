package com.amplifyframework.core.configuration;

import androidx.annotation.RawRes;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: AmplifyOutputs.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/core/configuration/AmplifyOutputsResource;", "Lcom/amplifyframework/core/configuration/AmplifyOutputs;", "resourceId", "", "<init>", "(I)V", "getResourceId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AmplifyOutputsResource implements AmplifyOutputs {
    private final int resourceId;

    public AmplifyOutputsResource(@RawRes int i2) {
        this.resourceId = i2;
    }

    public static /* synthetic */ AmplifyOutputsResource copy$default(AmplifyOutputsResource amplifyOutputsResource, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = amplifyOutputsResource.resourceId;
        }
        return amplifyOutputsResource.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getResourceId() {
        return this.resourceId;
    }

    public final AmplifyOutputsResource copy(@RawRes int resourceId) {
        return new AmplifyOutputsResource(resourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AmplifyOutputsResource) && this.resourceId == ((AmplifyOutputsResource) other).resourceId;
    }

    public final int getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        return Integer.hashCode(this.resourceId);
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.resourceId, "AmplifyOutputsResource(resourceId=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

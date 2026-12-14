package com.microblink.core.resources;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.microblink.blinkid.core.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class ResourceCheckResult {
    public final String actualHash;
    public final String expectedHash;
    public final String fileName;

    public ResourceCheckResult(String fileName, String expectedHash, String actualHash) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(expectedHash, "expectedHash");
        Intrinsics.checkNotNullParameter(actualHash, "actualHash");
        this.fileName = fileName;
        this.expectedHash = expectedHash;
        this.actualHash = actualHash;
    }

    public static ResourceCheckResult copy$default(ResourceCheckResult resourceCheckResult, String fileName, String expectedHash, String actualHash, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fileName = resourceCheckResult.fileName;
        }
        if ((i2 & 2) != 0) {
            expectedHash = resourceCheckResult.expectedHash;
        }
        if ((i2 & 4) != 0) {
            actualHash = resourceCheckResult.actualHash;
        }
        resourceCheckResult.getClass();
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(expectedHash, "expectedHash");
        Intrinsics.checkNotNullParameter(actualHash, "actualHash");
        return new ResourceCheckResult(fileName, expectedHash, actualHash);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceCheckResult)) {
            return false;
        }
        ResourceCheckResult resourceCheckResult = (ResourceCheckResult) obj;
        return Intrinsics.areEqual(this.fileName, resourceCheckResult.fileName) && Intrinsics.areEqual(this.expectedHash, resourceCheckResult.expectedHash) && Intrinsics.areEqual(this.actualHash, resourceCheckResult.actualHash);
    }

    public final int hashCode() {
        return this.actualHash.hashCode() + a.a(this.expectedHash, this.fileName.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceCheckResult(fileName=");
        sb.append(this.fileName);
        sb.append(", expectedHash=");
        sb.append(this.expectedHash);
        sb.append(", actualHash=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.actualHash, sb);
    }
}

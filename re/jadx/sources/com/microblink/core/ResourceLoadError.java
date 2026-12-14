package com.microblink.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class ResourceLoadError {
    public final String description;
    public final ResourceLoadResult loadResult;

    public ResourceLoadError(String description, ResourceLoadResult loadResult) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        this.description = description;
        this.loadResult = loadResult;
    }

    public static ResourceLoadError copy$default(ResourceLoadError resourceLoadError, String description, ResourceLoadResult loadResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            description = resourceLoadError.description;
        }
        if ((i2 & 2) != 0) {
            loadResult = resourceLoadError.loadResult;
        }
        resourceLoadError.getClass();
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        return new ResourceLoadError(description, loadResult);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceLoadError)) {
            return false;
        }
        ResourceLoadError resourceLoadError = (ResourceLoadError) obj;
        return Intrinsics.areEqual(this.description, resourceLoadError.description) && this.loadResult == resourceLoadError.loadResult;
    }

    public final int hashCode() {
        return this.loadResult.hashCode() + (this.description.hashCode() * 31);
    }

    public final String toString() {
        return "ResourceLoadError(description=" + this.description + ", loadResult=" + this.loadResult + ')';
    }
}

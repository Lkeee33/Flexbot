package com.microblink.core;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/microblink/core/SdkInitError;", "", "<init>", "()V", "LicenseError", "MemoryReserveError", "ResourceLoadErrors", "Lcom/microblink/core/SdkInitError$LicenseError;", "Lcom/microblink/core/SdkInitError$MemoryReserveError;", "Lcom/microblink/core/SdkInitError$ResourceLoadErrors;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SdkInitError {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/microblink/core/SdkInitError$LicenseError;", "Lcom/microblink/core/SdkInitError;", "<init>", "()V", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class LicenseError extends SdkInitError {
        public static final LicenseError INSTANCE = new LicenseError();

        private LicenseError() {
            super(0);
        }

        @Override // com.microblink.core.SdkInitError
        public final String describe() {
            return "The license key doesn't have the rights to unlock the SDK.";
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LicenseError);
        }

        public final int hashCode() {
            return -145815983;
        }

        public final String toString() {
            return "LicenseError";
        }
    }

    public static final class MemoryReserveError extends SdkInitError {
        public final long minRequiredMemory;

        public MemoryReserveError(long j2) {
            super(0);
            this.minRequiredMemory = j2;
        }

        public static MemoryReserveError copy$default(MemoryReserveError memoryReserveError, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = memoryReserveError.minRequiredMemory;
            }
            memoryReserveError.getClass();
            return new MemoryReserveError(j2);
        }

        @Override // com.microblink.core.SdkInitError
        public final String describe() {
            return "Failed to reserve required amount of memory for processing. Minimum required bytes: " + this.minRequiredMemory;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MemoryReserveError) && this.minRequiredMemory == ((MemoryReserveError) obj).minRequiredMemory;
        }

        public final int hashCode() {
            return Long.hashCode(this.minRequiredMemory);
        }

        public final String toString() {
            return BackEventCompat$$ExternalSyntheticOutline3.m(new StringBuilder("MemoryReserveError(minRequiredMemory="), this.minRequiredMemory, ')');
        }
    }

    public static final class ResourceLoadErrors extends SdkInitError {
        public final ArrayList<ResourceLoadError> errorEntries;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResourceLoadErrors(ArrayList<ResourceLoadError> errorEntries) {
            super(0);
            Intrinsics.checkNotNullParameter(errorEntries, "errorEntries");
            this.errorEntries = errorEntries;
        }

        public static ResourceLoadErrors copy$default(ResourceLoadErrors resourceLoadErrors, ArrayList errorEntries, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorEntries = resourceLoadErrors.errorEntries;
            }
            resourceLoadErrors.getClass();
            Intrinsics.checkNotNullParameter(errorEntries, "errorEntries");
            return new ResourceLoadErrors(errorEntries);
        }

        @Override // com.microblink.core.SdkInitError
        public final String describe() {
            StringBuilder sb = new StringBuilder("Failed to load required resource files:\n");
            ArrayList<ResourceLoadError> arrayList = this.errorEntries;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ResourceLoadError resourceLoadError = arrayList.get(i2);
                i2++;
                ResourceLoadError resourceLoadError2 = resourceLoadError;
                sb.append(resourceLoadError2.description);
                sb.append(' ');
                sb.append(resourceLoadError2.loadResult.name());
                sb.append('\n');
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResourceLoadErrors) && Intrinsics.areEqual(this.errorEntries, ((ResourceLoadErrors) obj).errorEntries);
        }

        public final int hashCode() {
            return this.errorEntries.hashCode();
        }

        public final String toString() {
            return "ResourceLoadErrors(errorEntries=" + this.errorEntries + ')';
        }
    }

    private SdkInitError() {
    }

    public /* synthetic */ SdkInitError(int i2) {
        this();
    }

    public abstract String describe();
}

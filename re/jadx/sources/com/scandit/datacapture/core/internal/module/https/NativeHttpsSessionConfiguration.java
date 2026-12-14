package com.scandit.datacapture.core.internal.module.https;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeHttpsSessionConfiguration {
    final boolean allowsCellularAccess;
    final int timeoutInterval;

    public NativeHttpsSessionConfiguration(int i2, boolean z2) {
        this.timeoutInterval = i2;
        this.allowsCellularAccess = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeHttpsSessionConfiguration)) {
            return false;
        }
        NativeHttpsSessionConfiguration nativeHttpsSessionConfiguration = (NativeHttpsSessionConfiguration) obj;
        return this.timeoutInterval == nativeHttpsSessionConfiguration.timeoutInterval && this.allowsCellularAccess == nativeHttpsSessionConfiguration.allowsCellularAccess;
    }

    public boolean getAllowsCellularAccess() {
        return this.allowsCellularAccess;
    }

    public int getTimeoutInterval() {
        return this.timeoutInterval;
    }

    public int hashCode() {
        return ((this.timeoutInterval + ErrorCode.SYNC_EES) * 31) + (this.allowsCellularAccess ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeHttpsSessionConfiguration{timeoutInterval=");
        sb.append(this.timeoutInterval);
        sb.append(",allowsCellularAccess=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.allowsCellularAccess, VectorFormat.DEFAULT_SUFFIX);
    }
}

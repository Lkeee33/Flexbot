package com.google.android.datatransport.runtime;

import a.G$$ExternalSyntheticOutline0;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.Priority;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TransportContext {

    public static abstract class Builder {
        public abstract AutoValue_TransportContext.Builder setBackendName(String str);
    }

    public static Builder builder() {
        AutoValue_TransportContext.Builder builder = new AutoValue_TransportContext.Builder();
        builder.setPriority(Priority.DEFAULT);
        return builder;
    }

    public abstract String getBackendName();

    @Nullable
    public abstract byte[] getExtras();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract Priority getPriority();

    public final String toString() {
        String backendName = getBackendName();
        Priority priority = getPriority();
        String strEncodeToString = getExtras() == null ? "" : Base64.encodeToString(getExtras(), 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(backendName);
        sb.append(", ");
        sb.append(priority);
        sb.append(", ");
        return G$$ExternalSyntheticOutline0.m(sb, strEncodeToString, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

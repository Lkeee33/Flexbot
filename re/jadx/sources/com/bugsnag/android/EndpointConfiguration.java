package com.bugsnag.android;

/* JADX INFO: compiled from: EndpointConfiguration.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/EndpointConfiguration;", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EndpointConfiguration {
    public final String notify;
    public final String sessions;

    public EndpointConfiguration() {
        this("https://notify.bugsnag.com", "https://sessions.bugsnag.com");
    }

    public EndpointConfiguration(String str, String str2) {
        this.notify = str;
        this.sessions = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(EndpointConfiguration.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bugsnag.android.EndpointConfiguration");
        EndpointConfiguration endpointConfiguration = (EndpointConfiguration) obj;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.notify, endpointConfiguration.notify) && kotlin.jvm.internal.Intrinsics.areEqual(this.sessions, endpointConfiguration.sessions);
    }

    public final int hashCode() {
        return this.sessions.hashCode() + (this.notify.hashCode() * 31);
    }
}

package com.amplifyframework.auth;

import androidx.core.util.ObjectsCompat;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: AuthSession.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/amplifyframework/auth/AuthSession;", "", "isSignedIn", "", "<init>", "(Z)V", "()Z", "hashCode", "", "equals", "other", "toString", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class AuthSession {
    private final boolean isSignedIn;

    public AuthSession(boolean z2) {
        this.isSignedIn = z2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amplifyframework.auth.AuthSession");
        return getIsSignedIn() == ((AuthSession) other).getIsSignedIn();
    }

    public int hashCode() {
        return ObjectsCompat.hash(Boolean.valueOf(getIsSignedIn()));
    }

    /* JADX INFO: renamed from: isSignedIn, reason: from getter */
    public boolean getIsSignedIn() {
        return this.isSignedIn;
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("AuthSession{isSignedIn=", VectorFormat.DEFAULT_SUFFIX, getIsSignedIn());
    }
}

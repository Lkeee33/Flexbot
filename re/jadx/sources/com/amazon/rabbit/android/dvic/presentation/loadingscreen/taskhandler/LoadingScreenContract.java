package com.amazon.rabbit.android.dvic.presentation.loadingscreen.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingScreenContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenContract;", "", "blocking", "", "<init>", "(Ljava/lang/Boolean;)V", "getBlocking", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/taskhandler/LoadingScreenContract;", "equals", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingScreenContract {
    public static final int $stable = 0;
    private final Boolean blocking;

    public LoadingScreenContract(Boolean bool) {
        this.blocking = bool;
    }

    public static /* synthetic */ LoadingScreenContract copy$default(LoadingScreenContract loadingScreenContract, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = loadingScreenContract.blocking;
        }
        return loadingScreenContract.copy(bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getBlocking() {
        return this.blocking;
    }

    public final LoadingScreenContract copy(Boolean blocking) {
        return new LoadingScreenContract(blocking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoadingScreenContract) && Intrinsics.areEqual(this.blocking, ((LoadingScreenContract) other).blocking);
    }

    public final Boolean getBlocking() {
        return this.blocking;
    }

    public int hashCode() {
        Boolean bool = this.blocking;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "LoadingScreenContract(blocking=" + this.blocking + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

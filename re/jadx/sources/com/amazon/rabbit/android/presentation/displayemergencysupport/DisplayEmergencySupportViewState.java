package com.amazon.rabbit.android.presentation.displayemergencysupport;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayEmergencySupportInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displayemergencysupport/DisplayEmergencySupportViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/presentation/displayemergencysupport/DisplayEmergencySupportViewState$Setup;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayEmergencySupportViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DisplayEmergencySupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displayemergencysupport/DisplayEmergencySupportViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/displayemergencysupport/DisplayEmergencySupportViewState;", "launchSource", "", "<init>", "(Ljava/lang/String;)V", "getLaunchSource", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DisplayEmergencySupportViewState {
        public static final int $stable = 0;
        private final String launchSource;

        public Setup(String str) {
            super(null);
            this.launchSource = str;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.launchSource;
            }
            return setup.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLaunchSource() {
            return this.launchSource;
        }

        public final Setup copy(String launchSource) {
            return new Setup(launchSource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.launchSource, ((Setup) other).launchSource);
        }

        public final String getLaunchSource() {
            return this.launchSource;
        }

        public int hashCode() {
            String str = this.launchSource;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Setup(launchSource=", this.launchSource, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DisplayEmergencySupportViewState() {
    }

    public /* synthetic */ DisplayEmergencySupportViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.data.deviceeligibility;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IneligibleCheckBlock.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType;", "", "warningTime", "", "<init>", "(Ljava/lang/String;)V", "getWarningTime", "()Ljava/lang/String;", "Manufacturer", ExifInterface.TAG_MODEL, "Ram", "Os", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Manufacturer;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Model;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Os;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Ram;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IneligibilityType {
    public static final int $stable = 0;
    private final String warningTime;

    /* JADX INFO: compiled from: IneligibleCheckBlock.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Manufacturer;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType;", "warningTime", "", "<init>", "(Ljava/lang/String;)V", "getWarningTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Manufacturer extends IneligibilityType {
        public static final int $stable = 0;
        private final String warningTime;

        public Manufacturer(String str) {
            super(str, null);
            this.warningTime = str;
        }

        public static /* synthetic */ Manufacturer copy$default(Manufacturer manufacturer, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = manufacturer.warningTime;
            }
            return manufacturer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWarningTime() {
            return this.warningTime;
        }

        public final Manufacturer copy(String warningTime) {
            return new Manufacturer(warningTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Manufacturer) && Intrinsics.areEqual(this.warningTime, ((Manufacturer) other).warningTime);
        }

        @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityType
        public String getWarningTime() {
            return this.warningTime;
        }

        public int hashCode() {
            String str = this.warningTime;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Manufacturer(warningTime=", this.warningTime, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: IneligibleCheckBlock.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Model;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType;", "warningTime", "", "<init>", "(Ljava/lang/String;)V", "getWarningTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model extends IneligibilityType {
        public static final int $stable = 0;
        private final String warningTime;

        public Model(String str) {
            super(str, null);
            this.warningTime = str;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = model.warningTime;
            }
            return model.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWarningTime() {
            return this.warningTime;
        }

        public final Model copy(String warningTime) {
            return new Model(warningTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.warningTime, ((Model) other).warningTime);
        }

        @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityType
        public String getWarningTime() {
            return this.warningTime;
        }

        public int hashCode() {
            String str = this.warningTime;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Model(warningTime=", this.warningTime, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: IneligibleCheckBlock.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Os;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType;", "warningTime", "", "minVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getWarningTime", "()Ljava/lang/String;", "getMinVersion", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Os extends IneligibilityType {
        public static final int $stable = 0;
        private final String minVersion;
        private final String warningTime;

        public Os(String str, String str2) {
            super(str, null);
            this.warningTime = str;
            this.minVersion = str2;
        }

        public static /* synthetic */ Os copy$default(Os os, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = os.warningTime;
            }
            if ((i2 & 2) != 0) {
                str2 = os.minVersion;
            }
            return os.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWarningTime() {
            return this.warningTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMinVersion() {
            return this.minVersion;
        }

        public final Os copy(String warningTime, String minVersion) {
            return new Os(warningTime, minVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Os)) {
                return false;
            }
            Os os = (Os) other;
            return Intrinsics.areEqual(this.warningTime, os.warningTime) && Intrinsics.areEqual(this.minVersion, os.minVersion);
        }

        public final String getMinVersion() {
            return this.minVersion;
        }

        @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityType
        public String getWarningTime() {
            return this.warningTime;
        }

        public int hashCode() {
            String str = this.warningTime;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.minVersion;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Os(warningTime=", this.warningTime, ", minVersion=", this.minVersion, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: IneligibleCheckBlock.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType$Ram;", "Lcom/amazon/rabbit/android/data/deviceeligibility/IneligibilityType;", "warningTime", "", "<init>", "(Ljava/lang/String;)V", "getWarningTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ram extends IneligibilityType {
        public static final int $stable = 0;
        private final String warningTime;

        public Ram(String str) {
            super(str, null);
            this.warningTime = str;
        }

        public static /* synthetic */ Ram copy$default(Ram ram, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = ram.warningTime;
            }
            return ram.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWarningTime() {
            return this.warningTime;
        }

        public final Ram copy(String warningTime) {
            return new Ram(warningTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ram) && Intrinsics.areEqual(this.warningTime, ((Ram) other).warningTime);
        }

        @Override // com.amazon.rabbit.android.data.deviceeligibility.IneligibilityType
        public String getWarningTime() {
            return this.warningTime;
        }

        public int hashCode() {
            String str = this.warningTime;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Ram(warningTime=", this.warningTime, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private IneligibilityType(String str) {
        this.warningTime = str;
    }

    public /* synthetic */ IneligibilityType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getWarningTime() {
        return this.warningTime;
    }
}

package com.withpersona.sdk2.inquiry.governmentid;

import a.B$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.material.ColorsKt$$ExternalSyntheticLambda0;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.withpersona.sdk2.camera.AutoCaptureRuleSet;
import com.withpersona.sdk2.inquiry.governmentid.network.IdClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: IdConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig;", "Landroid/os/Parcelable;", "IdSideConfig", "AutoCaptureConfig", "ManualCaptureConfig", "Side", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdConfig implements Parcelable {
    public static final Parcelable.Creator<IdConfig> CREATOR = new Creator();
    public final IdIcon icon;
    public final String idClassKey;
    public final List<IdPart> parts;
    public final List<IdSideConfig> sideConfigs;
    public final IdClass type;

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig$AutoCaptureConfig;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AutoCaptureConfig implements Parcelable {
        public static final Parcelable.Creator<AutoCaptureConfig> CREATOR = new Creator();
        public final AutoCaptureRuleSet ruleSet;

        /* JADX INFO: compiled from: IdConfig.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AutoCaptureConfig> {
            @Override // android.os.Parcelable.Creator
            public final AutoCaptureConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AutoCaptureConfig((AutoCaptureRuleSet) parcel.readParcelable(AutoCaptureConfig.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final AutoCaptureConfig[] newArray(int i2) {
                return new AutoCaptureConfig[i2];
            }
        }

        public AutoCaptureConfig() {
            this(0);
        }

        public /* synthetic */ AutoCaptureConfig(int i2) {
            this(new AutoCaptureRuleSet(0));
        }

        public AutoCaptureConfig(AutoCaptureRuleSet ruleSet) {
            Intrinsics.checkNotNullParameter(ruleSet, "ruleSet");
            this.ruleSet = ruleSet;
        }

        public static AutoCaptureConfig copy$default(AutoCaptureConfig autoCaptureConfig, AutoCaptureRuleSet ruleSet, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ruleSet = autoCaptureConfig.ruleSet;
            }
            autoCaptureConfig.getClass();
            Intrinsics.checkNotNullParameter(ruleSet, "ruleSet");
            return new AutoCaptureConfig(ruleSet);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AutoCaptureConfig) && Intrinsics.areEqual(this.ruleSet, ((AutoCaptureConfig) obj).ruleSet);
        }

        public final int hashCode() {
            return this.ruleSet.rules.hashCode();
        }

        public final String toString() {
            return "AutoCaptureConfig(ruleSet=" + this.ruleSet + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.ruleSet, i2);
        }
    }

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IdConfig> {
        @Override // android.os.Parcelable.Creator
        public final IdConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            IdIcon idIconValueOf = IdIcon.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            int iM2 = 0;
            while (iM2 != i2) {
                iM2 = EesSyncManager$$ExternalSyntheticLambda0.m(IdSideConfig.CREATOR, parcel, arrayList, iM2, 1);
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            while (iM != i3) {
                iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(IdConfig.class, parcel, arrayList2, iM, 1);
            }
            return new IdConfig(string, idIconValueOf, arrayList, arrayList2, IdClass.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final IdConfig[] newArray(int i2) {
            return new IdConfig[i2];
        }
    }

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig$IdSideConfig;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IdSideConfig implements Parcelable {
        public static final Parcelable.Creator<IdSideConfig> CREATOR = new Creator();
        public final AutoCaptureConfig autoCaptureConfig;
        public final ManualCaptureConfig manualCaptureConfig;
        public final Screen.Overlay overlay;
        public final Side side;
        public final String sideKey;

        /* JADX INFO: compiled from: IdConfig.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IdSideConfig> {
            @Override // android.os.Parcelable.Creator
            public final IdSideConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IdSideConfig(parcel.readString(), Side.valueOf(parcel.readString()), (Screen.Overlay) parcel.readParcelable(IdSideConfig.class.getClassLoader()), AutoCaptureConfig.CREATOR.createFromParcel(parcel), ManualCaptureConfig.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final IdSideConfig[] newArray(int i2) {
                return new IdSideConfig[i2];
            }
        }

        public IdSideConfig(String sideKey, Side side, Screen.Overlay overlay, AutoCaptureConfig autoCaptureConfig, ManualCaptureConfig manualCaptureConfig) {
            Intrinsics.checkNotNullParameter(sideKey, "sideKey");
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            Intrinsics.checkNotNullParameter(autoCaptureConfig, "autoCaptureConfig");
            Intrinsics.checkNotNullParameter(manualCaptureConfig, "manualCaptureConfig");
            this.sideKey = sideKey;
            this.side = side;
            this.overlay = overlay;
            this.autoCaptureConfig = autoCaptureConfig;
            this.manualCaptureConfig = manualCaptureConfig;
        }

        public static IdSideConfig copy$default(IdSideConfig idSideConfig, String sideKey, Side side, Screen.Overlay overlay, AutoCaptureConfig autoCaptureConfig, ManualCaptureConfig manualCaptureConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sideKey = idSideConfig.sideKey;
            }
            if ((i2 & 2) != 0) {
                side = idSideConfig.side;
            }
            if ((i2 & 4) != 0) {
                overlay = idSideConfig.overlay;
            }
            if ((i2 & 8) != 0) {
                autoCaptureConfig = idSideConfig.autoCaptureConfig;
            }
            if ((i2 & 16) != 0) {
                manualCaptureConfig = idSideConfig.manualCaptureConfig;
            }
            ManualCaptureConfig manualCaptureConfig2 = manualCaptureConfig;
            idSideConfig.getClass();
            Intrinsics.checkNotNullParameter(sideKey, "sideKey");
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            Intrinsics.checkNotNullParameter(autoCaptureConfig, "autoCaptureConfig");
            Intrinsics.checkNotNullParameter(manualCaptureConfig2, "manualCaptureConfig");
            Screen.Overlay overlay2 = overlay;
            return new IdSideConfig(sideKey, side, overlay2, autoCaptureConfig, manualCaptureConfig2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IdSideConfig)) {
                return false;
            }
            IdSideConfig idSideConfig = (IdSideConfig) obj;
            return Intrinsics.areEqual(this.sideKey, idSideConfig.sideKey) && this.side == idSideConfig.side && Intrinsics.areEqual(this.overlay, idSideConfig.overlay) && Intrinsics.areEqual(this.autoCaptureConfig, idSideConfig.autoCaptureConfig) && Intrinsics.areEqual(this.manualCaptureConfig, idSideConfig.manualCaptureConfig);
        }

        public final int hashCode() {
            return this.manualCaptureConfig.hashCode() + ((this.autoCaptureConfig.hashCode() + ((this.overlay.hashCode() + ((this.side.hashCode() + (this.sideKey.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "IdSideConfig(sideKey=" + this.sideKey + ", side=" + this.side + ", overlay=" + this.overlay + ", autoCaptureConfig=" + this.autoCaptureConfig + ", manualCaptureConfig=" + this.manualCaptureConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sideKey);
            dest.writeString(this.side.name());
            dest.writeParcelable(this.overlay, i2);
            this.autoCaptureConfig.writeToParcel(dest, i2);
            this.manualCaptureConfig.writeToParcel(dest, i2);
        }
    }

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig$ManualCaptureConfig;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManualCaptureConfig implements Parcelable {
        public static final Parcelable.Creator<ManualCaptureConfig> CREATOR = new Creator();
        public final long delayMs;
        public final boolean isEnabled;

        /* JADX INFO: compiled from: IdConfig.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ManualCaptureConfig> {
            @Override // android.os.Parcelable.Creator
            public final ManualCaptureConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ManualCaptureConfig(parcel.readInt() != 0, parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final ManualCaptureConfig[] newArray(int i2) {
                return new ManualCaptureConfig[i2];
            }
        }

        public ManualCaptureConfig(boolean z2, long j2) {
            this.isEnabled = z2;
            this.delayMs = j2;
        }

        public static ManualCaptureConfig copy$default(ManualCaptureConfig manualCaptureConfig, boolean z2, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = manualCaptureConfig.isEnabled;
            }
            if ((i2 & 2) != 0) {
                j2 = manualCaptureConfig.delayMs;
            }
            manualCaptureConfig.getClass();
            return new ManualCaptureConfig(z2, j2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ManualCaptureConfig)) {
                return false;
            }
            ManualCaptureConfig manualCaptureConfig = (ManualCaptureConfig) obj;
            return this.isEnabled == manualCaptureConfig.isEnabled && this.delayMs == manualCaptureConfig.delayMs;
        }

        public final int hashCode() {
            return Long.hashCode(this.delayMs) + (Boolean.hashCode(this.isEnabled) * 31);
        }

        public final String toString() {
            return "ManualCaptureConfig(isEnabled=" + this.isEnabled + ", delayMs=" + this.delayMs + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.isEnabled ? 1 : 0);
            dest.writeLong(this.delayMs);
        }
    }

    /* JADX INFO: compiled from: IdConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig$Side;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Front", "Back", "FrontOrBack", "BarcodePdf417", "PassportSignature", "Companion", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Side {
        Front("front"),
        Back(LicensePlateEnrollmentMetrics.ACTION_SOURCE_BACK),
        FrontOrBack("front_or_back"),
        BarcodePdf417("barcode_pdf417"),
        PassportSignature("passport_signature");

        private final String key;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(0);
        private static final Lazy<Map<String, Side>> sideKeyToSide$delegate = LazyKt.lazy(new ColorsKt$$ExternalSyntheticLambda0(11));

        /* JADX INFO: compiled from: IdConfig.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig$Side$Companion;", "", "<init>", "()V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }

        Side(String str) {
            this.key = str;
        }

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map sideKeyToSide_delegate$lambda$1() {
            Side[] sideArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(sideArrValues.length), 16));
            for (Side side : sideArrValues) {
                linkedHashMap.put(side.key, side);
            }
            return linkedHashMap;
        }

        public final String getKey() {
            return this.key;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IdConfig(String idClassKey, IdIcon icon, List<IdSideConfig> sideConfigs, List<? extends IdPart> parts, IdClass type) {
        Intrinsics.checkNotNullParameter(idClassKey, "idClassKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(sideConfigs, "sideConfigs");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(type, "type");
        this.idClassKey = idClassKey;
        this.icon = icon;
        this.sideConfigs = sideConfigs;
        this.parts = parts;
        this.type = type;
    }

    public static IdConfig copy$default(IdConfig idConfig, String idClassKey, IdIcon icon, List sideConfigs, List parts, IdClass idClass, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            idClassKey = idConfig.idClassKey;
        }
        if ((i2 & 2) != 0) {
            icon = idConfig.icon;
        }
        if ((i2 & 4) != 0) {
            sideConfigs = idConfig.sideConfigs;
        }
        if ((i2 & 8) != 0) {
            parts = idConfig.parts;
        }
        if ((i2 & 16) != 0) {
            idClass = idConfig.type;
        }
        IdClass type = idClass;
        idConfig.getClass();
        Intrinsics.checkNotNullParameter(idClassKey, "idClassKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(sideConfigs, "sideConfigs");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(type, "type");
        List list = sideConfigs;
        return new IdConfig(idClassKey, icon, list, parts, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdConfig)) {
            return false;
        }
        IdConfig idConfig = (IdConfig) obj;
        return Intrinsics.areEqual(this.idClassKey, idConfig.idClassKey) && this.icon == idConfig.icon && Intrinsics.areEqual(this.sideConfigs, idConfig.sideConfigs) && Intrinsics.areEqual(this.parts, idConfig.parts) && this.type == idConfig.type;
    }

    public final IdSideConfig getSideConfig(Side side) {
        Intrinsics.checkNotNullParameter(side, "side");
        for (IdSideConfig idSideConfig : this.sideConfigs) {
            if (idSideConfig.side == side) {
                return idSideConfig;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int hashCode() {
        return this.type.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.icon.hashCode() + (this.idClassKey.hashCode() * 31)) * 31, 31, this.sideConfigs), 31, this.parts);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IdConfig(idClassKey=");
        sb.append(this.idClassKey);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", sideConfigs=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, this.sideConfigs, ", parts=", this.parts, ", type=");
        sb.append(this.type);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.idClassKey);
        dest.writeString(this.icon.name());
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.sideConfigs, dest);
        while (itM.hasNext()) {
            ((IdSideConfig) itM.next()).writeToParcel(dest, i2);
        }
        Iterator itM2 = EnforcementSummary$$ExternalSyntheticOutline0.m(this.parts, dest);
        while (itM2.hasNext()) {
            dest.writeParcelable((Parcelable) itM2.next(), i2);
        }
        dest.writeString(this.type.name());
    }
}

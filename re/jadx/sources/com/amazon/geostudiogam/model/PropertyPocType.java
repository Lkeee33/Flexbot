package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PropertyPocType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \r2\u00020\u0001:\u0006\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "LeasingOffice", "PropertyManager", "Reception", "Security", "SdkUnknown", "Companion", "Lcom/amazon/geostudiogam/model/PropertyPocType$LeasingOffice;", "Lcom/amazon/geostudiogam/model/PropertyPocType$PropertyManager;", "Lcom/amazon/geostudiogam/model/PropertyPocType$Reception;", "Lcom/amazon/geostudiogam/model/PropertyPocType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/PropertyPocType$Security;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PropertyPocType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<PropertyPocType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new PropertyPocType[]{LeasingOffice.INSTANCE, PropertyManager.INSTANCE, Reception.INSTANCE, Security.INSTANCE});

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "value", "", "values", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PropertyPocType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -802476369:
                    if (value.equals("RECEPTION")) {
                        return Reception.INSTANCE;
                    }
                    break;
                case -479499485:
                    if (value.equals("PROPERTY_MANAGER")) {
                        return PropertyManager.INSTANCE;
                    }
                    break;
                case 1658995588:
                    if (value.equals("LEASING_OFFICE")) {
                        return LeasingOffice.INSTANCE;
                    }
                    break;
                case 1731749696:
                    if (value.equals("SECURITY")) {
                        return Security.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }

        public final List<PropertyPocType> values() {
            return PropertyPocType.values;
        }
    }

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$LeasingOffice;", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LeasingOffice extends PropertyPocType {
        public static final LeasingOffice INSTANCE = new LeasingOffice();
        private static final String value = "LEASING_OFFICE";

        private LeasingOffice() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.PropertyPocType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LeasingOffice";
        }
    }

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$PropertyManager;", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PropertyManager extends PropertyPocType {
        public static final PropertyManager INSTANCE = new PropertyManager();
        private static final String value = "PROPERTY_MANAGER";

        private PropertyManager() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.PropertyPocType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "PropertyManager";
        }
    }

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$Reception;", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Reception extends PropertyPocType {
        public static final Reception INSTANCE = new Reception();
        private static final String value = "RECEPTION";

        private Reception() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.PropertyPocType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Reception";
        }
    }

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SdkUnknown extends PropertyPocType {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ SdkUnknown copy$default(SdkUnknown sdkUnknown, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sdkUnknown.value;
            }
            return sdkUnknown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final SdkUnknown copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) other).value);
        }

        @Override // com.amazon.geostudiogam.model.PropertyPocType
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SdkUnknown(", getValue(), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PropertyPocType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/PropertyPocType$Security;", "Lcom/amazon/geostudiogam/model/PropertyPocType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Security extends PropertyPocType {
        public static final Security INSTANCE = new Security();
        private static final String value = "SECURITY";

        private Security() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.PropertyPocType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Security";
        }
    }

    private PropertyPocType() {
    }

    public /* synthetic */ PropertyPocType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getValue();
}

package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeType.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00142\u00020\u0001:\r\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\f\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "Building", "Campus", "City", "Country", "Customer", "Sdpp", "Subcampus", "Unit", "UnmappedUnit", "UnmappedUnitLg", "UnmappedUnitOlg", "SdkUnknown", "Companion", "Lcom/amazon/geostudiogam/model/NodeType$Building;", "Lcom/amazon/geostudiogam/model/NodeType$Campus;", "Lcom/amazon/geostudiogam/model/NodeType$City;", "Lcom/amazon/geostudiogam/model/NodeType$Country;", "Lcom/amazon/geostudiogam/model/NodeType$Customer;", "Lcom/amazon/geostudiogam/model/NodeType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/NodeType$Sdpp;", "Lcom/amazon/geostudiogam/model/NodeType$Subcampus;", "Lcom/amazon/geostudiogam/model/NodeType$Unit;", "Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnit;", "Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnitLg;", "Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnitOlg;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NodeType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<NodeType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new NodeType[]{Building.INSTANCE, Campus.INSTANCE, City.INSTANCE, Country.INSTANCE, Customer.INSTANCE, Sdpp.INSTANCE, Subcampus.INSTANCE, Unit.INSTANCE, UnmappedUnit.INSTANCE, UnmappedUnitLg.INSTANCE, UnmappedUnitOlg.INSTANCE});

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Building;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Building extends NodeType {
        public static final Building INSTANCE = new Building();
        private static final String value = "BUILDING";

        private Building() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Building";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Campus;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Campus extends NodeType {
        public static final Campus INSTANCE = new Campus();
        private static final String value = "CAMPUS";

        private Campus() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Campus";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$City;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class City extends NodeType {
        public static final City INSTANCE = new City();
        private static final String value = "CITY";

        private City() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "City";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geostudiogam/model/NodeType;", "value", "", "values", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final NodeType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1803583773:
                    if (value.equals("UNMAPPED_UNIT_LG")) {
                        return UnmappedUnitLg.INSTANCE;
                    }
                    break;
                case -1453585665:
                    if (value.equals("SUBCAMPUS")) {
                        return Subcampus.INSTANCE;
                    }
                    break;
                case -648019276:
                    if (value.equals("BUILDING")) {
                        return Building.INSTANCE;
                    }
                    break;
                case -531903529:
                    if (value.equals("UNMAPPED_UNIT")) {
                        return UnmappedUnit.INSTANCE;
                    }
                    break;
                case -76519006:
                    if (value.equals("UNMAPPED_UNIT_OLG")) {
                        return UnmappedUnitOlg.INSTANCE;
                    }
                    break;
                case 2068843:
                    if (value.equals("CITY")) {
                        return City.INSTANCE;
                    }
                    break;
                case 2540561:
                    if (value.equals("SDPP")) {
                        return Sdpp.INSTANCE;
                    }
                    break;
                case 2609540:
                    if (value.equals("UNIT")) {
                        return Unit.INSTANCE;
                    }
                    break;
                case 1388802014:
                    if (value.equals("CUSTOMER")) {
                        return Customer.INSTANCE;
                    }
                    break;
                case 1675813750:
                    if (value.equals("COUNTRY")) {
                        return Country.INSTANCE;
                    }
                    break;
                case 1980555487:
                    if (value.equals("CAMPUS")) {
                        return Campus.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }

        public final List<NodeType> values() {
            return NodeType.values;
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Country;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Country extends NodeType {
        public static final Country INSTANCE = new Country();
        private static final String value = "COUNTRY";

        private Country() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Country";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Customer;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Customer extends NodeType {
        public static final Customer INSTANCE = new Customer();
        private static final String value = "CUSTOMER";

        private Customer() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Customer";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$SdkUnknown;", "Lcom/amazon/geostudiogam/model/NodeType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SdkUnknown extends NodeType {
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

        @Override // com.amazon.geostudiogam.model.NodeType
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

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Sdpp;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sdpp extends NodeType {
        public static final Sdpp INSTANCE = new Sdpp();
        private static final String value = "SDPP";

        private Sdpp() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Sdpp";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Subcampus;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Subcampus extends NodeType {
        public static final Subcampus INSTANCE = new Subcampus();
        private static final String value = "SUBCAMPUS";

        private Subcampus() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Subcampus";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$Unit;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unit extends NodeType {
        public static final Unit INSTANCE = new Unit();
        private static final String value = "UNIT";

        private Unit() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Unit";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnit;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnmappedUnit extends NodeType {
        public static final UnmappedUnit INSTANCE = new UnmappedUnit();
        private static final String value = "UNMAPPED_UNIT";

        private UnmappedUnit() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "UnmappedUnit";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnitLg;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnmappedUnitLg extends NodeType {
        public static final UnmappedUnitLg INSTANCE = new UnmappedUnitLg();
        private static final String value = "UNMAPPED_UNIT_LG";

        private UnmappedUnitLg() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "UnmappedUnitLg";
        }
    }

    /* JADX INFO: compiled from: NodeType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeType$UnmappedUnitOlg;", "Lcom/amazon/geostudiogam/model/NodeType;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnmappedUnitOlg extends NodeType {
        public static final UnmappedUnitOlg INSTANCE = new UnmappedUnitOlg();
        private static final String value = "UNMAPPED_UNIT_OLG";

        private UnmappedUnitOlg() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.NodeType
        public String getValue() {
            return value;
        }

        public String toString() {
            return "UnmappedUnitOlg";
        }
    }

    private NodeType() {
    }

    public /* synthetic */ NodeType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getValue();
}

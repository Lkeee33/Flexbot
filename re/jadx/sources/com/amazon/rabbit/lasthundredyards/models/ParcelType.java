package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "", "<init>", "()V", "LegacyBox", "LegacyJiffy", "LegacyVdf", "LegacyPolybag", "LegacyPackage", "Box", "Envelope", "PlasticBag", "Folder", "CustomBox", "SmartPac", "Bag", "Pallet", "Unknown", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Bag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Box;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$CustomBox;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Envelope;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Folder;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyBox;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyJiffy;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyPackage;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyPolybag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyVdf;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Pallet;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$PlasticBag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$SmartPac;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Unknown;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ParcelType {

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Bag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Bag extends ParcelType {
        public static final Bag INSTANCE = new Bag();

        private Bag() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Box;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Box extends ParcelType {
        private final ParcelSize size;

        public Box(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ Box copy$default(Box box, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = box.size;
            }
            return box.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final Box copy(ParcelSize size) {
            return new Box(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Box) && this.size == ((Box) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "Box(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$CustomBox;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CustomBox extends ParcelType {
        private final ParcelSize size;

        public CustomBox(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ CustomBox copy$default(CustomBox customBox, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = customBox.size;
            }
            return customBox.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final CustomBox copy(ParcelSize size) {
            return new CustomBox(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomBox) && this.size == ((CustomBox) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "CustomBox(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Envelope;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Envelope extends ParcelType {
        public static final Envelope INSTANCE = new Envelope();

        private Envelope() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Folder;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Folder extends ParcelType {
        public static final Folder INSTANCE = new Folder();

        private Folder() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyBox;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LegacyBox extends ParcelType {
        private final ParcelSize size;

        public LegacyBox(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ LegacyBox copy$default(LegacyBox legacyBox, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = legacyBox.size;
            }
            return legacyBox.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final LegacyBox copy(ParcelSize size) {
            return new LegacyBox(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyBox) && this.size == ((LegacyBox) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "LegacyBox(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyJiffy;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LegacyJiffy extends ParcelType {
        private final ParcelSize size;

        public LegacyJiffy(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ LegacyJiffy copy$default(LegacyJiffy legacyJiffy, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = legacyJiffy.size;
            }
            return legacyJiffy.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final LegacyJiffy copy(ParcelSize size) {
            return new LegacyJiffy(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyJiffy) && this.size == ((LegacyJiffy) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "LegacyJiffy(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyPackage;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LegacyPackage extends ParcelType {
        private final ParcelSize size;

        public LegacyPackage(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ LegacyPackage copy$default(LegacyPackage legacyPackage, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = legacyPackage.size;
            }
            return legacyPackage.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final LegacyPackage copy(ParcelSize size) {
            return new LegacyPackage(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyPackage) && this.size == ((LegacyPackage) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "LegacyPackage(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyPolybag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LegacyPolybag extends ParcelType {
        private final ParcelSize size;

        public LegacyPolybag(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ LegacyPolybag copy$default(LegacyPolybag legacyPolybag, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = legacyPolybag.size;
            }
            return legacyPolybag.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final LegacyPolybag copy(ParcelSize size) {
            return new LegacyPolybag(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyPolybag) && this.size == ((LegacyPolybag) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "LegacyPolybag(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$LegacyVdf;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;)V", "getSize", "()Lcom/amazon/rabbit/lasthundredyards/models/ParcelSize;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LegacyVdf extends ParcelType {
        private final ParcelSize size;

        public LegacyVdf(ParcelSize parcelSize) {
            super(null);
            this.size = parcelSize;
        }

        public static /* synthetic */ LegacyVdf copy$default(LegacyVdf legacyVdf, ParcelSize parcelSize, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                parcelSize = legacyVdf.size;
            }
            return legacyVdf.copy(parcelSize);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ParcelSize getSize() {
            return this.size;
        }

        public final LegacyVdf copy(ParcelSize size) {
            return new LegacyVdf(size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LegacyVdf) && this.size == ((LegacyVdf) other).size;
        }

        public final ParcelSize getSize() {
            return this.size;
        }

        public int hashCode() {
            ParcelSize parcelSize = this.size;
            if (parcelSize == null) {
                return 0;
            }
            return parcelSize.hashCode();
        }

        public String toString() {
            return "LegacyVdf(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Pallet;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Pallet extends ParcelType {
        public static final Pallet INSTANCE = new Pallet();

        private Pallet() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$PlasticBag;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PlasticBag extends ParcelType {
        public static final PlasticBag INSTANCE = new PlasticBag();

        private PlasticBag() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$SmartPac;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SmartPac extends ParcelType {
        public static final SmartPac INSTANCE = new SmartPac();

        private SmartPac() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Parcel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelType$Unknown;", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelType;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unknown extends ParcelType {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
            super(null);
        }
    }

    private ParcelType() {
    }

    public /* synthetic */ ParcelType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

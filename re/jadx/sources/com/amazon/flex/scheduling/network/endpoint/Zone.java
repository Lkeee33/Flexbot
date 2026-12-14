package com.amazon.flex.scheduling.network.endpoint;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RegionalUrlProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "", "<init>", "()V", "NorthAmerica", "Europe", "FarEast", "Lcom/amazon/flex/scheduling/network/endpoint/Zone$Europe;", "Lcom/amazon/flex/scheduling/network/endpoint/Zone$FarEast;", "Lcom/amazon/flex/scheduling/network/endpoint/Zone$NorthAmerica;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Zone {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RegionalUrlProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/Zone$Europe;", "Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Europe extends Zone {
        public static final int $stable = 0;
        public static final Europe INSTANCE = new Europe();

        private Europe() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Europe);
        }

        public int hashCode() {
            return 1965714413;
        }

        public String toString() {
            return "Europe";
        }
    }

    /* JADX INFO: compiled from: RegionalUrlProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/Zone$FarEast;", "Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FarEast extends Zone {
        public static final int $stable = 0;
        public static final FarEast INSTANCE = new FarEast();

        private FarEast() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FarEast);
        }

        public int hashCode() {
            return 1121260233;
        }

        public String toString() {
            return "FarEast";
        }
    }

    /* JADX INFO: compiled from: RegionalUrlProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/Zone$NorthAmerica;", "Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NorthAmerica extends Zone {
        public static final int $stable = 0;
        public static final NorthAmerica INSTANCE = new NorthAmerica();

        private NorthAmerica() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NorthAmerica);
        }

        public int hashCode() {
            return 1596391252;
        }

        public String toString() {
            return "NorthAmerica";
        }
    }

    private Zone() {
    }

    public /* synthetic */ Zone(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

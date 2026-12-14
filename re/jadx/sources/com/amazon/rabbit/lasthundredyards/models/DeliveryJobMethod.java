package com.amazon.rabbit.lasthundredyards.models;

import a.G$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "", "<init>", "()V", "Standard", "Locker", "NonAmazonLocker", "ThirdPartyLocker", "Secure", "InHome", "InGarage", "InBox", "AmazonShipping", "Store", "Counter", "Hub", "AnchorPoint", "VasAttended", "Robot", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$AmazonShipping;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$AnchorPoint;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Counter;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Hub;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Locker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$NonAmazonLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Robot;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Secure;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Standard;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Store;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$ThirdPartyLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$VasAttended;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DeliveryJobMethod {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$AmazonShipping;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AmazonShipping extends DeliveryJobMethod {
        public static final AmazonShipping INSTANCE = new AmazonShipping();

        private AmazonShipping() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$AnchorPoint;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "routeCount", "", "bagCount", "overflowCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getRouteCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBagCount", "getOverflowCount", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$AnchorPoint;", "equals", "", "other", "", "hashCode", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AnchorPoint extends DeliveryJobMethod {
        private final Integer bagCount;
        private final Integer overflowCount;
        private final Integer routeCount;

        public AnchorPoint() {
            this(null, null, null, 7, null);
        }

        public AnchorPoint(Integer num, Integer num2, Integer num3) {
            super(null);
            this.routeCount = num;
            this.bagCount = num2;
            this.overflowCount = num3;
        }

        public /* synthetic */ AnchorPoint(Integer num, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3);
        }

        public static /* synthetic */ AnchorPoint copy$default(AnchorPoint anchorPoint, Integer num, Integer num2, Integer num3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = anchorPoint.routeCount;
            }
            if ((i2 & 2) != 0) {
                num2 = anchorPoint.bagCount;
            }
            if ((i2 & 4) != 0) {
                num3 = anchorPoint.overflowCount;
            }
            return anchorPoint.copy(num, num2, num3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getRouteCount() {
            return this.routeCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getBagCount() {
            return this.bagCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getOverflowCount() {
            return this.overflowCount;
        }

        public final AnchorPoint copy(Integer routeCount, Integer bagCount, Integer overflowCount) {
            return new AnchorPoint(routeCount, bagCount, overflowCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnchorPoint)) {
                return false;
            }
            AnchorPoint anchorPoint = (AnchorPoint) other;
            return Intrinsics.areEqual(this.routeCount, anchorPoint.routeCount) && Intrinsics.areEqual(this.bagCount, anchorPoint.bagCount) && Intrinsics.areEqual(this.overflowCount, anchorPoint.overflowCount);
        }

        public final Integer getBagCount() {
            return this.bagCount;
        }

        public final Integer getOverflowCount() {
            return this.overflowCount;
        }

        public final Integer getRouteCount() {
            return this.routeCount;
        }

        public int hashCode() {
            Integer num = this.routeCount;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.bagCount;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.overflowCount;
            return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            Integer num = this.routeCount;
            Integer num2 = this.bagCount;
            Integer num3 = this.overflowCount;
            StringBuilder sb = new StringBuilder("AnchorPoint(routeCount=");
            sb.append(num);
            sb.append(", bagCount=");
            sb.append(num2);
            sb.append(", overflowCount=");
            return Transition$$ExternalSyntheticLambda2.m(sb, num3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Counter;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Counter extends DeliveryJobMethod {
        public static final Counter INSTANCE = new Counter();

        private Counter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Hub;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Hub extends DeliveryJobMethod {
        public static final Hub INSTANCE = new Hub();

        private Hub() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$InBox;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Secure;", "instructions", "", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "getImageUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InBox extends Secure {
        private final String imageUrl;
        private final String instructions;

        public InBox(String str, String str2) {
            this.instructions = str;
            this.imageUrl = str2;
        }

        public static /* synthetic */ InBox copy$default(InBox inBox, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inBox.instructions;
            }
            if ((i2 & 2) != 0) {
                str2 = inBox.imageUrl;
            }
            return inBox.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final InBox copy(String instructions, String imageUrl) {
            return new InBox(instructions, imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InBox)) {
                return false;
            }
            InBox inBox = (InBox) other;
            return Intrinsics.areEqual(this.instructions, inBox.instructions) && Intrinsics.areEqual(this.imageUrl, inBox.imageUrl);
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getInstructions() {
            return this.instructions;
        }

        public int hashCode() {
            String str = this.instructions;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imageUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("InBox(instructions=", this.instructions, ", imageUrl=", this.imageUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$InGarage;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Secure;", "instructions", "", "imageUrl", "garageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "getImageUrl", "getGarageName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InGarage extends Secure {
        private final String garageName;
        private final String imageUrl;
        private final String instructions;

        public InGarage(String str, String str2, String garageName) {
            Intrinsics.checkNotNullParameter(garageName, "garageName");
            this.instructions = str;
            this.imageUrl = str2;
            this.garageName = garageName;
        }

        public static /* synthetic */ InGarage copy$default(InGarage inGarage, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inGarage.instructions;
            }
            if ((i2 & 2) != 0) {
                str2 = inGarage.imageUrl;
            }
            if ((i2 & 4) != 0) {
                str3 = inGarage.garageName;
            }
            return inGarage.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGarageName() {
            return this.garageName;
        }

        public final InGarage copy(String instructions, String imageUrl, String garageName) {
            Intrinsics.checkNotNullParameter(garageName, "garageName");
            return new InGarage(instructions, imageUrl, garageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InGarage)) {
                return false;
            }
            InGarage inGarage = (InGarage) other;
            return Intrinsics.areEqual(this.instructions, inGarage.instructions) && Intrinsics.areEqual(this.imageUrl, inGarage.imageUrl) && Intrinsics.areEqual(this.garageName, inGarage.garageName);
        }

        public final String getGarageName() {
            return this.garageName;
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getInstructions() {
            return this.instructions;
        }

        public int hashCode() {
            String str = this.instructions;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imageUrl;
            return this.garageName.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.instructions;
            String str2 = this.imageUrl;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("InGarage(instructions=", str, ", imageUrl=", str2, ", garageName="), this.garageName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$InHome;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Secure;", "instructions", "", "imageUrl", "lockName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "getImageUrl", "getLockName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InHome extends Secure {
        private final String imageUrl;
        private final String instructions;
        private final String lockName;

        public InHome(String str, String str2, String lockName) {
            Intrinsics.checkNotNullParameter(lockName, "lockName");
            this.instructions = str;
            this.imageUrl = str2;
            this.lockName = lockName;
        }

        public static /* synthetic */ InHome copy$default(InHome inHome, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inHome.instructions;
            }
            if ((i2 & 2) != 0) {
                str2 = inHome.imageUrl;
            }
            if ((i2 & 4) != 0) {
                str3 = inHome.lockName;
            }
            return inHome.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLockName() {
            return this.lockName;
        }

        public final InHome copy(String instructions, String imageUrl, String lockName) {
            Intrinsics.checkNotNullParameter(lockName, "lockName");
            return new InHome(instructions, imageUrl, lockName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InHome)) {
                return false;
            }
            InHome inHome = (InHome) other;
            return Intrinsics.areEqual(this.instructions, inHome.instructions) && Intrinsics.areEqual(this.imageUrl, inHome.imageUrl) && Intrinsics.areEqual(this.lockName, inHome.lockName);
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.amazon.rabbit.lasthundredyards.models.DeliveryJobMethod.Secure
        public String getInstructions() {
            return this.instructions;
        }

        public final String getLockName() {
            return this.lockName;
        }

        public int hashCode() {
            String str = this.instructions;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imageUrl;
            return this.lockName.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.instructions;
            String str2 = this.imageUrl;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("InHome(instructions=", str, ", imageUrl=", str2, ", lockName="), this.lockName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Locker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "isEverywhereLocker", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Locker extends DeliveryJobMethod {
        private final boolean isEverywhereLocker;

        public Locker() {
            this(false, 1, null);
        }

        public Locker(boolean z2) {
            super(null);
            this.isEverywhereLocker = z2;
        }

        public /* synthetic */ Locker(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ Locker copy$default(Locker locker, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = locker.isEverywhereLocker;
            }
            return locker.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsEverywhereLocker() {
            return this.isEverywhereLocker;
        }

        public final Locker copy(boolean isEverywhereLocker) {
            return new Locker(isEverywhereLocker);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Locker) && this.isEverywhereLocker == ((Locker) other).isEverywhereLocker;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isEverywhereLocker);
        }

        public final boolean isEverywhereLocker() {
            return this.isEverywhereLocker;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Locker(isEverywhereLocker=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isEverywhereLocker);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$NonAmazonLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NonAmazonLocker extends DeliveryJobMethod {
        public static final NonAmazonLocker INSTANCE = new NonAmazonLocker();

        private NonAmazonLocker() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Robot;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Robot extends DeliveryJobMethod {
        public static final Robot INSTANCE = new Robot();

        private Robot() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Secure;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "instructions", "", "getInstructions", "()Ljava/lang/String;", "imageUrl", "getImageUrl", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Secure extends DeliveryJobMethod {
        public Secure() {
            super(null);
        }

        public abstract String getImageUrl();

        public abstract String getInstructions();
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Standard;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "isRedirected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Standard extends DeliveryJobMethod {
        private final boolean isRedirected;

        public Standard() {
            this(false, 1, null);
        }

        public Standard(boolean z2) {
            super(null);
            this.isRedirected = z2;
        }

        public /* synthetic */ Standard(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ Standard copy$default(Standard standard, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = standard.isRedirected;
            }
            return standard.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsRedirected() {
            return this.isRedirected;
        }

        public final Standard copy(boolean isRedirected) {
            return new Standard(isRedirected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Standard) && this.isRedirected == ((Standard) other).isRedirected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isRedirected);
        }

        public final boolean isRedirected() {
            return this.isRedirected;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Standard(isRedirected=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isRedirected);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$Store;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Store extends DeliveryJobMethod {
        public static final Store INSTANCE = new Store();

        private Store() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$ThirdPartyLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "provider", "Lcom/amazon/rabbit/lasthundredyards/models/ThirdPartyLockerProvider;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ThirdPartyLockerProvider;)V", "getProvider", "()Lcom/amazon/rabbit/lasthundredyards/models/ThirdPartyLockerProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ThirdPartyLocker extends DeliveryJobMethod {
        private final ThirdPartyLockerProvider provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThirdPartyLocker(ThirdPartyLockerProvider provider) {
            super(null);
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.provider = provider;
        }

        public static /* synthetic */ ThirdPartyLocker copy$default(ThirdPartyLocker thirdPartyLocker, ThirdPartyLockerProvider thirdPartyLockerProvider, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                thirdPartyLockerProvider = thirdPartyLocker.provider;
            }
            return thirdPartyLocker.copy(thirdPartyLockerProvider);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ThirdPartyLockerProvider getProvider() {
            return this.provider;
        }

        public final ThirdPartyLocker copy(ThirdPartyLockerProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return new ThirdPartyLocker(provider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThirdPartyLocker) && this.provider == ((ThirdPartyLocker) other).provider;
        }

        public final ThirdPartyLockerProvider getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return this.provider.hashCode();
        }

        public String toString() {
            return "ThirdPartyLocker(provider=" + this.provider + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod$VasAttended;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "isOpenBoxDelivery", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VasAttended extends DeliveryJobMethod {
        private final boolean isOpenBoxDelivery;

        public VasAttended() {
            this(false, 1, null);
        }

        public VasAttended(boolean z2) {
            super(null);
            this.isOpenBoxDelivery = z2;
        }

        public /* synthetic */ VasAttended(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ VasAttended copy$default(VasAttended vasAttended, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = vasAttended.isOpenBoxDelivery;
            }
            return vasAttended.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOpenBoxDelivery() {
            return this.isOpenBoxDelivery;
        }

        public final VasAttended copy(boolean isOpenBoxDelivery) {
            return new VasAttended(isOpenBoxDelivery);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VasAttended) && this.isOpenBoxDelivery == ((VasAttended) other).isOpenBoxDelivery;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isOpenBoxDelivery);
        }

        public final boolean isOpenBoxDelivery() {
            return this.isOpenBoxDelivery;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("VasAttended(isOpenBoxDelivery=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isOpenBoxDelivery);
        }
    }

    private DeliveryJobMethod() {
    }

    public /* synthetic */ DeliveryJobMethod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.pickup.routeexception;

import a.Q$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract;", "", "<init>", "()V", "localizedTitleText", "", "getLocalizedTitleText", "()Ljava/lang/String;", "localizedBodyText", "getLocalizedBodyText", "BottomSheetWithImageContract", "SimpleBottomSheetContract", "Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract$BottomSheetWithImageContract;", "Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract$SimpleBottomSheetContract;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BottomSheetContract {

    /* JADX INFO: compiled from: BottomSheetContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract$BottomSheetWithImageContract;", "Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract;", "localizedTitleText", "", "localizedBodyText", "bottomImage", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getLocalizedTitleText", "()Ljava/lang/String;", "getLocalizedBodyText", "getBottomImage", "()Landroid/graphics/Bitmap;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BottomSheetWithImageContract extends BottomSheetContract {
        private final Bitmap bottomImage;
        private final String localizedBodyText;
        private final String localizedTitleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BottomSheetWithImageContract(String localizedTitleText, String localizedBodyText, Bitmap bottomImage) {
            super(null);
            Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
            Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
            Intrinsics.checkNotNullParameter(bottomImage, "bottomImage");
            this.localizedTitleText = localizedTitleText;
            this.localizedBodyText = localizedBodyText;
            this.bottomImage = bottomImage;
        }

        public static /* synthetic */ BottomSheetWithImageContract copy$default(BottomSheetWithImageContract bottomSheetWithImageContract, String str, String str2, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = bottomSheetWithImageContract.localizedTitleText;
            }
            if ((i2 & 2) != 0) {
                str2 = bottomSheetWithImageContract.localizedBodyText;
            }
            if ((i2 & 4) != 0) {
                bitmap = bottomSheetWithImageContract.bottomImage;
            }
            return bottomSheetWithImageContract.copy(str, str2, bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalizedTitleText() {
            return this.localizedTitleText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocalizedBodyText() {
            return this.localizedBodyText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Bitmap getBottomImage() {
            return this.bottomImage;
        }

        public final BottomSheetWithImageContract copy(String localizedTitleText, String localizedBodyText, Bitmap bottomImage) {
            Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
            Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
            Intrinsics.checkNotNullParameter(bottomImage, "bottomImage");
            return new BottomSheetWithImageContract(localizedTitleText, localizedBodyText, bottomImage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheetWithImageContract)) {
                return false;
            }
            BottomSheetWithImageContract bottomSheetWithImageContract = (BottomSheetWithImageContract) other;
            return Intrinsics.areEqual(this.localizedTitleText, bottomSheetWithImageContract.localizedTitleText) && Intrinsics.areEqual(this.localizedBodyText, bottomSheetWithImageContract.localizedBodyText) && Intrinsics.areEqual(this.bottomImage, bottomSheetWithImageContract.bottomImage);
        }

        public final Bitmap getBottomImage() {
            return this.bottomImage;
        }

        @Override // com.amazon.rabbit.pickup.routeexception.BottomSheetContract
        public String getLocalizedBodyText() {
            return this.localizedBodyText;
        }

        @Override // com.amazon.rabbit.pickup.routeexception.BottomSheetContract
        public String getLocalizedTitleText() {
            return this.localizedTitleText;
        }

        public int hashCode() {
            return this.bottomImage.hashCode() + c$$ExternalSyntheticOutline0.m(this.localizedTitleText.hashCode() * 31, 31, this.localizedBodyText);
        }

        public String toString() {
            String str = this.localizedTitleText;
            String str2 = this.localizedBodyText;
            Bitmap bitmap = this.bottomImage;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BottomSheetWithImageContract(localizedTitleText=", str, ", localizedBodyText=", str2, ", bottomImage=");
            sbM.append(bitmap);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: BottomSheetContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract$SimpleBottomSheetContract;", "Lcom/amazon/rabbit/pickup/routeexception/BottomSheetContract;", "localizedTitleText", "", "localizedBodyText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalizedTitleText", "()Ljava/lang/String;", "getLocalizedBodyText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SimpleBottomSheetContract extends BottomSheetContract {
        private final String localizedBodyText;
        private final String localizedTitleText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleBottomSheetContract(String localizedTitleText, String localizedBodyText) {
            super(null);
            Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
            Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
            this.localizedTitleText = localizedTitleText;
            this.localizedBodyText = localizedBodyText;
        }

        public static /* synthetic */ SimpleBottomSheetContract copy$default(SimpleBottomSheetContract simpleBottomSheetContract, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = simpleBottomSheetContract.localizedTitleText;
            }
            if ((i2 & 2) != 0) {
                str2 = simpleBottomSheetContract.localizedBodyText;
            }
            return simpleBottomSheetContract.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalizedTitleText() {
            return this.localizedTitleText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocalizedBodyText() {
            return this.localizedBodyText;
        }

        public final SimpleBottomSheetContract copy(String localizedTitleText, String localizedBodyText) {
            Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
            Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
            return new SimpleBottomSheetContract(localizedTitleText, localizedBodyText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleBottomSheetContract)) {
                return false;
            }
            SimpleBottomSheetContract simpleBottomSheetContract = (SimpleBottomSheetContract) other;
            return Intrinsics.areEqual(this.localizedTitleText, simpleBottomSheetContract.localizedTitleText) && Intrinsics.areEqual(this.localizedBodyText, simpleBottomSheetContract.localizedBodyText);
        }

        @Override // com.amazon.rabbit.pickup.routeexception.BottomSheetContract
        public String getLocalizedBodyText() {
            return this.localizedBodyText;
        }

        @Override // com.amazon.rabbit.pickup.routeexception.BottomSheetContract
        public String getLocalizedTitleText() {
            return this.localizedTitleText;
        }

        public int hashCode() {
            return this.localizedBodyText.hashCode() + (this.localizedTitleText.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("SimpleBottomSheetContract(localizedTitleText=", this.localizedTitleText, ", localizedBodyText=", this.localizedBodyText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private BottomSheetContract() {
    }

    public /* synthetic */ BottomSheetContract(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getLocalizedBodyText();

    public abstract String getLocalizedTitleText();
}

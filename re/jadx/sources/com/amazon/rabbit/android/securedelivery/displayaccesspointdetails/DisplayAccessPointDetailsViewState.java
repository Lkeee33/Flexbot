package com.amazon.rabbit.android.securedelivery.displayaccesspointdetails;

import a.C0742g$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayAccessPointDetailsInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState;", "", "<init>", "()V", "Empty", "Display", "Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState$Display;", "Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState$Empty;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayAccessPointDetailsViewState {

    /* JADX INFO: compiled from: DisplayAccessPointDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState$Display;", "Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState;", "bitmap", "Landroid/graphics/Bitmap;", "addressName", "", "accessPointNameTemplate", "", "accessPointName", "addressFirstLine", "deliveryMethod", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getAddressName", "()Ljava/lang/String;", "getAccessPointNameTemplate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAccessPointName", "getAddressFirstLine", "getDeliveryMethod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState$Display;", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Display extends DisplayAccessPointDetailsViewState {
        private final String accessPointName;
        private final Integer accessPointNameTemplate;
        private final String addressFirstLine;
        private final String addressName;
        private final Bitmap bitmap;
        private final String deliveryMethod;

        public Display(Bitmap bitmap, String str, Integer num, String str2, String str3, String str4) {
            super(null);
            this.bitmap = bitmap;
            this.addressName = str;
            this.accessPointNameTemplate = num;
            this.accessPointName = str2;
            this.addressFirstLine = str3;
            this.deliveryMethod = str4;
        }

        public static /* synthetic */ Display copy$default(Display display, Bitmap bitmap, String str, Integer num, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = display.bitmap;
            }
            if ((i2 & 2) != 0) {
                str = display.addressName;
            }
            if ((i2 & 4) != 0) {
                num = display.accessPointNameTemplate;
            }
            if ((i2 & 8) != 0) {
                str2 = display.accessPointName;
            }
            if ((i2 & 16) != 0) {
                str3 = display.addressFirstLine;
            }
            if ((i2 & 32) != 0) {
                str4 = display.deliveryMethod;
            }
            String str5 = str3;
            String str6 = str4;
            return display.copy(bitmap, str, num, str2, str5, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAddressName() {
            return this.addressName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getAccessPointNameTemplate() {
            return this.accessPointNameTemplate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAccessPointName() {
            return this.accessPointName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAddressFirstLine() {
            return this.addressFirstLine;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDeliveryMethod() {
            return this.deliveryMethod;
        }

        public final Display copy(Bitmap bitmap, String addressName, Integer accessPointNameTemplate, String accessPointName, String addressFirstLine, String deliveryMethod) {
            return new Display(bitmap, addressName, accessPointNameTemplate, accessPointName, addressFirstLine, deliveryMethod);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Display)) {
                return false;
            }
            Display display = (Display) other;
            return Intrinsics.areEqual(this.bitmap, display.bitmap) && Intrinsics.areEqual(this.addressName, display.addressName) && Intrinsics.areEqual(this.accessPointNameTemplate, display.accessPointNameTemplate) && Intrinsics.areEqual(this.accessPointName, display.accessPointName) && Intrinsics.areEqual(this.addressFirstLine, display.addressFirstLine) && Intrinsics.areEqual(this.deliveryMethod, display.deliveryMethod);
        }

        public final String getAccessPointName() {
            return this.accessPointName;
        }

        public final Integer getAccessPointNameTemplate() {
            return this.accessPointNameTemplate;
        }

        public final String getAddressFirstLine() {
            return this.addressFirstLine;
        }

        public final String getAddressName() {
            return this.addressName;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final String getDeliveryMethod() {
            return this.deliveryMethod;
        }

        public int hashCode() {
            Bitmap bitmap = this.bitmap;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            String str = this.addressName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.accessPointNameTemplate;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.accessPointName;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.addressFirstLine;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deliveryMethod;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            Bitmap bitmap = this.bitmap;
            String str = this.addressName;
            Integer num = this.accessPointNameTemplate;
            String str2 = this.accessPointName;
            String str3 = this.addressFirstLine;
            String str4 = this.deliveryMethod;
            StringBuilder sb = new StringBuilder("Display(bitmap=");
            sb.append(bitmap);
            sb.append(", addressName=");
            sb.append(str);
            sb.append(", accessPointNameTemplate=");
            TransportImpl$$ExternalSyntheticLambda0.m(num, ", accessPointName=", str2, ", addressFirstLine=", sb);
            return C0742g$$ExternalSyntheticOutline0.m(sb, str3, ", deliveryMethod=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: DisplayAccessPointDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/displayaccesspointdetails/DisplayAccessPointDetailsViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends DisplayAccessPointDetailsViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    private DisplayAccessPointDetailsViewState() {
    }

    public /* synthetic */ DisplayAccessPointDetailsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

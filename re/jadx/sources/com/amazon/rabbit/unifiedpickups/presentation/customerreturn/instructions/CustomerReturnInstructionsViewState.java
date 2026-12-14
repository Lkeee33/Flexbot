package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState;", "", "<init>", "()V", "Idle", "Content", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState$Content;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState$Idle;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CustomerReturnInstructionsViewState {

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState$Content;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState;", "alertMessage", "", "header", ExtendedNewsfeedRow.BODY, "image", "primaryButtonTitle", "secondaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlertMessage", "()Ljava/lang/String;", "getHeader", "getBody", "getImage", "getPrimaryButtonTitle", "getSecondaryButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Content extends CustomerReturnInstructionsViewState {
        private final String alertMessage;
        private final String body;
        private final String header;
        private final String image;
        private final String primaryButtonTitle;
        private final String secondaryButtonTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Content(String str, String str2, String str3, String str4, String primaryButtonTitle, String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            this.alertMessage = str;
            this.header = str2;
            this.body = str3;
            this.image = str4;
            this.primaryButtonTitle = primaryButtonTitle;
            this.secondaryButtonTitle = str5;
        }

        public static /* synthetic */ Content copy$default(Content content, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = content.alertMessage;
            }
            if ((i2 & 2) != 0) {
                str2 = content.header;
            }
            if ((i2 & 4) != 0) {
                str3 = content.body;
            }
            if ((i2 & 8) != 0) {
                str4 = content.image;
            }
            if ((i2 & 16) != 0) {
                str5 = content.primaryButtonTitle;
            }
            if ((i2 & 32) != 0) {
                str6 = content.secondaryButtonTitle;
            }
            String str7 = str5;
            String str8 = str6;
            return content.copy(str, str2, str3, str4, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSecondaryButtonTitle() {
            return this.secondaryButtonTitle;
        }

        public final Content copy(String alertMessage, String header, String body, String image, String primaryButtonTitle, String secondaryButtonTitle) {
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            return new Content(alertMessage, header, body, image, primaryButtonTitle, secondaryButtonTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.areEqual(this.alertMessage, content.alertMessage) && Intrinsics.areEqual(this.header, content.header) && Intrinsics.areEqual(this.body, content.body) && Intrinsics.areEqual(this.image, content.image) && Intrinsics.areEqual(this.primaryButtonTitle, content.primaryButtonTitle) && Intrinsics.areEqual(this.secondaryButtonTitle, content.secondaryButtonTitle);
        }

        public final String getAlertMessage() {
            return this.alertMessage;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getHeader() {
            return this.header;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        public final String getSecondaryButtonTitle() {
            return this.secondaryButtonTitle;
        }

        public int hashCode() {
            String str = this.alertMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.header;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.body;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.image;
            int iM = c$$ExternalSyntheticOutline0.m((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.primaryButtonTitle);
            String str5 = this.secondaryButtonTitle;
            return iM + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            String str = this.alertMessage;
            String str2 = this.header;
            String str3 = this.body;
            String str4 = this.image;
            String str5 = this.primaryButtonTitle;
            String str6 = this.secondaryButtonTitle;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Content(alertMessage=", str, ", header=", str2, ", body=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", image=", str4, ", primaryButtonTitle=");
            return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", secondaryButtonTitle=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState$Idle;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends CustomerReturnInstructionsViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return 788486836;
        }

        public String toString() {
            return "Idle";
        }
    }

    private CustomerReturnInstructionsViewState() {
    }

    public /* synthetic */ CustomerReturnInstructionsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

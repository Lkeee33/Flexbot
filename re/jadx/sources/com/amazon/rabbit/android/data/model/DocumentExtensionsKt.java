package com.amazon.rabbit.android.data.model;

import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.instruction.client.kotlin.Document;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: DocumentExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u000e\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000b"}, d2 = {"isInstructionDocument", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Document;", "isStandingDocument", "isReasonCodeDocument", "isEgregiousDeliveryConfigurationDocument", "isRewardsDocument", CMSAttributeTableGenerator.CONTENT_TYPE, "", "contentVersion", "", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DocumentExtensionsKt {
    public static final boolean isEgregiousDeliveryConfigurationDocument(Document document) {
        Intrinsics.checkNotNullParameter(document, "<this>");
        return isEgregiousDeliveryConfigurationDocument(document.getContentType());
    }

    public static final boolean isEgregiousDeliveryConfigurationDocument(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return Intrinsics.areEqual(contentType, "EgregiousDeliveryModelConfigurationContent");
    }

    public static final boolean isInstructionDocument(Document document) {
        Intrinsics.checkNotNullParameter(document, "<this>");
        return isInstructionDocument(document.getContentType(), document.getContentVersion());
    }

    public static final boolean isInstructionDocument(String contentType, int i2) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (!Intrinsics.areEqual(contentType, "InstructionListContent")) {
            return false;
        }
        if (i2 == 1) {
            return true;
        }
        RLog.wtf("Document", "Version is not recognized by this app version");
        return false;
    }

    public static final boolean isReasonCodeDocument(Document document) {
        Intrinsics.checkNotNullParameter(document, "<this>");
        return isReasonCodeDocument(document.getContentType());
    }

    public static final boolean isReasonCodeDocument(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return Intrinsics.areEqual(contentType, "ReasonCodeConfigurationContent");
    }

    public static final boolean isRewardsDocument(Document document) {
        Intrinsics.checkNotNullParameter(document, "<this>");
        return isRewardsDocument(document.getContentType());
    }

    public static final boolean isRewardsDocument(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return Intrinsics.areEqual(contentType, "DriverRewardsContent");
    }

    public static final boolean isStandingDocument(Document document) {
        Intrinsics.checkNotNullParameter(document, "<this>");
        return isStandingDocument(document.getContentType());
    }

    public static final boolean isStandingDocument(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return Intrinsics.areEqual(contentType, "DriverStandingContent");
    }
}

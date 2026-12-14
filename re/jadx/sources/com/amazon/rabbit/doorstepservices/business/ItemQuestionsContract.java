package com.amazon.rabbit.doorstepservices.business;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ProductDetails;
import com.eze.api.EzeAPIConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemQuestionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b+J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\nHÀ\u0003¢\u0006\u0002\b/J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b1J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b3J\u000e\u00104\u001a\u00020\u000eHÀ\u0003¢\u0006\u0002\b5J\u0010\u00106\u001a\u0004\u0018\u00010\u0010HÀ\u0003¢\u0006\u0002\b7Jq\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006>"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "", "context", "", "id", "title", "questions", "", "Lcom/amazon/rabbit/doorstepservices/business/QuestionItem;", "status", "Lcom/amazon/rabbit/doorstepservices/business/ItemStatus;", "scannableId", "evaluationExpression", "numOfSkippedQuestions", "", EzeAPIConstants.KEY_PRODUCT_DETAILS, "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/doorstepservices/business/ItemStatus;Ljava/lang/String;Ljava/lang/String;ILcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;)V", "getContext$RabbitAndroidDoorStepServices_release", "()Ljava/lang/String;", "setContext$RabbitAndroidDoorStepServices_release", "(Ljava/lang/String;)V", "getId$RabbitAndroidDoorStepServices_release", "getTitle$RabbitAndroidDoorStepServices_release", "getQuestions$RabbitAndroidDoorStepServices_release", "()Ljava/util/List;", "getStatus$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/business/ItemStatus;", "setStatus$RabbitAndroidDoorStepServices_release", "(Lcom/amazon/rabbit/doorstepservices/business/ItemStatus;)V", "getScannableId$RabbitAndroidDoorStepServices_release", "setScannableId$RabbitAndroidDoorStepServices_release", "getEvaluationExpression$RabbitAndroidDoorStepServices_release", "getNumOfSkippedQuestions$RabbitAndroidDoorStepServices_release", "()I", "getProductDetails$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "component3", "component3$RabbitAndroidDoorStepServices_release", "component4", "component4$RabbitAndroidDoorStepServices_release", "component5", "component5$RabbitAndroidDoorStepServices_release", "component6", "component6$RabbitAndroidDoorStepServices_release", "component7", "component7$RabbitAndroidDoorStepServices_release", "component8", "component8$RabbitAndroidDoorStepServices_release", "component9", "component9$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemQuestionsContract {
    private String context;
    private final String evaluationExpression;
    private final String id;
    private final int numOfSkippedQuestions;
    private final ProductDetails productDetails;
    private final List<QuestionItem> questions;
    private String scannableId;
    private ItemStatus status;
    private final String title;

    public ItemQuestionsContract(String str, String id, String title, List<QuestionItem> questions, ItemStatus status, String str2, String str3, int i2, ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(status, "status");
        this.context = str;
        this.id = id;
        this.title = title;
        this.questions = questions;
        this.status = status;
        this.scannableId = str2;
        this.evaluationExpression = str3;
        this.numOfSkippedQuestions = i2;
        this.productDetails = productDetails;
    }

    public /* synthetic */ ItemQuestionsContract(String str, String str2, String str3, List list, ItemStatus itemStatus, String str4, String str5, int i2, ProductDetails productDetails, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i3 & 16) != 0 ? ItemStatus.UNCHECKED : itemStatus, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? null : productDetails);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemQuestionsContract copy$default(ItemQuestionsContract itemQuestionsContract, String str, String str2, String str3, List list, ItemStatus itemStatus, String str4, String str5, int i2, ProductDetails productDetails, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = itemQuestionsContract.context;
        }
        if ((i3 & 2) != 0) {
            str2 = itemQuestionsContract.id;
        }
        if ((i3 & 4) != 0) {
            str3 = itemQuestionsContract.title;
        }
        if ((i3 & 8) != 0) {
            list = itemQuestionsContract.questions;
        }
        if ((i3 & 16) != 0) {
            itemStatus = itemQuestionsContract.status;
        }
        if ((i3 & 32) != 0) {
            str4 = itemQuestionsContract.scannableId;
        }
        if ((i3 & 64) != 0) {
            str5 = itemQuestionsContract.evaluationExpression;
        }
        if ((i3 & 128) != 0) {
            i2 = itemQuestionsContract.numOfSkippedQuestions;
        }
        if ((i3 & 256) != 0) {
            productDetails = itemQuestionsContract.productDetails;
        }
        int i4 = i2;
        ProductDetails productDetails2 = productDetails;
        String str6 = str4;
        String str7 = str5;
        ItemStatus itemStatus2 = itemStatus;
        String str8 = str3;
        return itemQuestionsContract.copy(str, str2, str8, list, itemStatus2, str6, str7, i4, productDetails2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<QuestionItem> component4$RabbitAndroidDoorStepServices_release() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final ItemStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getEvaluationExpression() {
        return this.evaluationExpression;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final int getNumOfSkippedQuestions() {
        return this.numOfSkippedQuestions;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final ProductDetails getProductDetails() {
        return this.productDetails;
    }

    public final ItemQuestionsContract copy(String context, String id, String title, List<QuestionItem> questions, ItemStatus status, String scannableId, String evaluationExpression, int numOfSkippedQuestions, ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ItemQuestionsContract(context, id, title, questions, status, scannableId, evaluationExpression, numOfSkippedQuestions, productDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemQuestionsContract)) {
            return false;
        }
        ItemQuestionsContract itemQuestionsContract = (ItemQuestionsContract) other;
        return Intrinsics.areEqual(this.context, itemQuestionsContract.context) && Intrinsics.areEqual(this.id, itemQuestionsContract.id) && Intrinsics.areEqual(this.title, itemQuestionsContract.title) && Intrinsics.areEqual(this.questions, itemQuestionsContract.questions) && this.status == itemQuestionsContract.status && Intrinsics.areEqual(this.scannableId, itemQuestionsContract.scannableId) && Intrinsics.areEqual(this.evaluationExpression, itemQuestionsContract.evaluationExpression) && this.numOfSkippedQuestions == itemQuestionsContract.numOfSkippedQuestions && Intrinsics.areEqual(this.productDetails, itemQuestionsContract.productDetails);
    }

    public final String getContext$RabbitAndroidDoorStepServices_release() {
        return this.context;
    }

    public final String getEvaluationExpression$RabbitAndroidDoorStepServices_release() {
        return this.evaluationExpression;
    }

    public final String getId$RabbitAndroidDoorStepServices_release() {
        return this.id;
    }

    public final int getNumOfSkippedQuestions$RabbitAndroidDoorStepServices_release() {
        return this.numOfSkippedQuestions;
    }

    public final ProductDetails getProductDetails$RabbitAndroidDoorStepServices_release() {
        return this.productDetails;
    }

    public final List<QuestionItem> getQuestions$RabbitAndroidDoorStepServices_release() {
        return this.questions;
    }

    public final String getScannableId$RabbitAndroidDoorStepServices_release() {
        return this.scannableId;
    }

    public final ItemStatus getStatus$RabbitAndroidDoorStepServices_release() {
        return this.status;
    }

    public final String getTitle$RabbitAndroidDoorStepServices_release() {
        return this.title;
    }

    public int hashCode() {
        String str = this.context;
        int iHashCode = (this.status.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.id), 31, this.title), 31, this.questions)) * 31;
        String str2 = this.scannableId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.evaluationExpression;
        int iM = F$$ExternalSyntheticOutline0.m(this.numOfSkippedQuestions, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        ProductDetails productDetails = this.productDetails;
        return iM + (productDetails != null ? productDetails.hashCode() : 0);
    }

    public final void setContext$RabbitAndroidDoorStepServices_release(String str) {
        this.context = str;
    }

    public final void setScannableId$RabbitAndroidDoorStepServices_release(String str) {
        this.scannableId = str;
    }

    public final void setStatus$RabbitAndroidDoorStepServices_release(ItemStatus itemStatus) {
        Intrinsics.checkNotNullParameter(itemStatus, "<set-?>");
        this.status = itemStatus;
    }

    public String toString() {
        String str = this.context;
        String str2 = this.id;
        String str3 = this.title;
        List<QuestionItem> list = this.questions;
        ItemStatus itemStatus = this.status;
        String str4 = this.scannableId;
        String str5 = this.evaluationExpression;
        int i2 = this.numOfSkippedQuestions;
        ProductDetails productDetails = this.productDetails;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ItemQuestionsContract(context=", str, ", id=", str2, ", title=");
        D$$ExternalSyntheticOutline1.m(str3, ", questions=", ", status=", sbM, list);
        sbM.append(itemStatus);
        sbM.append(", scannableId=");
        sbM.append(str4);
        sbM.append(", evaluationExpression=");
        F$$ExternalSyntheticOutline3.m(i2, str5, ", numOfSkippedQuestions=", ", productDetails=", sbM);
        sbM.append(productDetails);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

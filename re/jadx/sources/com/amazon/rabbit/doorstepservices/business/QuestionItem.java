package com.amazon.rabbit.doorstepservices.business;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.fips.QuestionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemQuestionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010+\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b,J\u000e\u0010-\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b.J\u000e\u0010/\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b0J\u0016\u00101\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b2J\u000e\u00103\u001a\u00020\tHÀ\u0003¢\u0006\u0002\b4J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b6J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b8J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b:J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÀ\u0003¢\u0006\u0002\b<J\u000e\u0010=\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b>J\u000e\u0010?\u001a\u00020\u0011HÀ\u0003¢\u0006\u0002\b@J\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÀ\u0003¢\u0006\u0002\bBJ\u000e\u0010C\u001a\u00020\tHÀ\u0003¢\u0006\u0002\bDJ¥\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001J\u0014\u0010F\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010H\u001a\u00020IHÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001d¨\u0006K"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/QuestionItem;", "", "id", "", "title", MetricsConstants.DESCRIPTION, "imageUrls", "", "isTaggedImage", "", "brand", "model", "color", "options", "Lcom/amazon/rabbit/doorstepservices/business/QuestionOption;", "answer", "status", "Lcom/amazon/fips/QuestionStatus;", "correctAnswers", "hasVCAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/amazon/fips/QuestionStatus;Ljava/util/List;Z)V", "getId$RabbitAndroidDoorStepServices_release", "()Ljava/lang/String;", "getTitle$RabbitAndroidDoorStepServices_release", "getDescription$RabbitAndroidDoorStepServices_release", "getImageUrls$RabbitAndroidDoorStepServices_release", "()Ljava/util/List;", "isTaggedImage$RabbitAndroidDoorStepServices_release", "()Z", "getBrand$RabbitAndroidDoorStepServices_release", "getModel$RabbitAndroidDoorStepServices_release", "getColor$RabbitAndroidDoorStepServices_release", "getOptions$RabbitAndroidDoorStepServices_release", "getAnswer$RabbitAndroidDoorStepServices_release", "setAnswer$RabbitAndroidDoorStepServices_release", "(Ljava/lang/String;)V", "getStatus$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/fips/QuestionStatus;", "setStatus$RabbitAndroidDoorStepServices_release", "(Lcom/amazon/fips/QuestionStatus;)V", "getCorrectAnswers$RabbitAndroidDoorStepServices_release", "getHasVCAmount$RabbitAndroidDoorStepServices_release", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "component3", "component3$RabbitAndroidDoorStepServices_release", "component4", "component4$RabbitAndroidDoorStepServices_release", "component5", "component5$RabbitAndroidDoorStepServices_release", "component6", "component6$RabbitAndroidDoorStepServices_release", "component7", "component7$RabbitAndroidDoorStepServices_release", "component8", "component8$RabbitAndroidDoorStepServices_release", "component9", "component9$RabbitAndroidDoorStepServices_release", "component10", "component10$RabbitAndroidDoorStepServices_release", "component11", "component11$RabbitAndroidDoorStepServices_release", "component12", "component12$RabbitAndroidDoorStepServices_release", "component13", "component13$RabbitAndroidDoorStepServices_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionItem {
    private String answer;
    private final String brand;
    private final String color;
    private final List<String> correctAnswers;
    private final String description;
    private final boolean hasVCAmount;
    private final String id;
    private final List<String> imageUrls;
    private final boolean isTaggedImage;
    private final String model;
    private final List<QuestionOption> options;
    private QuestionStatus status;
    private final String title;

    public QuestionItem(String id, String title, String description, List<String> list, boolean z2, String str, String str2, String str3, List<QuestionOption> options, String answer, QuestionStatus status, List<String> correctAnswers, boolean z3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(correctAnswers, "correctAnswers");
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrls = list;
        this.isTaggedImage = z2;
        this.brand = str;
        this.model = str2;
        this.color = str3;
        this.options = options;
        this.answer = answer;
        this.status = status;
        this.correctAnswers = correctAnswers;
        this.hasVCAmount = z3;
    }

    public /* synthetic */ QuestionItem(String str, String str2, String str3, List list, boolean z2, String str4, String str5, String str6, List list2, String str7, QuestionStatus questionStatus, List list3, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? QuestionStatus.NOT_APPLICABLE : questionStatus, (i2 & 2048) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3, (i2 & 4096) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionItem copy$default(QuestionItem questionItem, String str, String str2, String str3, List list, boolean z2, String str4, String str5, String str6, List list2, String str7, QuestionStatus questionStatus, List list3, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionItem.id;
        }
        return questionItem.copy(str, (i2 & 2) != 0 ? questionItem.title : str2, (i2 & 4) != 0 ? questionItem.description : str3, (i2 & 8) != 0 ? questionItem.imageUrls : list, (i2 & 16) != 0 ? questionItem.isTaggedImage : z2, (i2 & 32) != 0 ? questionItem.brand : str4, (i2 & 64) != 0 ? questionItem.model : str5, (i2 & 128) != 0 ? questionItem.color : str6, (i2 & 256) != 0 ? questionItem.options : list2, (i2 & 512) != 0 ? questionItem.answer : str7, (i2 & 1024) != 0 ? questionItem.status : questionStatus, (i2 & 2048) != 0 ? questionItem.correctAnswers : list3, (i2 & 4096) != 0 ? questionItem.hasVCAmount : z3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component11$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final QuestionStatus getStatus() {
        return this.status;
    }

    public final List<String> component12$RabbitAndroidDoorStepServices_release() {
        return this.correctAnswers;
    }

    /* JADX INFO: renamed from: component13$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getHasVCAmount() {
        return this.hasVCAmount;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component4$RabbitAndroidDoorStepServices_release() {
        return this.imageUrls;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getIsTaggedImage() {
        return this.isTaggedImage;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final List<QuestionOption> component9$RabbitAndroidDoorStepServices_release() {
        return this.options;
    }

    public final QuestionItem copy(String id, String title, String description, List<String> imageUrls, boolean isTaggedImage, String brand, String model, String color, List<QuestionOption> options, String answer, QuestionStatus status, List<String> correctAnswers, boolean hasVCAmount) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(correctAnswers, "correctAnswers");
        return new QuestionItem(id, title, description, imageUrls, isTaggedImage, brand, model, color, options, answer, status, correctAnswers, hasVCAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionItem)) {
            return false;
        }
        QuestionItem questionItem = (QuestionItem) other;
        return Intrinsics.areEqual(this.id, questionItem.id) && Intrinsics.areEqual(this.title, questionItem.title) && Intrinsics.areEqual(this.description, questionItem.description) && Intrinsics.areEqual(this.imageUrls, questionItem.imageUrls) && this.isTaggedImage == questionItem.isTaggedImage && Intrinsics.areEqual(this.brand, questionItem.brand) && Intrinsics.areEqual(this.model, questionItem.model) && Intrinsics.areEqual(this.color, questionItem.color) && Intrinsics.areEqual(this.options, questionItem.options) && Intrinsics.areEqual(this.answer, questionItem.answer) && this.status == questionItem.status && Intrinsics.areEqual(this.correctAnswers, questionItem.correctAnswers) && this.hasVCAmount == questionItem.hasVCAmount;
    }

    public final String getAnswer$RabbitAndroidDoorStepServices_release() {
        return this.answer;
    }

    public final String getBrand$RabbitAndroidDoorStepServices_release() {
        return this.brand;
    }

    public final String getColor$RabbitAndroidDoorStepServices_release() {
        return this.color;
    }

    public final List<String> getCorrectAnswers$RabbitAndroidDoorStepServices_release() {
        return this.correctAnswers;
    }

    public final String getDescription$RabbitAndroidDoorStepServices_release() {
        return this.description;
    }

    public final boolean getHasVCAmount$RabbitAndroidDoorStepServices_release() {
        return this.hasVCAmount;
    }

    public final String getId$RabbitAndroidDoorStepServices_release() {
        return this.id;
    }

    public final List<String> getImageUrls$RabbitAndroidDoorStepServices_release() {
        return this.imageUrls;
    }

    public final String getModel$RabbitAndroidDoorStepServices_release() {
        return this.model;
    }

    public final List<QuestionOption> getOptions$RabbitAndroidDoorStepServices_release() {
        return this.options;
    }

    public final QuestionStatus getStatus$RabbitAndroidDoorStepServices_release() {
        return this.status;
    }

    public final String getTitle$RabbitAndroidDoorStepServices_release() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title), 31, this.description);
        List<String> list = this.imageUrls;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (list == null ? 0 : list.hashCode())) * 31, 31, this.isTaggedImage);
        String str = this.brand;
        int iHashCode = (iM2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.model;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        return Boolean.hashCode(this.hasVCAmount) + B$$ExternalSyntheticOutline0.m((this.status.hashCode() + c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.options), 31, this.answer)) * 31, 31, this.correctAnswers);
    }

    public final boolean isTaggedImage$RabbitAndroidDoorStepServices_release() {
        return this.isTaggedImage;
    }

    public final void setAnswer$RabbitAndroidDoorStepServices_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answer = str;
    }

    public final void setStatus$RabbitAndroidDoorStepServices_release(QuestionStatus questionStatus) {
        Intrinsics.checkNotNullParameter(questionStatus, "<set-?>");
        this.status = questionStatus;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        List<String> list = this.imageUrls;
        boolean z2 = this.isTaggedImage;
        String str4 = this.brand;
        String str5 = this.model;
        String str6 = this.color;
        List<QuestionOption> list2 = this.options;
        String str7 = this.answer;
        QuestionStatus questionStatus = this.status;
        List<String> list3 = this.correctAnswers;
        boolean z3 = this.hasVCAmount;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("QuestionItem(id=", str, ", title=", str2, ", description=");
        D$$ExternalSyntheticOutline1.m(str3, ", imageUrls=", ", isTaggedImage=", sbM, list);
        CanvasKt$$ExternalSyntheticOutline0.m(", brand=", str4, ", model=", sbM, z2);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", color=", str6, ", options=");
        LinearGradient$$ExternalSyntheticOutline0.m(", answer=", str7, ", status=", sbM, list2);
        sbM.append(questionStatus);
        sbM.append(", correctAnswers=");
        sbM.append(list3);
        sbM.append(", hasVCAmount=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

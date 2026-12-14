package com.amazon.maps.engagement.widget;

import android.content.Context;
import android.widget.FrameLayout;
import com.amazon.maps.engagement.model.FeedbackResponse;
import com.amazon.maps.engagement.model.Question;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseWidget.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0004J\n\u0010\u0011\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/engagement/widget/BaseWidget;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "question", "Lcom/amazon/maps/engagement/model/Question;", "onResponseChanged", "Lkotlin/Function2;", "", "Lcom/amazon/maps/engagement/model/FeedbackResponse;", "", "<init>", "(Landroid/content/Context;Lcom/amazon/maps/engagement/model/Question;Lkotlin/jvm/functions/Function2;)V", "getQuestion", "()Lcom/amazon/maps/engagement/model/Question;", "notifyResponseChanged", "response", "getResponse", "setResponse", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseWidget extends FrameLayout {
    private final Function2<String, FeedbackResponse, Unit> onResponseChanged;
    private final Question question;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseWidget(Context context, Question question, Function2<? super String, ? super FeedbackResponse, Unit> onResponseChanged) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(onResponseChanged, "onResponseChanged");
        this.question = question;
        this.onResponseChanged = onResponseChanged;
    }

    public final Question getQuestion() {
        return this.question;
    }

    public abstract FeedbackResponse getResponse();

    public final void notifyResponseChanged(FeedbackResponse response) {
        this.onResponseChanged.invoke(this.question.getIdentifier(), response);
    }

    public abstract void setResponse(FeedbackResponse response);
}

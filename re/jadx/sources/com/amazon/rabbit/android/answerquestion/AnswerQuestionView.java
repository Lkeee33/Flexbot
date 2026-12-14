package com.amazon.rabbit.android.answerquestion;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.maps.engagement.fragment.BaseSheetFragment$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.genericmessages.R;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerQuestionView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/answerquestion/AnswerQuestionView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/answerquestion/AnswerQuestionEvent;", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher", "(Lcom/amazon/simplex/EventDispatcher;)V", "answerView", "questionText", "Landroid/widget/TextView;", "closeButton", "Landroid/widget/ImageView;", "render", "", "viewState", "Lcom/amazon/rabbit/android/answerquestion/AnswerQuestionViewState;", "render$RabbitAndroidGenericMessages_release", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnswerQuestionView extends FrameLayout {
    private FrameLayout answerView;
    private ImageView closeButton;
    public EventDispatcher<? super AnswerQuestionEvent> dispatcher;
    private TextView questionText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerQuestionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.answer_question_layout, this);
        View viewFindViewById = findViewById(R.id.question_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.questionText = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.answer_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.answerView = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.toolbar_close_image_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.closeButton = imageView;
        imageView.setOnClickListener(new BaseSheetFragment$$ExternalSyntheticLambda0(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AnswerQuestionView answerQuestionView, View view) {
        answerQuestionView.getDispatcher().dispatchEvent(AnswerQuestionEvent.ExitQuestion.INSTANCE);
    }

    public final EventDispatcher<AnswerQuestionEvent> getDispatcher() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void render$RabbitAndroidGenericMessages_release(AnswerQuestionViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (!(viewState instanceof AnswerQuestionViewState.DisplayQuestion)) {
            throw new NoWhenBranchMatchedException();
        }
        AnswerQuestionViewState.DisplayQuestion displayQuestion = (AnswerQuestionViewState.DisplayQuestion) viewState;
        this.questionText.setText(displayQuestion.getQuestion().getQuestion());
        this.closeButton.setVisibility(displayQuestion.getQuestion().getIsOptional() ? 0 : 8);
    }

    public final void setDispatcher(EventDispatcher<? super AnswerQuestionEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}

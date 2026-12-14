package com.amazon.maps.engagement.navigation.contextualfeedback;

import com.amazon.maps.engagement.model.FeedbackResponse;
import com.amazon.maps.engagement.model.SheetNavigation;
import com.amazon.maps.engagement.model.contextualfeedback.QuestionIdConstants;
import com.amazon.maps.engagement.model.contextualfeedback.SheetIdConstants;
import com.amazon.maps.engagement.navigation.BaseNavigationStrategy;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionSheetNavigationStrategy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/maps/engagement/navigation/contextualfeedback/DeliveryInstructionSheetNavigationStrategy;", "Lcom/amazon/maps/engagement/navigation/BaseNavigationStrategy;", "<init>", "()V", "determineNextDestination", "Lcom/amazon/maps/engagement/model/SheetNavigation;", "responses", "", "Lcom/amazon/maps/engagement/model/FeedbackResponse;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryInstructionSheetNavigationStrategy extends BaseNavigationStrategy {
    @Override // com.amazon.maps.engagement.model.NavigationStrategy
    public SheetNavigation determineNextDestination(List<FeedbackResponse> responses) {
        Object next;
        Intrinsics.checkNotNullParameter(responses, "responses");
        Iterator<T> it = responses.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FeedbackResponse) next).getQuestionId(), QuestionIdConstants.DELIVERY_INSTRUCTIONS_SHEET_PROBLEM_SELECTOR_QUESTION_ID));
        return ((FeedbackResponse) next) == null ? createNextSheetNavigation(SheetIdConstants.DELIVERY_INSTRUCTION_SHEET_ID) : getCompleteNavigation();
    }
}

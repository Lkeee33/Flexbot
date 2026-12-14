package com.amazon.rabbit.android.presentation.itemverification;

import com.amazon.pvr.Question;
import com.amazon.pvr.QuestionBody;
import com.amazon.pvr.QuestionSet;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.amazon.rabbit.itinerarycontract.ItemQuestions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes9.dex */
public class ItemVerificationDynamicQuestionHandler {
    @Inject
    public ItemVerificationDynamicQuestionHandler() {
    }

    private QuestionBody getUpdatedQuestionBody(Question question, Map<String, String> map) {
        String strReplaceDynamicFieldWithInQuestion = question.body.description;
        if (question.metaData.infoDataKeys != null) {
            strReplaceDynamicFieldWithInQuestion = replaceDynamicFieldWithInQuestion(question, map);
        }
        return new QuestionBody.Builder().withTitle(question.body.title).withOptions(question.body.options).withDescription(strReplaceDynamicFieldWithInQuestion).build();
    }

    private List<Question> getUpdatedQuestionList(QuestionSet questionSet, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Question question : questionSet.questions) {
            arrayList.add(new Question.Builder().withId(question.id).withMetaData(question.metaData).withBody(getUpdatedQuestionBody(question, map)).withPreVerificationDetails(question.preVerificationDetails).build());
        }
        return arrayList;
    }

    private QuestionSet getUpdatedQuestionSet(ItemQuestions itemQuestions, Map<String, String> map) {
        return new QuestionSet.Builder().withId(itemQuestions.questionSet.id).withTitle(itemQuestions.questionSet.title).withQuestions(getUpdatedQuestionList(itemQuestions.questionSet, map)).build();
    }

    private String replaceDynamicFieldWithInQuestion(Question question, Map<String, String> map) {
        String strReplace = question.body.description;
        for (String str : question.metaData.infoDataKeys) {
            if (map.containsKey(str)) {
                strReplace = strReplace.replace(str, map.get(str));
            }
        }
        return strReplace;
    }

    public List<ItemQuestions> getUpdatedQuestions(List<ItemQuestions> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (ItemQuestions itemQuestions : list) {
            arrayList.add(new ItemQuestions.Builder().withItemId(itemQuestions.itemId).withQuestionSet(getUpdatedQuestionSet(itemQuestions, itemQuestions.itemDataMap)).withItemDataMap(itemQuestions.itemDataMap).withImageUrls(itemQuestions.imageUrls).withImageDataMap(itemQuestions.imageDataMap).build());
        }
        return arrayList;
    }
}

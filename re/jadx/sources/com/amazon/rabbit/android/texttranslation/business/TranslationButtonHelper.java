package com.amazon.rabbit.android.texttranslation.business;

import android.view.ViewGroup;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.texttranslation.data.analytics.TranslationButtonHostMetaData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TranslationButtonHelper.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH&J6\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH&J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/TranslationButtonHelper;", "", "setupTranslationRow", "", "translationButton", "Lcom/amazon/meridian/button/MeridianButton;", "labelContainer", "Landroid/view/ViewGroup;", "content", "", "", "hostMetaData", "Lcom/amazon/rabbit/android/texttranslation/data/analytics/TranslationButtonHostMetaData;", "onTranslationStateChanged", "Lkotlin/Function0;", "setupTranslationButton", "getDisplayText", "originalContent", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TranslationButtonHelper {

    /* JADX INFO: compiled from: TranslationButtonHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void setupTranslationButton$default(TranslationButtonHelper translationButtonHelper, MeridianButton meridianButton, List list, TranslationButtonHostMetaData translationButtonHostMetaData, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupTranslationButton");
        }
        if ((i2 & 4) != 0) {
            translationButtonHostMetaData = TranslationButtonHostMetaData.INSTANCE.getUNKNOWN();
        }
        translationButtonHelper.setupTranslationButton(meridianButton, list, translationButtonHostMetaData, function0);
    }

    static /* synthetic */ void setupTranslationRow$default(TranslationButtonHelper translationButtonHelper, MeridianButton meridianButton, ViewGroup viewGroup, List list, TranslationButtonHostMetaData translationButtonHostMetaData, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupTranslationRow");
        }
        if ((i2 & 8) != 0) {
            translationButtonHostMetaData = TranslationButtonHostMetaData.INSTANCE.getUNKNOWN();
        }
        translationButtonHelper.setupTranslationRow(meridianButton, viewGroup, list, translationButtonHostMetaData, function0);
    }

    String getDisplayText(String originalContent);

    void setupTranslationButton(MeridianButton translationButton, List<String> content, TranslationButtonHostMetaData hostMetaData, Function0<Unit> onTranslationStateChanged);

    void setupTranslationRow(MeridianButton translationButton, ViewGroup labelContainer, List<String> content, TranslationButtonHostMetaData hostMetaData, Function0<Unit> onTranslationStateChanged);
}

package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalHome.adapter;

import com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObject;
import kotlin.Metadata;

/* JADX INFO: compiled from: LearningObjectItem.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"LONG_NAME_SIZE", "", "hasLongName", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObject;", "AndroidPokedexLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LearningObjectItemKt {
    private static final int LONG_NAME_SIZE = 26;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasLongName(LearningObject learningObject) {
        String name = learningObject.getName();
        return (name != null ? name.length() : 0) > 26;
    }
}

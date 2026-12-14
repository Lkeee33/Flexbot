package com.amazon.rabbit.android.data.surveys.model;

import androidx.annotation.Nullable;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class SelectionSurveyItem extends SurveyItem<Set<String>> {
    protected final Map<String, ? extends List<? extends SurveyItem<?>>> followupItemsMap;
    private final Mode mode;
    protected final List<String> options;

    public enum Mode {
        SINGLE_RADIO,
        SINGLE_RATING,
        MULTI
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.HashSet] */
    public SelectionSurveyItem(String str, String str2, String str3, boolean z2, Mode mode, List<String> list, @Nullable Map<String, ? extends List<? extends SurveyItem<?>>> map) {
        super(str, str2, str3, z2);
        this.response = new HashSet();
        this.mode = mode;
        this.options = list;
        this.followupItemsMap = map;
    }

    public final void deselect(String str) {
        if (!this.options.contains(str)) {
            throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not in the list of allowed options"));
        }
        ((Set) this.response).remove(str);
    }

    @Override // com.amazon.rabbit.android.data.surveys.model.SurveyItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        SelectionSurveyItem selectionSurveyItem = (SelectionSurveyItem) obj;
        if (this.mode != selectionSurveyItem.mode || !this.options.equals(selectionSurveyItem.options)) {
            return false;
        }
        Map<String, ? extends List<? extends SurveyItem<?>>> map = this.followupItemsMap;
        if (map != null) {
            return map.equals(selectionSurveyItem.followupItemsMap);
        }
        return selectionSurveyItem.followupItemsMap == null;
    }

    @Override // com.amazon.rabbit.android.data.surveys.model.SurveyItem
    public final List<? extends SurveyItem<?>> getCurrentFollowupItems() {
        if (((Set) this.response).isEmpty() || this.followupItemsMap == null) {
            return Collections.EMPTY_LIST;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : this.options) {
            if (((Set) this.response).contains(str) && this.followupItemsMap.containsKey(str)) {
                linkedHashSet.addAll(this.followupItemsMap.get(str));
            }
        }
        return new ArrayList(linkedHashSet);
    }

    public Mode getMode() {
        return this.mode;
    }

    public List<String> getOptions() {
        return this.options;
    }

    @Override // com.amazon.rabbit.android.data.surveys.model.SurveyItem
    public int hashCode() {
        int iHashCode = (this.options.hashCode() + ((this.mode.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        Map<String, ? extends List<? extends SurveyItem<?>>> map = this.followupItemsMap;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final void select(String str) {
        if (!this.options.contains(str)) {
            throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is not in the list of allowed options"));
        }
        Mode mode = this.mode;
        if (mode == Mode.SINGLE_RADIO || mode == Mode.SINGLE_RATING) {
            ((Set) this.response).clear();
        }
        ((Set) this.response).add(str);
    }

    @Override // com.amazon.rabbit.android.data.surveys.model.SurveyItem
    public boolean supportsFollowupItems() {
        return true;
    }
}

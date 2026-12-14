package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import java.util.Collection;
import java.util.Iterator;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ReplenishmentsChecklistDataStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferences", "Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "identifier", "", "checklistItem", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistTreeRow;", "asinChecklist", "", "load", "", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReplenishmentsChecklistDataStore implements RabbitPreferences {
    private static final String KEY_CHECK = "%s_%s_Check";
    private static final String KEY_INPUT = "%s_%s_Input";
    private final SharedPreferences preferences;
    private static final String TAG = "ReplenishmentsChecklistDataStore";

    @Inject
    public ReplenishmentsChecklistDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(TAG, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.preferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.preferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.CURRENT_STOP;
    }

    public final boolean load(String identifier, Collection<ReplenishmentsChecklistTreeRow> asinChecklist) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(asinChecklist, "asinChecklist");
        boolean z2 = false;
        for (ReplenishmentsChecklistTreeRow replenishmentsChecklistTreeRow : asinChecklist) {
            SharedPreferences sharedPreferences = this.preferences;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = sharedPreferences.getString(DatePickerDefaults$$ExternalSyntheticOutline0.m(KEY_INPUT, "format(...)", 2, new Object[]{identifier, replenishmentsChecklistTreeRow.getAsin()}), null);
            if (string != null) {
                replenishmentsChecklistTreeRow.setInputString(string);
                z2 = true;
            }
            replenishmentsChecklistTreeRow.setChecked(this.preferences.getBoolean(DatePickerDefaults$$ExternalSyntheticOutline0.m(KEY_CHECK, "format(...)", 2, new Object[]{identifier, replenishmentsChecklistTreeRow.getAsin()}), replenishmentsChecklistTreeRow.getChecked()));
        }
        return z2;
    }

    public final void save(String identifier, ReplenishmentsChecklistTreeRow checklistItem) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(checklistItem, "checklistItem");
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        editorEdit.putString(DatePickerDefaults$$ExternalSyntheticOutline0.m(KEY_INPUT, "format(...)", 2, new Object[]{identifier, checklistItem.getAsin()}), checklistItem.getInputBoxString());
        editorEdit.putBoolean(DatePickerDefaults$$ExternalSyntheticOutline0.m(KEY_CHECK, "format(...)", 2, new Object[]{identifier, checklistItem.getAsin()}), checklistItem.getChecked());
        editorEdit.apply();
    }

    public final void save(String identifier, Collection<ReplenishmentsChecklistTreeRow> asinChecklist) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(asinChecklist, "asinChecklist");
        Iterator<T> it = asinChecklist.iterator();
        while (it.hasNext()) {
            save(identifier, (ReplenishmentsChecklistTreeRow) it.next());
        }
    }
}

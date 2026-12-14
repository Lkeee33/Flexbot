package com.amazon.rabbit.communication.homescreen.dao;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.data.NewsFeedUrgentMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DisplayedNewsitemDAOImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/dao/DisplayedNewsitemDAOImpl;", "Lcom/amazon/rabbit/communication/homescreen/dao/DisplayedNewsItemDAO;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "putDisplayedItem", "", "item", "Lcom/amazon/rabbit/communication/homescreen/dao/DisplayedNewsitem;", "deleteDisplayedItem", "", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "getDisplayedItem", "getAllDisplayedItems", "", "deleteAllDisplayedItems", "markNewUrgentMessage", "message", "Lcom/amazon/rabbit/communication/homescreen/brics/newsfeed/data/NewsFeedUrgentMessage;", "clearUrgentMessageMark", "isUrgentMarked", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "getUrgentMessage", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisplayedNewsitemDAOImpl implements DisplayedNewsItemDAO {
    private static final String urgentMessageBody = "urgent_message_body";
    private static final String urgentMessageId = "urgent_message_id";
    private static final String urgentMessageTitle = "urgent_message_title";
    private final Context context;

    @Inject
    public DisplayedNewsitemDAOImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        deleteAllDisplayedItems();
        clearUrgentMessageMark();
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public void clearUrgentMessageMark() {
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0).edit();
        editorEdit.remove("marked");
        editorEdit.remove(urgentMessageTitle);
        editorEdit.remove(urgentMessageBody);
        editorEdit.remove(urgentMessageId);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public boolean deleteAllDisplayedItems() {
        SharedPreferences sharedPreferences;
        Context context = this.context;
        if (context == null || (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) == null) {
            return false;
        }
        NewsFeedUrgentMessage urgentMessage = getUrgentMessage();
        DefaultGainProvider$$ExternalSyntheticLambda3.m(sharedPreferences);
        if (urgentMessage == null) {
            return true;
        }
        markNewUrgentMessage(urgentMessage);
        return true;
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public boolean deleteDisplayedItem(String itemId) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Context context = this.context;
        if (context == null || (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove(itemId);
        editorEdit.apply();
        return true;
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public List<DisplayedNewsitem> getAllDisplayedItems() {
        SharedPreferences sharedPreferences;
        Map<String, ?> all;
        ArrayList arrayList = new ArrayList();
        Context context = this.context;
        if (context != null && (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) != null && (all = sharedPreferences.getAll()) != null && !all.isEmpty()) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                try {
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                    arrayList.add(new DisplayedNewsitem(key, ((Long) value).longValue()));
                } catch (Exception e2) {
                    RLog.e("DisplayedNewsitemDAOImpl", "Error retrieving displayed item.", e2);
                }
            }
        }
        return arrayList;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public DisplayedNewsitem getDisplayedItem(String itemId) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Context context = this.context;
        if (context == null || (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) == null || !sharedPreferences.contains(itemId)) {
            return null;
        }
        try {
            return new DisplayedNewsitem(itemId, sharedPreferences.getLong(itemId, -1L));
        } catch (Exception e2) {
            RLog.e("DisplayedNewsitemDAOImpl", "Error retrieving displayed item " + e2, (Throwable) null);
            return null;
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public NewsFeedUrgentMessage getUrgentMessage() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0);
        String string = sharedPreferences.getString(urgentMessageTitle, null);
        String string2 = sharedPreferences.getString(urgentMessageBody, null);
        String string3 = sharedPreferences.getString(urgentMessageId, "");
        String str = string3 != null ? string3 : "";
        if (string == null || StringsKt__StringsKt.isBlank(string) || string2 == null || StringsKt__StringsKt.isBlank(string2)) {
            return null;
        }
        return new NewsFeedUrgentMessage(string, string2, str);
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public boolean isUrgentMarked() {
        SharedPreferences sharedPreferences;
        Context context = this.context;
        if (context == null || (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) == null) {
            return false;
        }
        return sharedPreferences.contains("marked");
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public boolean markNewUrgentMessage(NewsFeedUrgentMessage message) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = this.context;
        if (context == null || (sharedPreferences = context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0)) == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("marked", true);
        editorEdit.putString(urgentMessageTitle, message.getTitle());
        editorEdit.putString(urgentMessageBody, message.getBody());
        editorEdit.putString(urgentMessageId, message.getId());
        editorEdit.apply();
        return true;
    }

    @Override // com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO
    public void putDisplayedItem(DisplayedNewsitem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(DisplayedNewsitemDAOImplKt.displayedNewsitemsFileName, 0).edit();
        editorEdit.putLong(item.getItemId(), item.getVersion());
        editorEdit.apply();
    }
}

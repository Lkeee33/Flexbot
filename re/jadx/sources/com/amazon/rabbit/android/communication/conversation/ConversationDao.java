package com.amazon.rabbit.android.communication.conversation;

import com.amazon.rabbit.android.communication.models.Conversation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/communication/conversation/ConversationDao;", "", "getConversation", "Lcom/amazon/rabbit/android/communication/models/Conversation;", "chatId", "", "setConversation", "", "conversation", "id", "clearConversation", "allConversations", "", "publishedConversations", "unpublishedConversations", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConversationDao {
    List<Conversation> allConversations();

    void clearConversation(String chatId);

    Conversation getConversation(String chatId);

    List<Conversation> publishedConversations();

    void setConversation(Conversation conversation, String id);

    List<Conversation> unpublishedConversations();
}

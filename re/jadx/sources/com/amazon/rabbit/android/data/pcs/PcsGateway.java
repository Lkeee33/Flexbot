package com.amazon.rabbit.android.data.pcs;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.pcs.model.ChatWithLastMessage;
import com.amazon.rabbit.android.data.pcs.model.InboxChatType;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface PcsGateway {
    List<ChatWithLastMessage> getChatsByParticipantId(String str, String str2, List<InboxChatType> list) throws NetworkFailureException, GatewayException;

    List<ChatWithLastMessage> getMultiChats(String str, List<InboxChatType> list) throws NetworkFailureException, GatewayException;
}

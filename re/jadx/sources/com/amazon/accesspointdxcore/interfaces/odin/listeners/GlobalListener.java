package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.enums.DisconnectionReason;

/* JADX INFO: loaded from: classes22.dex */
public interface GlobalListener extends OdinListener {
    void onCommunicationChannelDisconnected(DisconnectionReason disconnectionReason);
}

package com.amazon.rabbitmessagebroker.auth;

import com.amazon.rabbitmessagebroker.exception.RabbitMessageBrokerClientException;

/* JADX INFO: loaded from: classes17.dex */
public interface AccessTokenProvider {
    AccessToken get() throws RabbitMessageBrokerClientException;
}

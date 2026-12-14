package com.amazon.rabbitmessagebroker;

import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RabbitMqttManager$$ExternalSyntheticLambda1 implements Provider, ObjectConstructor {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitMqttManager$$ExternalSyntheticLambda1(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newDefaultConstructor$8((String) this.f$0);
    }

    @Override // com.amazon.rabbitmessagebroker.Provider
    public Object get() {
        return ((ConfigProvider) this.f$0).getClientConfiguration();
    }
}

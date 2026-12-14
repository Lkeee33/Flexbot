package com.amazon.rabbit.platform.demo.store;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.platform.demo.models.PairingCode;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingCodeStoreImpl.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/platform/demo/store/PairingCodeStoreImpl;", "Lcom/amazon/rabbit/platform/demo/store/PairingCodeStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "hasPairingCode", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", EzetapConstants.CODE, "Lcom/amazon/rabbit/platform/demo/models/PairingCode;", "(Lcom/amazon/rabbit/platform/demo/models/PairingCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieve", "clear", "Companion", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PairingCodeStoreImpl implements PairingCodeStore {
    private static final String PAIRING_CODE_KEY = "pairing_code_key";
    private static final String PAIRING_PREFERENCES = "pairing_preferences";
    private final SharedPreferences preferences;

    public PairingCodeStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferences = context.getSharedPreferences(PAIRING_PREFERENCES, 0);
    }

    @Override // com.amazon.rabbit.platform.demo.store.PairingCodeStore
    public Object clear(Continuation<? super Unit> continuation) {
        zzaz$$ExternalSyntheticOutline0.m(this.preferences);
        return Unit.INSTANCE;
    }

    @Override // com.amazon.rabbit.platform.demo.store.PairingCodeStore
    public Object hasPairingCode(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.preferences.contains(PAIRING_CODE_KEY));
    }

    @Override // com.amazon.rabbit.platform.demo.store.PairingCodeStore
    public Object retrieve(Continuation<? super PairingCode> continuation) {
        String string;
        if (this.preferences.contains(PAIRING_CODE_KEY) && (string = this.preferences.getString(PAIRING_CODE_KEY, null)) != null) {
            return new PairingCode(string);
        }
        return null;
    }

    @Override // com.amazon.rabbit.platform.demo.store.PairingCodeStore
    public Object store(PairingCode pairingCode, Continuation<? super Unit> continuation) {
        this.preferences.edit().putString(PAIRING_CODE_KEY, pairingCode.toString()).apply();
        return Unit.INSTANCE;
    }
}

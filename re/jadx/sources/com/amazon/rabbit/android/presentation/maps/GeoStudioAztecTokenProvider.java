package com.amazon.rabbit.android.presentation.maps;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.authentication.OAuthHelper;
import com.amazon.rabbit.geostudio.authentication.RabbitAztecTokenProviding;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioAztecTokenProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/maps/GeoStudioAztecTokenProvider;", "Lcom/amazon/rabbit/geostudio/authentication/RabbitAztecTokenProviding;", "oAuthHelper", "Lcom/amazon/rabbit/android/business/authentication/OAuthHelper;", "<init>", "(Lcom/amazon/rabbit/android/business/authentication/OAuthHelper;)V", "aztecAccessToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioAztecTokenProvider implements RabbitAztecTokenProviding {
    public static final int $stable = 8;
    private final OAuthHelper oAuthHelper;

    @Inject
    public GeoStudioAztecTokenProvider(OAuthHelper oAuthHelper) {
        Intrinsics.checkNotNullParameter(oAuthHelper, "oAuthHelper");
        this.oAuthHelper = oAuthHelper;
    }

    @Override // com.amazon.rabbit.geostudio.authentication.RabbitAztecTokenProviding
    public Object aztecAccessToken(Continuation<? super String> continuation) {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(this.oAuthHelper.getAccessToken());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = null;
        }
        String str = (String) objM21538constructorimpl;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }
}

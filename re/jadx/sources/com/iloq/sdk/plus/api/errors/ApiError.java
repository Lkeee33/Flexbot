package com.iloq.sdk.plus.api.errors;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public abstract class ApiError {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/iloq/sdk/plus/api/errors/ApiError$AuthenticationFailed;", "Lcom/iloq/sdk/plus/api/errors/ApiError;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AuthenticationFailed extends ApiError {
        public static final AuthenticationFailed INSTANCE = new AuthenticationFailed();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AuthenticationFailed);
        }

        public final int hashCode() {
            return 225782154;
        }

        public final String toString() {
            return "AuthenticationFailed";
        }
    }

    public static final class GeneralError extends ApiError {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3415a;

        public GeneralError(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f3415a = message;
        }

        public static GeneralError copy$default(GeneralError generalError, String message, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                message = generalError.f3415a;
            }
            generalError.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            return new GeneralError(message);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GeneralError) && Intrinsics.areEqual(this.f3415a, ((GeneralError) obj).f3415a);
        }

        public final int hashCode() {
            return this.f3415a.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("GeneralError(message=", this.f3415a, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/iloq/sdk/plus/api/errors/ApiError$InvalidAccessToken;", "Lcom/iloq/sdk/plus/api/errors/ApiError;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InvalidAccessToken extends ApiError {
        public static final InvalidAccessToken INSTANCE = new InvalidAccessToken();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InvalidAccessToken);
        }

        public final int hashCode() {
            return -1679580557;
        }

        public final String toString() {
            return "InvalidAccessToken";
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/iloq/sdk/plus/api/errors/ApiError$NoInternet;", "Lcom/iloq/sdk/plus/api/errors/ApiError;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NoInternet extends ApiError {
        public static final NoInternet INSTANCE = new NoInternet();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoInternet);
        }

        public final int hashCode() {
            return 85907223;
        }

        public final String toString() {
            return "NoInternet";
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/iloq/sdk/plus/api/errors/ApiError$ResourceNotFound;", "Lcom/iloq/sdk/plus/api/errors/ApiError;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ResourceNotFound extends ApiError {
        public static final ResourceNotFound INSTANCE = new ResourceNotFound();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResourceNotFound);
        }

        public final int hashCode() {
            return -796121646;
        }

        public final String toString() {
            return "ResourceNotFound";
        }
    }
}

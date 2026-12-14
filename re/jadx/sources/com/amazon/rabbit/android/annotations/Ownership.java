package com.amazon.rabbit.android.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* JADX INFO: compiled from: Ownership.kt */
/* JADX INFO: loaded from: classes27.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B$\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003R\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\tR\u000f\u0010\u0005\u001a\u00020\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\nR\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/annotations/Ownership;", "", "feature", "", "Lcom/amazon/rabbit/android/annotations/Feature;", "featureTeam", "Lcom/amazon/rabbit/android/annotations/FeatureTeam;", "destinationPackage", "Lcom/amazon/rabbit/android/annotations/DestinationPackage;", "()[Lcom/amazon/rabbit/android/annotations/Feature;", "()Lcom/amazon/rabbit/android/annotations/FeatureTeam;", "()[Lcom/amazon/rabbit/android/annotations/DestinationPackage;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public @interface Ownership {
    DestinationPackage[] destinationPackage();

    Feature[] feature();

    FeatureTeam featureTeam();
}

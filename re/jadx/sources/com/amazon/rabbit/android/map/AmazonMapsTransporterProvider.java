package com.amazon.rabbit.android.map;

import com.amazon.nav.transporter.Transporter;
import com.amazon.rabbit.android.map.brics.TransportationMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AmazonMapsTransporterProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0004¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/map/AmazonMapsTransporterProvider;", "", "getVehicleVin", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServiceTier", "getServiceAreaId", "getTransporter", "Lcom/amazon/nav/transporter/Transporter;", "transportationMode", "Lcom/amazon/rabbit/android/map/brics/TransportationMode;", "isDA", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AmazonMapsTransporterProvider {
    Object getServiceAreaId(Continuation<? super String> continuation);

    Object getServiceTier(Continuation<? super String> continuation);

    Transporter getTransporter(TransportationMode transportationMode);

    Object getVehicleVin(Continuation<? super String> continuation);

    Object isDA(Continuation<? super Boolean> continuation);
}

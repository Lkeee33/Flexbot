package com.amazon.accesspointdxcore.modules.odin.recommender;

import com.amazon.accesspointdxcore.modules.odin.exceptions.InternalErrorException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.InvalidRequestException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.InvalidStateException;
import com.amazon.accesspointdxcore.modules.odin.recommender.exceptions.LockerFullException;
import com.amazon.accesspointdxcore.modules.odin.recommender.exceptions.PackageTooBigException;
import com.amazon.accesspointdxcore.modules.odin.recommender.exceptions.PickupFailedException;
import com.amazon.accesspointdxcore.modules.odin.recommender.exceptions.SlotNotAvailableException;
import com.amazon.accesspointdxcore.modules.odin.recommender.exceptions.SlotTypeNotOverridableException;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendModulesToConnectRequest;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendModulesToConnectResponse;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendPickupSequenceRequest;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendPickupSequenceResponse;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendSlotForPackageRequest;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommendSlotForPackageResponse;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.RecommenderInitData;

/* JADX INFO: loaded from: classes22.dex */
public interface OdinRecommender {
    void deInit();

    void init(RecommenderInitData recommenderInitData);

    RecommendModulesToConnectResponse recommendModulesToConnect(RecommendModulesToConnectRequest recommendModulesToConnectRequest) throws InternalErrorException, InvalidStateException, LockerFullException;

    RecommendPickupSequenceResponse recommendPickupSequence(RecommendPickupSequenceRequest recommendPickupSequenceRequest) throws InternalErrorException, InvalidStateException;

    RecommendSlotForPackageResponse recommendSlotForPackage(RecommendSlotForPackageRequest recommendSlotForPackageRequest) throws InternalErrorException, PackageTooBigException, InvalidStateException, SlotNotAvailableException, InvalidRequestException, SlotTypeNotOverridableException, PickupFailedException;
}

package com.amazon.rabbit.android.guidance;

import com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselBuilder;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselMapHelper;
import com.amazon.rabbit.android.guidance.itineraryoverview.bric.ShowItineraryOverviewBuilder;
import com.amazon.rabbit.android.guidance.spotlight.bric.ShowSpotlightBuilder;
import com.amazon.rabbit.android.guidance.unabletodeliver.enrich.bric.EnrichUnableToDeliverGuidanceBuilder;
import com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric.RetrieveLocalGuidanceBuilder;
import dagger.Module;

/* JADX INFO: loaded from: classes5.dex */
@Module(complete = false, injects = {ViewGuidanceCarouselBuilder.class, ViewGuidanceCarouselMapHelper.class, ShowItineraryOverviewBuilder.class, ShowSpotlightBuilder.class, RetrieveLocalGuidanceBuilder.class, EnrichUnableToDeliverGuidanceBuilder.class}, library = true)
public class RabbitAndroidGuidanceDaggerModule {
}

package com.swimming.pool.services

interface GraphApiServices {

   /* @Headers("Accept:application/json")
    @POST("user-login/")
    suspend fun loginGraphToken(@Body body: LoginBody): LoginGraphResponse

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-by-staff/")
    suspend fun staffGraph(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<StaffGraphResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("compute-all/")
    suspend fun computeAll(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody
    ): ComputeAllResponse

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-perhour-weekly/")
    suspend fun weeklyHour(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): WeeklyHourResponse

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-perhour-monthly/")
    suspend fun monthlyHour(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<MonthlyHourResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-perhour-yearly/")
    suspend fun yearlyHour(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<YearlyHourResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-by-saleschannel/")
    suspend fun channelGraph(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<ChannelGraphResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-by-category/")
    suspend fun categoryGraph(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<SalesCategoryResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-todaytotal-sales-data/")
    suspend fun todaySales(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<TodaySalesResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-comparison-yearly/")
    suspend fun yearlyLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<YearlyLineResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-grossmargin-weeklycomparison-data/")
    suspend fun weeklyMarginLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<WeeklyMarginLineResponse>
    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-grossmargin-monthlycomparison-data/")
    suspend fun monthlyMarginLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<MonthlyMarginLineResponse>
    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-grossmargin-yearlycomparison-data/")
    suspend fun yearlyMarginLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<YearlyMarginLineResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-perhour-monthly/")
    suspend fun customerHourMonth(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerHourMonthResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-comparison-weekly/")
    suspend fun weeklyLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody,
    ): Response<WeeklyLineResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-comparison-monthly/")
    suspend fun monthlyLine(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody,
    ): Response<MonthlyLineResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-comparisonweekly/")
    suspend fun customerPerWeek(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody,
    ): Response<CustomerPerWeekResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("last_refresheddate_data/")
    suspend fun refreshedDate(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody
    ): Response<RefreshedDateResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("salesgraph-evolution-sales-data/")
    suspend fun salesEvolution(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody,
    ): Response<SalesEvolutionResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-today-productsold/")
    suspend fun productSold(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<ProductSoldResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-average-productspercustomers/")
    suspend fun averageProducts(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<AverageProductsResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-topproduct-salesandgrossmargin/")
    suspend fun productsQuantity(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<ProductsQuantityResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-salesandcostprice/")
    suspend fun productSale(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<ProductSaleResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-grossmargindata/")
    suspend fun grossMargin(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<GrossMarginResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-today-bestseller/")
    suspend fun bestSeller(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<BestSellerResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("productgraph-productbycategory/")
    suspend fun foodAndDrink(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<FoodDrinkResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-averagecaperclient/")
    suspend fun averageClient(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<AverageClientResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("today-number-customers/")
    suspend fun customerNo(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("company_id") companyId: RequestBody,
        @Part("max_date") maxDate: RequestBody
    ): Response<NoCustomerResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-perhour-weekly/")
    suspend fun customerHourWeek(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerHourWeekResponse> //customergraph-perhour-weekly/

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-perhour-yearly/")
    suspend fun customerHourYear(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerHourYearResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-saleschannel/")
    suspend fun customerSalesChannel(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("min_date") minDate: RequestBody,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerChannelResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-comparisonmonthly/")
    suspend fun customerPerMonth(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerPerMonthResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-comparisonyearly/")
    suspend fun customerPerYear(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerPerYearResponse>

    @Multipart
    @Headers("Accept:application/json")
    @POST("customergraph-customerevolution/")
    suspend fun customerEvolution(
        @Header("Authorization") token: String = EnyApp.encryptedPrefs.graphToken,
        @Part("max_date") maxDate: RequestBody,
        @Part("company_id") companyId: RequestBody
    ): Response<CustomerEvoResponse>*/

}
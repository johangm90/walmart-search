package com.gapsi.prueba.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SearchResponseDto(
    @SerializedName("query") val query: QueryDto?,
    @SerializedName("item") val item: ItemWrapperDto?
)

data class QueryDto(
    @SerializedName("page") val page: Int?
)

data class ItemWrapperDto(
    @SerializedName("props") val props: PropsDto?
)

data class PropsDto(
    @SerializedName("pageProps") val pageProps: PagePropsDto?
)

data class PagePropsDto(
    @SerializedName("initialData") val initialData: InitialDataDto?
)

data class InitialDataDto(
    @SerializedName("searchResult") val searchResult: SearchResultDto?
)

data class SearchResultDto(
    @SerializedName("itemStacks") val itemStacks: List<ItemStackDto>?
)

data class ItemStackDto(
    @SerializedName("count") val count: Int?,
    @SerializedName("items") val items: List<ProductItemDto>?
)

data class ProductItemDto(
    @SerializedName("__typename") val typeName: String?,
    @SerializedName("id") val id: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("price") val price: Double?,
    @SerializedName("image") val image: String?,
    @SerializedName("imageInfo") val imageInfo: ImageInfoDto?,
    @SerializedName("rating") val rating: RatingDto?,
    @SerializedName("availabilityStatusDisplayValue") val availabilityStatusDisplayValue: String?,
    @SerializedName("sellerName") val sellerName: String?
)

data class ImageInfoDto(
    @SerializedName("thumbnailUrl") val thumbnailUrl: String?
)

data class RatingDto(
    @SerializedName("averageRating") val averageRating: Double?,
    @SerializedName("numberOfReviews") val numberOfReviews: Int?
)

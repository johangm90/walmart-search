package com.gapsi.prueba.data.remote.dto

import com.gapsi.prueba.domain.model.Product

private const val TYPE_PRODUCT = "Product"
private const val ITEMS_PER_PAGE = 40

fun ProductItemDto.toDomain(): Product = Product(
    id = id ?: System.currentTimeMillis().toString(),
    title = name ?: "Sin título",
    price = price,
    thumbnail = imageInfo?.thumbnailUrl ?: image,
    brand = sellerName,
    rating = rating?.averageRating,
    reviewCount = rating?.numberOfReviews,
    availabilityStatus = availabilityStatusDisplayValue
)

/**
 * Extracts the first ItemStackDto from the response, or null if unavailable.
 */
fun SearchResponseDto.firstItemStack(): ItemStackDto? =
    item?.props?.pageProps?.initialData?.searchResult?.itemStacks?.firstOrNull()

/**
 * Returns only items with __typename == "Product", mapped to domain models.
 */
fun SearchResponseDto.toProductList(): List<Product> =
    firstItemStack()
        ?.items
        ?.filter { it.typeName == TYPE_PRODUCT }
        ?.map { it.toDomain() }
        ?: emptyList()

/**
 * Total number of items reported by the stack (used to calculate page count).
 */
fun SearchResponseDto.totalCount(): Int = firstItemStack()?.count ?: 0

/**
 * Current page from the query field.
 */
fun SearchResponseDto.currentPage(): Int = query?.page ?: 1

/**
 * Total pages, calculated from totalCount / ITEMS_PER_PAGE (ceiling division).
 */
fun SearchResponseDto.totalPages(): Int {
    val total = totalCount()
    if (total <= 0) return 1
    return (total + ITEMS_PER_PAGE - 1) / ITEMS_PER_PAGE
}

package com.example.appjetpackcompose.data.models

data class HelloModel(
    val products: List<Product>,
) {
    companion object {
        fun fromJson(json: Map<String, Any?>): HelloModel {
            val rawProducts = json["products"] as? List<*> ?: emptyList<Any>()
            return HelloModel(
                products = rawProducts.mapNotNull { item ->
                    (item as? Map<String, Any?>)?.let { Product.fromJson(it) }
                },
            )
        }
    }
}

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val tags: List<String>,
    val brand: String,
    val sku: String,
    val weight: Int,
    val dimensions: Dimensions?,
    val warrantyInformation: String,
    val shippingInformation: String,
    val availabilityStatus: String,
    val reviews: List<Review>,
    val returnPolicy: String,
    val minimumOrderQuantity: Int,
    val meta: ProductMeta?,
    val images: List<String>,
    val thumbnail: String,
) {
    companion object {
        fun fromJson(json: Map<String, Any?>): Product {
            return Product(
                id = (json["id"] as? Number)?.toInt() ?: 0,
                title = json["title"] as? String ?: "",
                description = json["description"] as? String ?: "",
                category = json["category"] as? String ?: "",
                price = (json["price"] as? Number)?.toDouble() ?: 0.0,
                discountPercentage = (json["discountPercentage"] as? Number)?.toDouble() ?: 0.0,
                rating = (json["rating"] as? Number)?.toDouble() ?: 0.0,
                stock = (json["stock"] as? Number)?.toInt() ?: 0,
                tags = (json["tags"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList(),
                brand = json["brand"] as? String ?: "",
                sku = json["sku"] as? String ?: "",
                weight = (json["weight"] as? Number)?.toInt() ?: 0,
                dimensions = (json["dimensions"] as? Map<String, Any?>)?.let {
                    Dimensions.fromJson(
                        it
                    )
                },
                warrantyInformation = json["warrantyInformation"] as? String ?: "",
                shippingInformation = json["shippingInformation"] as? String ?: "",
                availabilityStatus = json["availabilityStatus"] as? String ?: "",
                reviews = (json["reviews"] as? List<*>)?.mapNotNull { item ->
                    (item as? Map<String, Any?>)?.let { Review.fromJson(it) }
                } ?: emptyList(),
                returnPolicy = json["returnPolicy"] as? String ?: "",
                minimumOrderQuantity = (json["minimumOrderQuantity"] as? Number)?.toInt() ?: 0,
                meta = (json["meta"] as? Map<String, Any?>)?.let { ProductMeta.fromJson(it) },
                images = (json["images"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList(),
                thumbnail = json["thumbnail"] as? String ?: "",
            )
        }
    }
}

data class Dimensions(
    val width: Double,
    val height: Double,
    val depth: Double,
) {
    companion object {
        fun fromJson(json: Map<String, Any?>): Dimensions {
            return Dimensions(
                width = (json["width"] as? Number)?.toDouble() ?: 0.0,
                height = (json["height"] as? Number)?.toDouble() ?: 0.0,
                depth = (json["depth"] as? Number)?.toDouble() ?: 0.0,
            )
        }
    }
}

data class Review(
    val rating: Int,
    val comment: String,
    val date: String,
    val reviewerName: String,
    val reviewerEmail: String,
) {
    companion object {
        fun fromJson(json: Map<String, Any?>): Review {
            return Review(
                rating = (json["rating"] as? Number)?.toInt() ?: 0,
                comment = json["comment"] as? String ?: "",
                date = json["date"] as? String ?: "",
                reviewerName = json["reviewerName"] as? String ?: "",
                reviewerEmail = json["reviewerEmail"] as? String ?: "",
            )
        }
    }
}

data class ProductMeta(
    val createdAt: String,
    val updatedAt: String,
    val barcode: String,
    val qrCode: String,
) {
    companion object {
        fun fromJson(json: Map<String, Any?>): ProductMeta {
            return ProductMeta(
                createdAt = json["createdAt"] as? String ?: "",
                updatedAt = json["updatedAt"] as? String ?: "",
                barcode = json["barcode"] as? String ?: "",
                qrCode = json["qrCode"] as? String ?: "",
            )
        }
    }
}

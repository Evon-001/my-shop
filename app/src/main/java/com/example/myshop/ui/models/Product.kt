
package com.evon.myshop.models

class Product {
    var name: String = ""
    var quantity: String = ""
    var price: String = ""
    var imageUrl: String = ""
    var id: String = ""

    constructor(name: String, quantity: String, price: String, imageUrl: String) {
        this.name = name
        this.quantity = quantity
        this.price = price
        this.imageUrl = imageUrl
    }
    constructor()
}
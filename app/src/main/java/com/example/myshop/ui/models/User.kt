
package com.evon.myshop.models

class User{
    var fullname: String=""
    var email: String=""
    var password: String=""
    var userid: String=""

    constructor(fullname: String, email: String, password: String, userid: String){
        this.fullname=fullname
        this.email=email
        this.password=password
        this.userid=userid
    }
    constructor()

}
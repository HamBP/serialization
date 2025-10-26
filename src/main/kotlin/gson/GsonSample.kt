package me.algosketch.gson

import com.google.gson.Gson

fun testWithGson() {
    test1()
    test2()
}

fun test1() {
    val gson = Gson()

    val obj = Person.DEFAULT
    val json = gson.toJson(obj)
    println(json)

    val newObj = gson.fromJson(json, Person::class.java)
    println(newObj)
}

fun test2() {
    val gson = Gson()

    val obj = Parent.DEFAULT
    val json = gson.toJson(obj)
    println(json)

    val newObj = gson.fromJson(json, Parent::class.java)
    println(newObj)
}

data class Parent(val child: Person) {
    companion object {
        val DEFAULT: Parent = Parent(child = Person.DEFAULT)
    }
}

data class Person(val name: String, val age: Int) {
    companion object {
        val DEFAULT = Person("John", 18)
    }
}
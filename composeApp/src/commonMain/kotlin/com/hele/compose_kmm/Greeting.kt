package com.hele.compose_kmm

import kotlin.random.Random

//import java.util.Random

class Greeting {
    private val platform = getPlatform()

//    fun greet(): String {
//        val firstWorld = if (Random.nextBoolean()) "Hello" else "Hi"
//        return "${firstWorld}, ${platform.name.reversed()}!"
//    }

    fun greet(): List<String> = buildList {
        add(if (Random.nextBoolean()) "Hello" else "Hi")
        add("Guess what this is! > ${platform.name.reversed()}!")
        add(NextYear().daysPhrase())
    }
}
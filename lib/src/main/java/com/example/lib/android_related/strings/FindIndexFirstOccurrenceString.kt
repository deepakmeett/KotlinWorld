package com.example.lib.android_related.strings


fun main() {
    val haystack = "sadbutsad"
    val needle = "sad"

//    val haystack = "leetcode"
//    val needle = "leeto"

    print("Result is: ")
    println(findIndexFirstOccurrenceString(haystack, needle))
}

fun findIndexFirstOccurrenceString(haystack: String, needle: String): Int {
    for (i in 0..haystack.length - needle.length) {
        if (haystack.substring(i, i + needle.length) == needle) {
            return i
        }
    }
    return -1
}

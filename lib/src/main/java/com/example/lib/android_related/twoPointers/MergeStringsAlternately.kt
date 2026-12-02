package com.example.lib.android_related.twoPointers

fun main() {
//    val word1 = "abc"
//    val word2 = "pqr"

//    val word1 = "ab"
//    val word2 = "pqrs"

    val word1 = "abcd"
    val word2 = "pq"

    println(mergeAlternately(word1, word2))
}

fun mergeAlternately(word1: String, word2: String): String {
    val sb = StringBuilder()

    val n1 = word1.length - 1
    val n2 = word2.length - 1

    var i = 0
    var j = 0

    while (i <= n1 || j <= n2) {
        if (i <= n1) {
            sb.append(word1[i])
        }
        if (j <= n2) {
            sb.append(word2[i])
        }
        i++
        j++
    }

    return sb.toString()
}
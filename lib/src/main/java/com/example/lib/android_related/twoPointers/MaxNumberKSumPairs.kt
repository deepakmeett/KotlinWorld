package com.example.lib.android_related.twoPointers

fun main() {
    val testCases = listOf(
        Pair(intArrayOf(1, 2, 3, 4), 5),                                              // Output: 2
        Pair(intArrayOf(3, 1, 3, 4, 3), 6),                                           // Output: 1
        Pair(intArrayOf(1, 3, 3, 3, 4), 6),                                           // Output: 1
        Pair(intArrayOf(4, 4, 1, 3, 1, 3, 2, 2, 5, 5, 1, 5, 2, 1, 2, 3, 5, 4), 2)    // Output: 2
    )

    for ((nums, k) in testCases) {
        println("nums: ${nums.joinToString(prefix = "[", postfix = "]")}, k: $k -> Max Operations: ${maxOperations(nums, k)}")
    }
}

/**
 * Finds the maximum number of operations to pick two numbers that sum to k.
 * Uses Two-Pointer technique after sorting the array.
 */
fun maxOperations(nums: IntArray, k: Int): Int {
    nums.sort()
    var i = 0
    var j = nums.size - 1
    var res = 0

    while (i < j) {
        val sum = nums[i] + nums[j]
        when {
            sum == k -> {
                res++
                i++
                j--
            }
            sum < k -> i++
            else -> j--
        }
    }
    return res
}
package com.example.lib.android_related.hashMap

fun main() {
    val testCases = listOf(
        intArrayOf(100, 4, 200, 1, 3, 2),            // Output: 4 ([1, 2, 3, 4])
        intArrayOf(0, 3, 7, 2, 5, 8, 4, 6, 0, 1),    // Output: 9 ([0, 1, 2, 3, 4, 5, 6, 7, 8])
        intArrayOf(1, 0, 1, 2),                      // Output: 3 ([0, 1, 2])
        intArrayOf(),                                // Output: 0
        intArrayOf(5),                               // Output: 1
        intArrayOf(1, 2, 10, 11, 12)                 // Output: 3 ([10, 11, 12])
    )

    for (nums in testCases) {
        println("Input: ${nums.joinToString(prefix = "[", postfix = "]")} -> Longest Consecutive: ${longestConsecutive(nums)}")
    }
}

fun longestConsecutive(nums: IntArray): Int {
    if (nums.isEmpty()) return 0

    val set = nums.toHashSet()
    var maxLen = 0

    for (num in set) {
        // Only start counting if 'num' is the start of a sequence
        if (!set.contains(num - 1)) {
            var currNum = num
            var currLen = 1

            while (set.contains(currNum + 1)) {
                currNum++
                currLen++
            }

            maxLen = maxOf(maxLen, currLen)
        }
    }

    return maxLen
}
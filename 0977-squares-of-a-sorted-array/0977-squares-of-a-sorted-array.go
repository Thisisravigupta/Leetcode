func sortedSquares(nums []int) []int {
    n := len(nums)
    res := make([]int,n)
    l, r := 0, n-1
    pos := n-1

    for l <= r {
        if abs(nums[l]) < abs(nums[r]) {
            res[pos] = nums[r] * nums[r]
            r--
        } else {
            res[pos] = nums[l] * nums[l]
            l++
        }
        pos--
    }

    return res
}

func abs(n int) int {
    if n < 0 {
        return -n
    }
    return n
}
class Solution:
    def divideArray(self, nums: List[int]) -> bool:
        d = {}
        for num in nums:
            d[num] = d.get(num, 0) + 1
        for count in d.values():
            if count % 2 != 0:
                return False

        return True